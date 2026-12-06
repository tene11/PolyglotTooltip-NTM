package com.tene11.polyglottooltipntm;

import zone.rong.mixinbooter.ILateMixinLoader;

import java.util.Collections;
import java.util.List;

/** Mixin の対象は NTM のクラスなので、mod 読み込み後（late）に適用する。 */
public class PolyglotTooltipNtmMixinLoader implements ILateMixinLoader {

    @Override
    public List<String> getMixinConfigs() {
        return Collections.singletonList("mixins.polyglottooltip_ntm.json");
    }
}
