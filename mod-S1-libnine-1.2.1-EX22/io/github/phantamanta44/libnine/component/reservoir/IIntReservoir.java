// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.reservoir;

import io.github.phantamanta44.libnine.util.function.IIntBiConsumer;
import io.github.phantamanta44.libnine.util.data.ISerializable;

public interface IIntReservoir extends ISerializable
{
    int getQuantity();
    
    void setQuantity(final int p0);
    
    default void offsetQuantity(final int offset) {
        this.setQuantity(this.getQuantity() + offset);
    }
    
    int getCapacity();
    
    default int getRemainingCapacity() {
        return this.getCapacity() - this.getQuantity();
    }
    
    int draw(final int p0, final boolean p1);
    
    int offer(final int p0, final boolean p1);
    
    void onQuantityChange(final IIntBiConsumer p0);
}
