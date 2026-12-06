package com.tene11.polyglottooltipntm.mixin;

import com.hbm.inventory.gui.GUITurretMobFilter;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.LegacyNtmSearchHelper;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.entity.EntityList;
import net.minecraft.util.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

/**
 * タレットのモブフィルターの検索。NTM は updateMobList の stream の filter（ラムダ）で
 * モブ ID とモブ名を照合しているので、その判定結果に追加言語のモブ名での判定を足す。
 */
@Mixin(value = GUITurretMobFilter.class, remap = false)
public abstract class GUITurretMobFilterMixin {

    @Shadow
    private GuiTextField mobSearchField;

    @Shadow
    private String getMobName(String id) {
        throw new AssertionError();
    }

    @ModifyReturnValue(method = "lambda$updateMobList$0", at = @At("RETURN"))
    private boolean ptntm$matchSecondaryNames(boolean original, @Local(argsOnly = true) String id) {
        if (original) {
            return true;
        }
        String key = EntityList.getTranslationName(new ResourceLocation(id));
        if (key == null) {
            return false;
        }
        return LegacyNtmSearchHelper.matches(mobSearchField.getText(),
                LegacyNtmSearchHelper.keyedNames(getMobName(id), "entity." + key + ".name"));
    }
}
