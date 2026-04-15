// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.item;

import io.netty.buffer.ByteBuf;
import appeng.api.storage.data.IAEStack;

public abstract class AEStack<StackType extends IAEStack<StackType>> implements IAEStack<StackType>
{
    private boolean isCraftable;
    private long stackSize;
    private long countRequestable;
    
    protected static long getPacketValue(final byte type, final ByteBuf tag) {
        if (type == 0) {
            long l = tag.readByte();
            l += 128L;
            return l;
        }
        if (type == 1) {
            long l = tag.readShort();
            l += 32768L;
            return l;
        }
        if (type == 2) {
            long l = tag.readInt();
            l += 2147483648L;
            return l;
        }
        return tag.readLong();
    }
    
    @Override
    public long getStackSize() {
        return this.stackSize;
    }
    
    @Override
    public StackType setStackSize(final long ss) {
        this.stackSize = ss;
        return (StackType)this;
    }
    
    @Override
    public long getCountRequestable() {
        return this.countRequestable;
    }
    
    @Override
    public StackType setCountRequestable(final long countRequestable) {
        this.countRequestable = countRequestable;
        return (StackType)this;
    }
    
    @Override
    public boolean isCraftable() {
        return this.isCraftable;
    }
    
    @Override
    public StackType setCraftable(final boolean isCraftable) {
        this.isCraftable = isCraftable;
        return (StackType)this;
    }
    
    @Override
    public StackType reset() {
        this.setCountRequestable(this.stackSize = 0L);
        this.setCraftable(false);
        return (StackType)this;
    }
    
    @Override
    public StackType empty() {
        final StackType dup = this.copy();
        dup.reset();
        return dup;
    }
    
    @Override
    public boolean isMeaningful() {
        return this.stackSize != 0L || this.countRequestable > 0L || this.isCraftable;
    }
    
    @Override
    public void incStackSize(final long i) {
        this.stackSize += i;
    }
    
    @Override
    public void decStackSize(final long i) {
        this.stackSize -= i;
    }
    
    @Override
    public void incCountRequestable(final long i) {
        this.countRequestable += i;
    }
    
    @Override
    public void decCountRequestable(final long i) {
        this.countRequestable -= i;
    }
    
    protected byte getType(final long num) {
        if (num <= 255L) {
            return 0;
        }
        if (num <= 65535L) {
            return 1;
        }
        if (num <= 4294967295L) {
            return 2;
        }
        return 3;
    }
    
    protected abstract boolean hasTagCompound();
    
    protected void putPacketValue(final ByteBuf tag, final long num) {
        if (num <= 255L) {
            tag.writeByte((int)(byte)(num - 128L));
        }
        else if (num <= 65535L) {
            tag.writeShort((int)(short)(num - 32768L));
        }
        else if (num <= 4294967295L) {
            tag.writeInt((int)(num - 2147483648L));
        }
        else {
            tag.writeLong(num);
        }
    }
}
