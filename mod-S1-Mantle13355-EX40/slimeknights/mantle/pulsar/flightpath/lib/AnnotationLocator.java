// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.flightpath.lib;

import javax.annotation.Nonnull;
import java.util.HashSet;
import java.util.HashMap;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.Map;
import java.lang.annotation.Annotation;
import javax.annotation.ParametersAreNonnullByDefault;
import slimeknights.mantle.pulsar.flightpath.ISubscriberLocator;

@ParametersAreNonnullByDefault
public class AnnotationLocator implements ISubscriberLocator
{
    private final Class<? extends Annotation> annotation;
    
    public AnnotationLocator(final Class<? extends Annotation> annotation) {
        this.annotation = annotation;
    }
    
    @Nonnull
    @Override
    public Map<Class, Set<Method>> findSubscribers(final Object obj) {
        final Map<Class, Set<Method>> methods = new HashMap<Class, Set<Method>>();
        for (final Method m : obj.getClass().getMethods()) {
            if (m.isAnnotationPresent(this.annotation) && m.getParameterTypes().length == 1) {
                final Class param = m.getParameterTypes()[0];
                if (!methods.containsKey(param)) {
                    methods.put(param, new HashSet<Method>());
                }
                methods.get(param).add(m);
            }
        }
        return methods;
    }
}
