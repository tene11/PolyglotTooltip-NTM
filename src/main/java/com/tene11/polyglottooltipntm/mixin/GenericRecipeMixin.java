package com.tene11.polyglottooltipntm.mixin;

import com.hbm.inventory.recipes.loader.GenericRecipe;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.LegacyNtmSearchHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * レシピ選択画面（アセンブラー、化学プラントなど共通）の検索。
 * 各機械の画面はこのメソッドでレシピ名と照合しているので、ここ 1 か所で全機械に効く。
 */
@Mixin(value = GenericRecipe.class, remap = false)
public abstract class GenericRecipeMixin {

    @Shadow
    @Final
    protected String name;

    @ModifyReturnValue(method = "matchesSearch", at = @At("RETURN"))
    private boolean ptntm$matchSecondaryNames(boolean original, @Local(argsOnly = true) String substring) {
        if (original) {
            return true;
        }
        GenericRecipe self = (GenericRecipe) (Object) this;
        return LegacyNtmSearchHelper.matches(substring, LegacyNtmSearchHelper.recipeNames(self, name));
    }
}
