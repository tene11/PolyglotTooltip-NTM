package com.tene11.polyglottooltipntm.mixin;

import com.hbm.api.ntl.StackCache.CacheSlot;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.tene11.polyglottooltipntm.LegacyNtmSearchHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

/**
 * 空気圧ストレージネットワーク - アクセスターミナルの検索。
 *
 * <p>1.12.2 の NTM CE では、検索語はサーバーに送られ、サーバー側のこのメソッドで絞り込まれる。
 * この mod はクライアント専用なので、効くのはシングルプレイ（と LAN のホスト）だけ。
 * 内蔵サーバーはクライアントと同じ JVM で動くので、PolyglotTooltip の言語データをそのまま使える。
 */
@Mixin(targets = "com.hbm.inventory.container.ContainerPneumoStorageAccess$InventoryPneumoStorageAccess", remap = false)
public abstract class PneumoStorageAccessInventoryMixin {

    @ModifyReturnValue(method = "matches", at = @At("RETURN"))
    private static boolean ptntm$matchSecondaryNames(boolean original,
                                                     @Local(argsOnly = true) CacheSlot slot,
                                                     @Local(argsOnly = true) String search) {
        if (original || slot == null) {
            return original;
        }
        return LegacyNtmSearchHelper.matches(search, LegacyNtmSearchHelper.itemNames(slot.displayStack));
    }
}
