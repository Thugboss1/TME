// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.integration.theoneprobe;

import javax.annotation.Nullable;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import mcjty.theoneprobe.api.ITheOneProbe;
import java.util.function.Function;

public class TOPHandler implements Function<ITheOneProbe, Void>
{
    @Nullable
    @Override
    public Void apply(final ITheOneProbe theOneProbe) {
        theOneProbe.registerProvider((IProbeInfoProvider)new TOPManaLiquefaction());
        theOneProbe.registerProvider((IProbeInfoProvider)new TOPManaGenerator());
        theOneProbe.registerProvider((IProbeInfoProvider)new TOPManaBuffer());
        theOneProbe.registerProvider((IProbeInfoProvider)new TOPLivingrockBarrel());
        theOneProbe.registerProvider((IProbeInfoProvider)new TOPPool());
        theOneProbe.registerProvider((IProbeInfoProvider)new TOPSpreader());
        theOneProbe.registerProvider((IProbeInfoProvider)new TOPFlower());
        return null;
    }
}
