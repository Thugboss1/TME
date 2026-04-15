// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.flightpath;

import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public interface IExceptionHandler
{
    void handle(final Exception p0);
    
    void flush();
}
