package com.tene11.polyglottooltipntm.mixin;

import com.hbm.inventory.fluid.FluidType;
import com.hbm.inventory.gui.GUIScreenFluid;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.NtmSearchHelper;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/** 液体識別子の液体選択画面の検索。液体名の判定結果に、追加言語の液体名での判定を足す。 */
@Mixin(value = GUIScreenFluid.class, remap = false)
public abstract class GUIScreenFluidMixin {

    @Shadow
    private EditBox search;

    @ModifyExpressionValue(
            method = "updateSearch",
            at = @At(value = "INVOKE",
                    target = "Ldev/golem/core/gui/TextSearch;contains(Ljava/lang/String;Ljava/lang/String;)Z")
    )
    private boolean ptntm$matchSecondaryNames(boolean original, @Local FluidType type) {
        return original || NtmSearchHelper.matches(search.getValue(),
                NtmSearchHelper.componentNames(type.getDisplayName()));
    }
}
