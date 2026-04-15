// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.storage;

import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import java.util.UUID;

public interface IWardStorageServer extends IWardStorage
{
    public static final UUID NIL_UUID = new UUID(0L, 0L);
    
    int getTotalWardOwners();
    
    boolean isWardOwner(final UUID p0);
    
    void setWard(final BlockPos p0, final UUID p1);
    
    void setWard(final BlockPos p0, final UUID p1, final World p2);
    
    void clearWard(final BlockPos p0);
    
    void clearWard(final BlockPos p0, final World p1);
    
    void clearAllWards();
    
    void clearAllWards(final World p0, final BlockPos p1);
    
    UUID getWard(final BlockPos p0);
    
    void removeOwner(final UUID p0);
    
    @Nullable
    NBTTagCompound fullSyncToClient(final Chunk p0, final UUID p1);
    
    @Nullable
    NBTTagCompound fullSyncToClient(final Chunk p0, final UUID p1, final boolean p2);
}
