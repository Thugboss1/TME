// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.util.DamageSource;
import java.util.List;

public class DamageSourceHelper
{
    private static final List<DamageSource> damageSources;
    
    public static DamageSource getDamageSource(final String sourceName) {
        for (final DamageSource source : DamageSourceHelper.damageSources) {
            if (source.func_76355_l().equals(sourceName)) {
                return source;
            }
        }
        return null;
    }
    
    public static void addDamageSource(final DamageSource source) {
        DamageSourceHelper.damageSources.add(source);
    }
    
    static {
        damageSources = new ArrayList<DamageSource>();
    }
}
