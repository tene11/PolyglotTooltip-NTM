package com.tene11.polyglottooltipntm;

import net.minecraftforge.fml.common.Mod;

/**
 * PolyglotTooltip: NTM（1.12.2 / HBM's NTM: Community Edition 版）。
 * 処理はすべて Mixin（{@link PolyglotTooltipNtmMixinLoader} で読み込む）。
 */
@Mod(
        modid = Tags.MOD_ID,
        name = Tags.MOD_NAME,
        version = Tags.VERSION,
        clientSideOnly = true,
        dependencies = "required-after:mixinbooter;required-after:hbm;required-after:polyglottooltip"
)
public class PolyglotTooltipNtm {
}
