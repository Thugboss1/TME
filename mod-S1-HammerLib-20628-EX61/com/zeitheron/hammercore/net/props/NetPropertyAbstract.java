// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.props;

import net.minecraft.nbt.NBTTagCompound;

public abstract class NetPropertyAbstract<T>
{
    protected final IPropertyChangeHandler handler;
    protected final int id;
    protected T value;
    public boolean syncOnChange;
    
    public NetPropertyAbstract(final IPropertyChangeHandler handler) {
        this.syncOnChange = true;
        this.handler = handler;
        this.id = handler.registerProperty(this);
    }
    
    public NetPropertyAbstract(final IPropertyChangeHandler handler, final T initialValue) {
        this.syncOnChange = true;
        this.handler = handler;
        this.id = handler.registerProperty(this);
        this.value = initialValue;
    }
    
    public int getId() {
        return this.id;
    }
    
    public abstract NBTTagCompound writeToNBT(final NBTTagCompound p0);
    
    public abstract void readFromNBT(final NBTTagCompound p0);
    
    public T get() {
        return this.value;
    }
    
    public void set(final T val) {
        if (!equals(val, this.value)) {
            this.value = val;
            this.handler.notifyOfChange(this);
            if (this.syncOnChange) {
                this.handler.sendChangesToNearby();
            }
        }
    }
    
    private static boolean equals(final Object a, final Object b) {
        return a == b || (a != null && b != null && (a.equals(b) && b.equals(a)));
    }
}
