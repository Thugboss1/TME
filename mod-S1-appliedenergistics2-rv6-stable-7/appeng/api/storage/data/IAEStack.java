// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage.data;

import net.minecraft.item.ItemStack;
import appeng.api.storage.IStorageChannel;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import appeng.api.config.FuzzyMode;
import net.minecraft.nbt.NBTTagCompound;

public interface IAEStack<T extends IAEStack<T>>
{
    void add(final T p0);
    
    long getStackSize();
    
    T setStackSize(final long p0);
    
    long getCountRequestable();
    
    T setCountRequestable(final long p0);
    
    boolean isCraftable();
    
    T setCraftable(final boolean p0);
    
    T reset();
    
    boolean isMeaningful();
    
    void incStackSize(final long p0);
    
    void decStackSize(final long p0);
    
    void incCountRequestable(final long p0);
    
    void decCountRequestable(final long p0);
    
    void writeToNBT(final NBTTagCompound p0);
    
    boolean equals(final Object p0);
    
    boolean fuzzyComparison(final T p0, final FuzzyMode p1);
    
    void writeToPacket(final ByteBuf p0) throws IOException;
    
    T copy();
    
    T empty();
    
    boolean isItem();
    
    boolean isFluid();
    
    IStorageChannel<T> getChannel();
    
    ItemStack asItemStackRepresentation();
}
