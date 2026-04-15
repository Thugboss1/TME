// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.pulsar.flightpath;

import java.util.Iterator;
import java.lang.reflect.InvocationTargetException;
import java.lang.annotation.Annotation;
import slimeknights.mantle.pulsar.flightpath.lib.AnnotationLocator;
import slimeknights.mantle.pulsar.flightpath.lib.BlackholeExceptionHandler;
import java.lang.reflect.Method;
import java.util.Set;
import java.util.Map;
import java.util.LinkedHashMap;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
public class Flightpath
{
    private final ISubscriberLocator locator;
    private final LinkedHashMap<Object, Map<Class, Set<Method>>> subscribers;
    private final Object lock;
    private IExceptionHandler exceptionHandler;
    
    public Flightpath() {
        this.subscribers = new LinkedHashMap<Object, Map<Class, Set<Method>>>();
        this.lock = new Object();
        this.exceptionHandler = new BlackholeExceptionHandler();
        this.locator = new AnnotationLocator(Airdrop.class);
    }
    
    public Flightpath(final ISubscriberLocator locator) {
        this.subscribers = new LinkedHashMap<Object, Map<Class, Set<Method>>>();
        this.lock = new Object();
        this.exceptionHandler = new BlackholeExceptionHandler();
        this.locator = locator;
    }
    
    public void setExceptionHandler(final IExceptionHandler handler) {
        synchronized (this.lock) {
            this.exceptionHandler = handler;
        }
    }
    
    public void register(final Object obj) {
        synchronized (this.lock) {
            if (this.subscribers.containsKey(obj)) {
                return;
            }
            this.subscribers.put(obj, this.locator.findSubscribers(obj));
        }
    }
    
    public void post(final Object evt) {
        synchronized (this.lock) {
            for (final Map.Entry<Object, Map<Class, Set<Method>>> ent : this.subscribers.entrySet()) {
                for (final Map.Entry<Class, Set<Method>> objEnt : ent.getValue().entrySet()) {
                    if (!objEnt.getKey().isAssignableFrom(evt.getClass())) {
                        continue;
                    }
                    final Set<Method> ms = objEnt.getValue();
                    for (final Method m : ms) {
                        try {
                            final boolean access = m.isAccessible();
                            m.setAccessible(true);
                            m.invoke(ent.getKey(), evt);
                            m.setAccessible(access);
                        }
                        catch (final InvocationTargetException ex) {
                            if (ex.getTargetException() instanceof Exception) {
                                this.exceptionHandler.handle((Exception)ex.getTargetException());
                            }
                            else {
                                this.exceptionHandler.handle(ex);
                            }
                        }
                        catch (final Exception ex2) {
                            this.exceptionHandler.handle(ex2);
                        }
                    }
                }
            }
            this.exceptionHandler.flush();
        }
    }
}
