package com.tene11.polyglottooltipntm;

//? if forge {
/*import net.minecraftforge.fml.common.Mod;
*///?} else {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
//?}

/**
 * PolyglotTooltip: NTM のエントリーポイント（NeoForge / Forge 用。Fabric ではビルドから除外）。
 * 処理はすべて Mixin（mixin パッケージ）で行うので、ここでは何もしない。
 */
//? if forge {
/*@Mod(PolyglotTooltipNtm.MOD_ID)
*///?} else {
@Mod(value = PolyglotTooltipNtm.MOD_ID, dist = Dist.CLIENT)
//?}
public final class PolyglotTooltipNtm {
    public static final String MOD_ID = "polyglottooltip_ntm";

    public PolyglotTooltipNtm() {
    }
}
