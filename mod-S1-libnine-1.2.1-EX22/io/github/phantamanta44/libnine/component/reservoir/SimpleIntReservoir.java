// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.reservoir;

import io.github.phantamanta44.libnine.util.data.ByteUtils;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import io.github.phantamanta44.libnine.util.math.MathUtils;
import java.util.ArrayList;
import io.github.phantamanta44.libnine.util.function.IIntBiConsumer;
import java.util.Collection;

public class SimpleIntReservoir implements IIntReservoir
{
    private final int capacity;
    private final Collection<IIntBiConsumer> callbacks;
    private int qty;
    
    public SimpleIntReservoir(final int qty, final int capacity) {
        this.qty = qty;
        this.capacity = capacity;
        this.callbacks = new ArrayList<IIntBiConsumer>();
    }
    
    public SimpleIntReservoir(final int capacity) {
        this(0, capacity);
    }
    
    @Override
    public int getQuantity() {
        return this.qty;
    }
    
    @Override
    public void setQuantity(int qty) {
        qty = MathUtils.clamp(qty, 0, this.getCapacity());
        if (qty != this.qty) {
            final int oldQty = this.qty;
            this.qty = qty;
            for (final IIntBiConsumer callback : this.callbacks) {
                callback.accept(oldQty, qty);
            }
        }
    }
    
    @Override
    public int getCapacity() {
        return this.capacity;
    }
    
    @Override
    public int draw(final int amount, final boolean notSimulated) {
        final int toTransfer = Math.min(amount, this.getQuantity());
        if (notSimulated) {
            this.offsetQuantity(-toTransfer);
        }
        return toTransfer;
    }
    
    @Override
    public int offer(final int amount, final boolean notSimulated) {
        final int toTransfer = Math.min(amount, this.getRemainingCapacity());
        if (notSimulated) {
            this.offsetQuantity(toTransfer);
        }
        return toTransfer;
    }
    
    @Override
    public void onQuantityChange(final IIntBiConsumer callback) {
        this.callbacks.add(callback);
    }
    
    @Override
    public void serNBT(final NBTTagCompound tag) {
        tag.func_74768_a("Quantity", this.getQuantity());
    }
    
    @Override
    public void deserNBT(final NBTTagCompound tag) {
        this.setQuantity(tag.func_74762_e("Quantity"));
    }
    
    @Override
    public void serBytes(final ByteUtils.Writer data) {
        data.writeInt(this.getQuantity());
    }
    
    @Override
    public void deserBytes(final ByteUtils.Reader data) {
        this.setQuantity(data.readInt());
    }
}
