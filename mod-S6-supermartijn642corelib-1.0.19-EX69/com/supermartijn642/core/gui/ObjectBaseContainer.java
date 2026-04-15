// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;

public abstract class ObjectBaseContainer<T> extends BaseContainer
{
    public ObjectBaseContainer(final EntityPlayer player) {
        super(player);
    }
    
    @Override
    protected void addSlots(final EntityPlayer player) {
        final T object = this.getObjectOrClose();
        if (object != null) {
            this.addSlots(player, object);
        }
    }
    
    protected abstract void addSlots(final EntityPlayer p0, @Nonnull final T p1);
    
    @Nullable
    protected T getObjectOrClose() {
        final T object = this.getObject();
        if (object == null) {
            this.player.func_71053_j();
        }
        return object;
    }
    
    @Nullable
    protected abstract T getObject();
}
