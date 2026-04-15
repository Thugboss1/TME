// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.theoneprobe;

import javax.annotation.Nullable;
import mcjty.theoneprobe.api.IProbeInfoProvider;
import mcjty.theoneprobe.api.ITheOneProbe;
import com.google.common.base.Function;

public class GetTheOneProbe implements Function<ITheOneProbe, Void>
{
    @Nullable
    public Void apply(final ITheOneProbe probe) {
        probe.registerProvider((IProbeInfoProvider)new CastingInfoProvider());
        probe.registerProvider((IProbeInfoProvider)new ProgressInfoProvider());
        return null;
    }
}
