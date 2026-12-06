package com.tene11.polyglottooltipntm.mixinplugin;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.gtnewhorizon.gtnhmixins.ILateMixinLoader;
import com.gtnewhorizon.gtnhmixins.LateMixin;

import cpw.mods.fml.relauncher.FMLLaunchHandler;

@LateMixin
public class PolyglotTooltipNtmLateMixinLoader implements ILateMixinLoader {

    @Override
    public String getMixinConfig() {
        return "mixins.polyglottooltip_ntm.late.json";
    }

    @Override
    public List<String> getMixins(Set<String> loadedMods) {
        List<String> mixins = new ArrayList<>();
        // Client only: the search screens and PolyglotTooltip exist only on the client.
        if (FMLLaunchHandler.side()
            .isClient() && loadedMods.contains("hbm")
            && loadedMods.contains("polyglottooltip")) {
            mixins.add("GenericRecipeMixin");
            mixins.add("GUIAnvilMixin");
            mixins.add("GUIMachineAmmoPressMixin");
            mixins.add("GUIScreenFluidMixin");
        }
        return mixins;
    }
}
