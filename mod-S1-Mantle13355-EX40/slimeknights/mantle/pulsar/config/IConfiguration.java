// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.config;

import slimeknights.mantle.pulsar.pulse.PulseMeta;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public interface IConfiguration
{
    void load();
    
    boolean isModuleEnabled(final PulseMeta p0);
    
    void flush();
}
