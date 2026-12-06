package com.tene11.polyglottooltipntm.mixin;

import com.hbm.inventory.RecipesCommon.AStack;
import com.hbm.inventory.gui.GUIAnvil;
import com.hbm.inventory.recipes.anvil.AnvilRecipes.AnvilConstructionRecipe;
import com.hbm.inventory.recipes.anvil.AnvilRecipes.AnvilOutput;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.LegacyNtmSearchHelper;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.ArrayList;
import java.util.List;

/**
 * 金床（建造）の検索。NTM は素材と完成品の名前を小文字のリストにして検索語と照合するので、
 * そのリストに追加言語の名前を足す。照合そのものは NTM に任せる。
 */
@Mixin(value = GUIAnvil.class, remap = false)
public abstract class GUIAnvilMixin {

    @ModifyReturnValue(method = "recipeToSearchList", at = @At("RETURN"))
    private List<String> ptntm$addSecondaryNames(List<String> original,
                                                 @Local(argsOnly = true) AnvilConstructionRecipe recipe) {
        List<String> names = new ArrayList<>(original);
        for (AStack input : recipe.input) {
            for (ItemStack variant : input.getStackList()) {
                names.addAll(LegacyNtmSearchHelper.itemNames(variant));
            }
        }
        for (AnvilOutput output : recipe.output) {
            names.addAll(LegacyNtmSearchHelper.itemNames(output.stack));
        }
        return names;
    }
}
