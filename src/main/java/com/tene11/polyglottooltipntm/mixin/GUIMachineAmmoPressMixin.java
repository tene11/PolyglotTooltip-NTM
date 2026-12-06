package com.tene11.polyglottooltipntm.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.hbm.inventory.gui.GUIMachineAmmoPress;
import com.hbm.inventory.recipes.AmmoPressRecipes.AmmoPressRecipe;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.NtmSearchHelper;

/** 弾薬作業台の検索。完成品の名前の判定結果に、追加言語の名前での判定を足す。 */
@Mixin(value = GUIMachineAmmoPress.class, remap = false)
public abstract class GUIMachineAmmoPressMixin {

    @ModifyExpressionValue(
        method = "search",
        at = @At(value = "INVOKE", target = "Ljava/lang/String;contains(Ljava/lang/CharSequence;)Z"))
    private boolean ptntm$matchSecondaryNames(boolean original, @Local AmmoPressRecipe recipe,
        @Local(argsOnly = true) String term) {
        return original || NtmSearchHelper.matches(term, NtmSearchHelper.itemNames(recipe.output));
    }
}
