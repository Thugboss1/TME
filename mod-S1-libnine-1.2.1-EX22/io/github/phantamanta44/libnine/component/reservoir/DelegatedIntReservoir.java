// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.reservoir;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTTagCompound;
import io.github.phantamanta44.libnine.util.function.IIntBiConsumer;

public abstract class DelegatedIntReservoir implements IIntReservoir
{
    private final IIntReservoir backing;
    
    public DelegatedIntReservoir(final IIntReservoir backing) {
        this.backing = backing;
    }
    
    @Override
    public int getQuantity() {
        return this.backing.getQuantity();
    }
    
    @Override
    public void setQuantity(final int qty) {
        this.backing.setQuantity(qty);
    }
    
    @Override
    public void offsetQuantity(final int offset) {
        this.backing.offsetQuantity(offset);
    }
    
    @Override
    public int getCapacity() {
        return this.backing.getCapacity();
    }
    
    @Override
    public int getRemainingCapacity() {
        return this.backing.getRemainingCapacity();
    }
    
    @Override
    public int draw(final int amount, final boolean notSimulated) {
        return this.backing.draw(amount, notSimulated);
    }
    
    @Override
    public int offer(final int amount, final boolean notSimulated) {
        return this.backing.offer(amount, notSimulated);
    }
    
    @Override
    public void onQuantityChange(final IIntBiConsumer callback) {
        this.backing.onQuantityChange(callback);
    }
    
    @Override
    public void serNBT(final NBTTagCompound tag) {
        this.backing.serNBT(tag);
    }
    
    @Override
    public void deserNBT(final NBTTagCompound tag) {
        this.backing.deserNBT(tag);
    }
    
    @Override
    public void serBytes(final ByteUtils.Writer data) {
        this.backing.serBytes(data);
    }
    
    @Override
    public void deserBytes(final ByteUtils.Reader data) {
        this.backing.deserBytes(data);
    }
}
