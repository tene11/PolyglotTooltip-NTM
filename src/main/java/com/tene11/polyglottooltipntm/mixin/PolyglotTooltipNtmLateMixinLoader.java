package com.tene11.polyglottooltipntm.mixin;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import com.gtnewhorizon.gtnhmixins.ILateMixinLoader;
import com.gtnewhorizon.gtnhmixins.LateMixin;

@LateMixin
public class PolyglotTooltipNtmLateMixinLoader implements ILateMixinLoader {

    @Override
    public String getMixinConfig() {
        return "mixins.polyglottooltip_ntm.late.json";
    }

    @Override
    public List<String> getMixins(Set<String> loadedMods) {
        List<String> mixins = new ArrayList<>();
        if (loadedMods.contains("hbm") && loadedMods.contains("polyglottooltip")) {
            // NTM search screen mixins go here.
        }
        return mixins;
    }
}
