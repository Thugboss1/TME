// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.flightpath;

import javax.annotation.Nonnull;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.Map;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public interface ISubscriberLocator
{
    @Nonnull
    Map<Class, Set<Method>> findSubscribers(final Object p0);
}
