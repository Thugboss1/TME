// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage;

import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import appeng.api.storage.data.IItemList;
import appeng.api.storage.data.IAEStack;

public interface IStorageChannel<T extends IAEStack<T>>
{
    default int transferFactor() {
        return 1;
    }
    
    default int getUnitsPerByte() {
        return 8;
    }
    
    @Nonnull
    IItemList<T> createList();
    
    @Nullable
    T createStack(@Nonnull final Object p0);
    
    @Nullable
    T readFromPacket(@Nonnull final ByteBuf p0) throws IOException;
    
    @Nullable
    T createFromNBT(@Nonnull final NBTTagCompound p0);
}
