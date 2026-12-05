package com.tene11.polyglottooltipntm;

import com.starskyxiii.polyglottooltip.LanguageCache;
import com.starskyxiii.polyglottooltip.search.ChineseScriptSearchMatcher;
import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.mojang.logging.LogUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import org.slf4j.Logger;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * PolyglotTooltip から追加言語の名前を取り出し、NTM の検索語と照合する補助クラス。
 *
 * <p>PolyglotTooltip の内部クラスを使っているので、PolyglotTooltip 側の更新でクラスやメソッドが
 * 変わってもゲームが落ちないよう、呼び出しはすべて例外を握りつぶして「一致なし」として扱う。
 */
public final class NtmSearchHelper {
    private static final Logger LOGGER = LogUtils.getLogger();

    /** Just Enough Characters が入っていれば、NTM と同じくピンイン検索を使う。 */
    private static final MethodHandle JECH_CONTAINS = findJechContains();

    private static boolean warned;

    private NtmSearchHelper() {
    }

    /** アイテムの追加言語での名前（小文字化済み）。 */
    public static List<String> itemNames(ItemStack stack) {
        if (stack == null || stack.isEmpty()) {
            return List.of();
        }
        try {
            return lowerCase(LanguageCache.getInstance().resolveSearchNamesForAll(stack));
        } catch (Throwable failure) {
            warnOnce(failure);
            return List.of();
        }
    }

    /** 翻訳キーを持つテキスト（液体名、モブ名など）の追加言語での名前（小文字化済み）。 */
    public static List<String> componentNames(Component component) {
        if (component == null) {
            return List.of();
        }
        try {
            return lowerCase(LanguageCache.getInstance().resolveComponentsForAll(component));
        } catch (Throwable failure) {
            warnOnce(failure);
            return List.of();
        }
    }

    /**
     * NTM のレシピ名（{@code GenericRecipe#getLocalizedName}）と同じ組み立て方で、追加言語の名前を作る。
     * 名前の元になったアイテム自体の名前も候補に含める。
     */
    public static List<String> recipeNames(GenericRecipe recipe) {
        Set<String> names = new LinkedHashSet<>();
        Component base;
        if (recipe.customLocalization) {
            base = Component.translatable(recipe.name);
        } else {
            ItemStack icon = recipe.getIcon();
            if (icon.isEmpty()) {
                return List.of();
            }
            names.addAll(itemNames(icon));
            if (recipe.nameWrapper == null) {
                return new ArrayList<>(names);
            }
            base = icon.getHoverName();
        }
        Component full = recipe.nameWrapper == null ? base : Component.translatable(recipe.nameWrapper, base);
        names.addAll(componentNames(full));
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
        for (String name : names) {
            if (textContains(name, normalized)) {
                return true;
            }
        }
        try {
            // 簡体字・繁体字の相互変換（PolyglotTooltip の設定で有効なときだけ効く）
            return ChineseScriptSearchMatcher.containsMatch(normalized, names);
        } catch (Throwable failure) {
            warnOnce(failure);
            return false;
        }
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

    private static List<String> lowerCase(List<String> values) {
        List<String> result = new ArrayList<>(values.size());
        for (String value : values) {
            if (value != null && !value.isBlank()) {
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
