// 
// Decompiled by Procyon v0.6.0
// 

package appeng.me;

import appeng.core.AELog;
import java.util.HashSet;
import java.util.List;
import appeng.api.networking.IMachineSet;
import java.util.Iterator;
import java.util.function.Consumer;
import appeng.api.networking.IGridNode;
import java.util.ArrayList;
import appeng.api.networking.IGridHost;
import java.lang.reflect.Method;
import java.util.HashMap;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkEvent;
import java.util.Map;
import java.util.Collection;

public class NetworkEventBus
{
    private static final Collection<Class> READ_CLASSES;
    private static final Map<Class<? extends MENetworkEvent>, Map<Class, MENetworkEventInfo>> EVENTS;
    
    void readClass(final Class listAs, final Class c) {
        if (NetworkEventBus.READ_CLASSES.contains(c)) {
            return;
        }
        NetworkEventBus.READ_CLASSES.add(c);
        try {
            for (final Method m : c.getMethods()) {
                final MENetworkEventSubscribe s = m.getAnnotation(MENetworkEventSubscribe.class);
                if (s != null) {
                    final Class[] types = m.getParameterTypes();
                    if (types.length != 1) {
                        throw new IllegalStateException("Invalid ME Network Event Subscriber, " + m.getName() + " must have exactly 1 parameter.");
                    }
                    if (!MENetworkEvent.class.isAssignableFrom(types[0])) {
                        throw new IllegalStateException("Invalid ME Network Event Subscriber, " + m.getName() + "s Parameter must extend MENetworkEvent.");
                    }
                    Map<Class, MENetworkEventInfo> classEvents = NetworkEventBus.EVENTS.get(types[0]);
                    if (classEvents == null) {
                        NetworkEventBus.EVENTS.put(types[0], classEvents = new HashMap<Class, MENetworkEventInfo>());
                    }
                    MENetworkEventInfo thisEvent = classEvents.get(listAs);
                    if (thisEvent == null) {
                        thisEvent = new MENetworkEventInfo();
                    }
                    thisEvent.Add(types[0], c, m);
                    classEvents.put(listAs, thisEvent);
                }
            }
        }
        catch (final Throwable t) {
            throw new IllegalStateException("Error while adding " + c.getName() + " to event bus", t);
        }
    }
    
    MENetworkEvent postEvent(final Grid g, final MENetworkEvent e) {
        final Map<Class, MENetworkEventInfo> subscribers = NetworkEventBus.EVENTS.get(e.getClass());
        int x = 0;
        try {
            if (subscribers != null) {
                for (final Map.Entry<Class, MENetworkEventInfo> subscriber : subscribers.entrySet()) {
                    final MENetworkEventInfo target = subscriber.getValue();
                    final GridCacheWrapper cache = g.getCaches().get(subscriber.getKey());
                    if (cache != null) {
                        ++x;
                        target.invoke(cache.getCache(), e);
                    }
                    final IMachineSet machines = g.getMachines(subscriber.getKey());
                    final List<IGridNode> work = new ArrayList<IGridNode>(machines.size());
                    machines.forEach(work::add);
                    for (final IGridNode obj : work) {
                        if (machines.contains(obj)) {
                            ++x;
                            target.invoke(obj.getMachine(), e);
                        }
                    }
                }
            }
        }
        catch (final NetworkEventDone networkEventDone) {}
        e.setVisitedObjects(x);
        return e;
    }
    
    MENetworkEvent postEventTo(final Grid grid, final GridNode node, final MENetworkEvent e) {
        final Map<Class, MENetworkEventInfo> subscribers = NetworkEventBus.EVENTS.get(e.getClass());
        int x = 0;
        try {
            if (subscribers != null) {
                final MENetworkEventInfo target = subscribers.get(node.getMachineClass());
                if (target != null) {
                    ++x;
                    target.invoke(node.getMachine(), e);
                }
            }
        }
        catch (final NetworkEventDone networkEventDone) {}
        e.setVisitedObjects(x);
        return e;
    }
    
    static {
        READ_CLASSES = new HashSet<Class>();
        EVENTS = new HashMap<Class<? extends MENetworkEvent>, Map<Class, MENetworkEventInfo>>();
    }
    
    private static class NetworkEventDone extends Throwable
    {
        private static final long serialVersionUID = -3079021487019171205L;
    }
    
    private class EventMethod
    {
        private final Class objClass;
        private final Method objMethod;
        private final Class objEvent;
        
        public EventMethod(final Class Event, final Class ObjClass, final Method ObjMethod) {
            this.objClass = ObjClass;
            this.objMethod = ObjMethod;
            this.objEvent = Event;
        }
        
        private void invoke(final Object obj, final MENetworkEvent e) throws NetworkEventDone {
            try {
                this.objMethod.invoke(obj, e);
            }
            catch (final Throwable e2) {
                AELog.error("[AppEng] Network Event caused exception:", new Object[0]);
                AELog.error("Class: %1s, Object: %2s", obj.getClass().getName(), obj.toString());
                AELog.info(e2);
                throw new IllegalStateException(e2);
            }
            if (e.isCanceled()) {
                throw new NetworkEventDone();
            }
        }
    }
    
    private class MENetworkEventInfo
    {
        private final List<EventMethod> methods;
        
        private MENetworkEventInfo() {
            this.methods = new ArrayList<EventMethod>();
        }
        
        private void Add(final Class Event, final Class ObjClass, final Method ObjMethod) {
            this.methods.add(new EventMethod(Event, ObjClass, ObjMethod));
        }
        
        private void invoke(final Object obj, final MENetworkEvent e) throws NetworkEventDone {
            for (final EventMethod em : this.methods) {
                em.invoke(obj, e);
            }
        }
    }
}
