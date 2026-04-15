// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables;

import com.zeitheron.hammercore.utils.base.SideLocal;
import net.minecraft.util.ResourceLocation;

public abstract class BaseVariable<T> implements IVariable<T>
{
    protected final ResourceLocation id;
    protected final SideLocal<T> storage;
    protected boolean isDirty;
    
    public BaseVariable(final ResourceLocation id) {
        this.storage = this.createStorage();
        this.id = id;
    }
    
    protected abstract boolean hasChanged(final T p0, final T p1);
    
    protected SideLocal<T> createStorage() {
        return SideLocal.createEmpty();
    }
    
    @Override
    public ResourceLocation getId() {
        return this.id;
    }
    
    @Override
    public T get() {
        return this.storage.get();
    }
    
    @Override
    public void set(final T t) {
        final T value = this.get();
        if (this.hasChanged(value, t)) {
            this.storage.set(t);
            this.isDirty = true;
        }
    }
    
    @Override
    public boolean hasChanged() {
        return this.isDirty;
    }
    
    @Override
    public void setNotChanged() {
        this.isDirty = false;
    }
}
