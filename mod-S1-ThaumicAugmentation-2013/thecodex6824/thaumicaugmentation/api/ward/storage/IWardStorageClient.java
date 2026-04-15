// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.storage;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;

public interface IWardStorageClient extends IWardStorage
{
    void clearWard(final BlockPos p0);
    
    void clearAllWards();
    
    void setWard(final BlockPos p0, final ClientWardStorageValue p1);
    
    ClientWardStorageValue getWard(final BlockPos p0);
    
    void deserializeNBT(final NBTTagCompound p0);
}
