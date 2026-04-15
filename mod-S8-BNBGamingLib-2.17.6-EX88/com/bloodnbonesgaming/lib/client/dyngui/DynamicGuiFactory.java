// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.client.dyngui;

import com.google.common.collect.Maps;
import java.util.Map;

public class DynamicGuiFactory
{
    public static DynamicGuiFactory INSTANCE;
    private final Map<Class<?>, DynamicGuiScreen> generatedScreens;
    
    public DynamicGuiFactory() {
        this.generatedScreens = Maps.newIdentityHashMap();
    }
    
    public boolean generateScreen(final Class<?> clazz) {
        if (!this.generatedScreens.containsKey(clazz)) {
            this.generatedScreens.put(clazz, new DynamicGuiScreen());
            return true;
        }
        return false;
    }
    
    public DynamicGuiScreen getScreen(final Class<?> clazz) {
        this.generateScreen(clazz);
        return this.generatedScreens.get(clazz);
    }
    
    static {
        DynamicGuiFactory.INSTANCE = new DynamicGuiFactory();
    }
}
