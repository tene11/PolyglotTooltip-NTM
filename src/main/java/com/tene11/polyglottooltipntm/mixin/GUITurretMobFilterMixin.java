package com.tene11.polyglottooltipntm.mixin;

import com.hbm.inventory.gui.GUITurretMobFilter;
import com.tene11.polyglottooltipntm.NtmSearchHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EntityType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * タレットのモブフィルターの検索。NTM が絞り込んだあとで、追加言語のモブ名で一致したものを足し、
 * 元の並び順（ID 順）に並べ直す。
 */
@Mixin(value = GUITurretMobFilter.class, remap = false)
public abstract class GUITurretMobFilterMixin {

    @Shadow
    @Final
    private List<String> mobList;

    @Shadow
    @Final
    private List<String> filteredMobList;

    @Shadow
    @Final
    private Map<String, EntityType<?>> entityTypes;

    @Inject(method = "updateMobList", at = @At("TAIL"))
    private void ptntm$addSecondaryMatches(String value, CallbackInfo ci) {
        if (value == null || value.isEmpty()) {
            return;
        }
        Set<String> matched = new HashSet<>(filteredMobList);
        boolean added = false;
        for (String id : mobList) {
            if (matched.contains(id)) {
                continue;
            }
            EntityType<?> type = entityTypes.get(id);
            if (type != null && NtmSearchHelper.matches(value,
                    NtmSearchHelper.componentNames(Component.translatable(type.getDescriptionId())))) {
                matched.add(id);
                added = true;
            }
        }
        if (!added) {
            return;
        }
        filteredMobList.clear();
        for (String id : mobList) {
            if (matched.contains(id)) {
                filteredMobList.add(id);
            }
        }
    }
}
