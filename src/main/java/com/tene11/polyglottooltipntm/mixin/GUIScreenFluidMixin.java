package com.tene11.polyglottooltipntm.mixin;

import net.minecraft.client.gui.GuiTextField;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.hbm.inventory.fluid.FluidType;
import com.hbm.inventory.gui.GUIScreenFluid;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.NtmSearchHelper;

/** 流体識別ツールの液体選択画面の検索。液体名の判定結果に、追加言語の液体名での判定を足す。 */
@Mixin(value = GUIScreenFluid.class, remap = false)
public abstract class GUIScreenFluidMixin {

    @Shadow
    private GuiTextField search;

    @ModifyExpressionValue(
        method = "updateSearch",
        at = @At(value = "INVOKE", target = "Ljava/lang/String;contains(Ljava/lang/CharSequence;)Z"))
    private boolean ptntm$matchSecondaryNames(boolean original, @Local FluidType type) {
        return original
            || NtmSearchHelper.matches(search.getText(), NtmSearchHelper.keyedNames(type.getUnlocalizedName()));
    }
}
