// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class PostLoadingHandler
{
    private static Map<String, List<Runnable>> events;
    
    protected static void runPostLoadingEvents() {
        for (final Map.Entry<String, List<Runnable>> m : PostLoadingHandler.events.entrySet()) {
            System.out.println("[KONKRETE] Running PostLoadingEvents for mod: " + m.getKey());
            for (final Runnable r : m.getValue()) {
                r.run();
            }
            System.out.println("[KONKRETE] PostLoadingEvents completed for mod: " + m.getKey());
        }
    }
    
    protected static void addEvent(final String modid, final Runnable event) {
        if (!PostLoadingHandler.events.containsKey(modid)) {
            PostLoadingHandler.events.put(modid, new ArrayList<Runnable>());
        }
        PostLoadingHandler.events.get(modid).add(event);
    }
    
    static {
        PostLoadingHandler.events = new HashMap<String, List<Runnable>>();
    }
}
