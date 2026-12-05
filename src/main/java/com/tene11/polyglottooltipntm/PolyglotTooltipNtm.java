package com.tene11.polyglottooltipntm;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;

/**
 * PolyglotTooltip: NTM のエントリーポイント。
 * 処理はすべて Mixin（mixin パッケージ）で行うので、ここでは何もしない。
 */
@Mod(value = PolyglotTooltipNtm.MOD_ID, dist = Dist.CLIENT)
public final class PolyglotTooltipNtm {
    public static final String MOD_ID = "polyglottooltip_ntm";

    public PolyglotTooltipNtm() {
    }
}
