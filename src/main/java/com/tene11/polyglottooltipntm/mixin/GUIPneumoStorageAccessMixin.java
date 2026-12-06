package com.tene11.polyglottooltipntm.mixin;

import com.hbm.inventory.gui.GUIPneumoStorageAccess;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.NtmSearchHelper;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;

/**
 * 空気圧ストレージ（Pneumatic Storage Access）の検索。
 * NTM が作る絞り込み条件を包んで、追加言語のアイテム名でも一致するようにする。
 */
@Mixin(value = GUIPneumoStorageAccess.class, remap = false)
public abstract class GUIPneumoStorageAccessMixin {

    @ModifyReturnValue(method = "searchFilter", at = @At("RETURN"))
    private Predicate<ItemStack> ptntm$matchSecondaryNames(Predicate<ItemStack> original,
                                                           @Local(argsOnly = true) String term) {
        if (term == null || term.isEmpty()) {
            return original;
        }
        return stack -> original.test(stack) || NtmSearchHelper.matches(term, NtmSearchHelper.itemNames(stack));
    }
}
