package com.tene11.polyglottooltipntm;

import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.starskyxiii.polyglottooltip.legacy.Config;
import com.starskyxiii.polyglottooltip.legacy.integration.StorageSearchText;
import com.starskyxiii.polyglottooltip.legacy.minecraft.ItemNames;
import com.starskyxiii.polyglottooltip.legacy.minecraft.KeyedNames;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IllegalFormatException;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * PolyglotTooltip（1.12.2 版）から追加言語の名前を取り出し、NTM CE の検索語と照合する補助クラス。
 * モダン版の NtmSearchHelper と同じ役割。
 *
 * <p>PolyglotTooltip の内部クラスを使っているので、PolyglotTooltip 側の更新でクラスやメソッドが
 * 変わってもゲームが落ちないよう、呼び出しはすべて例外を握りつぶして「一致なし」として扱う。
 */
public final class LegacyNtmSearchHelper {
    private static final Logger LOGGER = LogManager.getLogger("PolyglotTooltip: NTM");

    /** Just Enough Characters が入っていれば、NTM と同じくピンイン検索を使う。 */
    private static final MethodHandle JECH_CONTAINS = findJechContains();

    private static boolean warned;

    private LegacyNtmSearchHelper() {
    }

    /** アイテムの追加言語での名前（小文字化済み）。 */
    public static List<String> itemNames(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return Collections.emptyList();
        }
        try {
            return lowerCase(ItemNames.forSearch(stack).names());
        } catch (Throwable failure) {
            warnOnce(failure);
            return Collections.emptyList();
        }
    }

    /**
     * 翻訳キーを持つテキスト（液体名、モブ名など）の追加言語での名前（小文字化済み）。
     *
     * @param displayed 今の言語で表示されている名前
     * @param key       その名前の翻訳キー
     */
    public static List<String> keyedNames(String displayed, String key) {
        if (displayed == null || key == null) {
            return Collections.emptyList();
        }
        try {
            return lowerCase(KeyedNames.of(displayed, Collections.singletonList(key)).names());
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
            names.addAll(keyedNames(recipe.getLocalizedName(), recipeName));
            return new ArrayList<>(names);
        }
        ItemStack icon = recipe.getIcon();
        if (icon.isEmpty()) {
            return Collections.emptyList();
        }
        List<String> iconNames = itemNames(icon);
        names.addAll(iconNames);
        if (recipe.nameWrapper != null) {
            // 包み文字列（例: "%s (Recycling)"）を追加言語で取り出し、アイテム名を埋め込む
            String wrapper = recipe.nameWrapper;
            for (String format : keyedNames(plain(I18n.translateToLocal(wrapper)), wrapper)) {
                for (String iconName : iconNames) {
                    try {
                        names.add(String.format(format, iconName).toLowerCase(Locale.ROOT));
                    } catch (IllegalFormatException ignored) {
                        // 書式が合わない言語はアイテム名だけで照合する
                    }
                }
            }
        }
        return new ArrayList<>(names);
    }

    /** 検索語がどれかの名前に含まれていれば true。検索語が空なら false（元の判定に任せる）。 */
    public static boolean matches(String query, Collection<String> names) {
        if (query == null || names == null || names.isEmpty()) {
            return false;
        }
        String normalized = query.trim().toLowerCase(Locale.ROOT);
        if (normalized.isEmpty()) {
            return false;
        }
        String text;
        try {
            // 簡体字・繁体字の相互変換（PolyglotTooltip の設定で有効なときだけ）も含めた検索用文字列
            text = StorageSearchText.compose("", new ArrayList<>(names), Config.settings().chineseScriptMatching());
        } catch (Throwable failure) {
            warnOnce(failure);
            text = String.join("\n", names);
        }
        return textContains(text.toLowerCase(Locale.ROOT), normalized);
    }

    private static boolean textContains(String text, String query) {
        if (JECH_CONTAINS != null) {
            try {
                return (boolean) JECH_CONTAINS.invoke(text, (CharSequence) query);
            } catch (Throwable ignored) {
                // JECh 側の不具合で検索画面を壊さないよう、普通の部分一致に戻す
            }
        }
        return text.contains(query);
    }

    private static String plain(String text) {
        String stripped = TextFormatting.getTextWithoutFormattingCodes(text);
        return stripped == null ? "" : stripped.trim();
    }

    private static List<String> lowerCase(List<String> values) {
        List<String> result = new ArrayList<>(values.size());
        for (String value : values) {
            if (value != null && !value.trim().isEmpty()) {
                result.add(value.toLowerCase(Locale.ROOT));
            }
        }
        return result;
    }

    private static MethodHandle findJechContains() {
        try {
            Class<?> match = Class.forName("me.towdium.jecharacters.utils.Match");
            return MethodHandles.publicLookup().findStatic(match, "contains",
                    MethodType.methodType(boolean.class, String.class, CharSequence.class));
        } catch (ReflectiveOperationException | LinkageError absent) {
            return null;
        }
    }

    private static void warnOnce(Throwable failure) {
        if (!warned) {
            warned = true;
            LOGGER.warn("[PolyglotTooltip: NTM] Could not read names from PolyglotTooltip; "
                    + "extra-language search is disabled. Is the PolyglotTooltip version supported?", failure);
        }
    }

}
