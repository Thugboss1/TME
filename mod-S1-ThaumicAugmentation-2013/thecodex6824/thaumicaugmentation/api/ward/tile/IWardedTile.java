// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.ward.tile;

import net.minecraft.entity.EntityLivingBase;
import java.util.UUID;
import net.minecraft.util.math.BlockPos;

public interface IWardedTile
{
    BlockPos getPosition();
    
    String getUniqueTypeID();
    
    void setOwner(final UUID p0);
    
    UUID getOwner();
    
    boolean hasPermission(final EntityLivingBase p0);
}
