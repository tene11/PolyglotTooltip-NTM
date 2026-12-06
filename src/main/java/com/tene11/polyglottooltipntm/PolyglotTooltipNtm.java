package com.tene11.polyglottooltipntm;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.Mod;

@Mod(
    modid = PolyglotTooltipNtm.MOD_ID,
    name = PolyglotTooltipNtm.MOD_NAME,
    version = Tags.VERSION,
    acceptedMinecraftVersions = "[1.7.10]",
    acceptableRemoteVersions = "*",
    dependencies = "required-after:hbm;required-after:polyglottooltip")
public class PolyglotTooltipNtm {

    public static final String MOD_ID = "polyglottooltip_ntm";
    public static final String MOD_NAME = "PolyglotTooltip: NTM";
    public static final Logger LOG = LogManager.getLogger(MOD_ID);
}
