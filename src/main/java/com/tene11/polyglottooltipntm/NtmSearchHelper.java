package com.tene11.polyglottooltipntm;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;

import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.starskyxiii.polyglottooltip.config.Config;
import com.starskyxiii.polyglottooltip.i18n.LanguageCache;
import com.starskyxiii.polyglottooltip.search.ChineseScriptSearchMatcher;
import com.starskyxiii.polyglottooltip.search.SearchTextCollector;

/**
 * PolyglotTooltip（1.7.10 版）から追加言語の名前を取り出し、NTM の検索語と照合する補助クラス。
 * 1.12.2 版の LegacyNtmSearchHelper と同じ役割。
 *
 * <p>
 * PolyglotTooltip の内部クラスを使っているので、PolyglotTooltip 側の更新でクラスやメソッドが
 * 変わってもゲームが落ちないよう、呼び出しはすべて例外を握りつぶして「一致なし」として扱う。
 */
public final class NtmSearchHelper {

    private static boolean warned;

    private NtmSearchHelper() {}

    /** アイテムの追加言語での名前（小文字化済み）。 */
    public static List<String> itemNames(ItemStack stack) {
        if (stack == null || stack.getItem() == null) {
            return Collections.emptyList();
        }
        try {
            return lowerCase(SearchTextCollector.collectSearchableNames(stack));
        } catch (Throwable failure) {
            warnOnce(failure);
            return Collections.emptyList();
        }
    }

    /** 翻訳キーを PolyglotTooltip の表示言語それぞれで訳した名前（小文字化済み）。液体名などに使う。 */
    public static List<String> keyedNames(String key) {
        if (key == null || key.isEmpty()) {
            return Collections.emptyList();
        }
        try {
            List<String> names = new ArrayList<>();
            for (String language : Config.displayLanguages) {
                names.add(plain(LanguageCache.translate(language, key)));
            }
            return lowerCase(names);
        } catch (Throwable failure) {
            warnOnce(failure);
            return Collections.emptyList();
        }
    }

    /**
     * NTM のレシピ名（{@code GenericRecipe#getLocalizedName}）と同じ組み立て方で、追加言語の名前を作る。
     * 名前の元になったアイテム自体の名前も候補に含める。
     *
     * @param recipeName {@code GenericRecipe#name}（protected なので Mixin から渡す）
     */
    public static List<String> recipeNames(GenericRecipe recipe, String recipeName) {
        Set<String> names = new LinkedHashSet<>();
        if (recipe.customLocalization) {
            names.addAll(keyedNames(recipeName));
        }
        List<String> baseNames = new ArrayList<>(names);
        if (baseNames.isEmpty()) {
            baseNames = itemNames(recipe.getIcon());
            names.addAll(baseNames);
        }
        if (recipe.nameWrapper != null) {
            // 包み文字列（例: "%s (Recycling)"）を各言語で訳し、名前を埋め込む
            try {
                for (String language : Config.displayLanguages) {
                    for (String baseName : baseNames) {
                        String wrapped = plain(LanguageCache.format(language, recipe.nameWrapper, baseName));
                        if (!wrapped.isEmpty()) {
                            names.add(wrapped.toLowerCase(Locale.ROOT));
                        }
                    }
                }
            } catch (Throwable failure) {
                warnOnce(failure);
            }
        }
        return new ArrayList<>(names);
    }

    /** 検索語がどれかの名前に含まれていれば true。検索語が空なら false（元の判定に任せる）。 */
    public static boolean matches(String query, Collection<String> names) {
        if (query == null || names == null || names.isEmpty()) {
            return false;
        }
        String normalized = query.trim()
            .toLowerCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            return false;
        }
        for (String variant : queryVariants(normalized)) {
            for (String name : names) {
                if (name.contains(variant)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** 簡体字・繁体字の相互変換（PolyglotTooltip の設定で有効なときだけ）を含めた検索語。 */
    private static Set<String> queryVariants(String query) {
        Set<String> variants = new LinkedHashSet<>();
        variants.add(query);
        try {
            for (String variant : ChineseScriptSearchMatcher.getSearchVariants(query)) {
                if (variant != null && !variant.isEmpty()) {
                    variants.add(variant.toLowerCase(Locale.ROOT));
                }
            }
        } catch (Throwable failure) {
            warnOnce(failure);
        }
        return variants;
    }

    private static String plain(String text) {
        if (text == null) {
            return "";
        }
        String stripped = EnumChatFormatting.getTextWithoutFormattingCodes(text);
        return stripped == null ? "" : stripped.trim();
    }

    private static List<String> lowerCase(List<String> values) {
        List<String> result = new ArrayList<>(values.size());
        for (String value : values) {
            if (value != null && !value.trim()
                .isEmpty()) {
                result.add(value.toLowerCase(Locale.ROOT));
            }
        }
        return result;
    }

    private static void warnOnce(Throwable failure) {
        if (!warned) {
            warned = true;
            PolyglotTooltipNtm.LOG.warn(
                "[PolyglotTooltip: NTM] Could not read names from PolyglotTooltip; "
                    + "extra-language search is disabled. Is the PolyglotTooltip version supported?",
                failure);
        }
    }
}
