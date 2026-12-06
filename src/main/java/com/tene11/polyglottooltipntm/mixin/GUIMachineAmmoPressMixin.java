package com.tene11.polyglottooltipntm.mixin;

import com.hbm.inventory.gui.GUIMachineAmmoPress;
import com.hbm.inventory.recipes.AmmoPressRecipes.AmmoPressRecipe;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.NtmSearchHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/** 弾薬プレスの検索。完成品の名前の判定結果に、追加言語の名前での判定を足す。 */
@Mixin(value = GUIMachineAmmoPress.class, remap = false)
public abstract class GUIMachineAmmoPressMixin {

    @ModifyExpressionValue(
            method = "filter",
            at = @At(value = "INVOKE",
                    target = "Ldev/golem/core/gui/TextSearch;contains(Ljava/lang/String;Ljava/lang/String;)Z")
    )
    private boolean ptntm$matchSecondaryNames(boolean original,
                                              @Local AmmoPressRecipe recipe,
                                              @Local(argsOnly = true) String term) {
        return original || NtmSearchHelper.matches(term, NtmSearchHelper.itemNames(recipe.output));
    }
}
