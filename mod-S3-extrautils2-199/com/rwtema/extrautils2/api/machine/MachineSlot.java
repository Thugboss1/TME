// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

public abstract class MachineSlot<T>
{
    public final String name;
    public final int color;
    public final boolean optional;
    public final int stackCapacity;
    
    protected MachineSlot(final String name, final int color, final boolean optional, final int stackCapacity) {
        this.name = name;
        this.color = color;
        this.optional = optional;
        this.stackCapacity = stackCapacity;
    }
}
