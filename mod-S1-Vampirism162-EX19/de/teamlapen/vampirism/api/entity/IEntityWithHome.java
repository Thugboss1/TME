// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.util.math.AxisAlignedBB;

public interface IEntityWithHome
{
    @Nullable
    AxisAlignedBB getHome();
    
    void setHome(@Nullable final AxisAlignedBB p0);
    
    BlockPos getHomePosition();
    
    default boolean isWithinHomeDistance(final int posX, final int posY, final int posZ) {
        return this.isWithinHomeDistance(posX, posY, (double)posZ);
    }
    
    boolean isWithinHomeDistance(final double p0, final double p1, final double p2);
    
    default boolean isWithinHomeDistance(final BlockPos pos) {
        return this.isWithinHomeDistance(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    void setHomeArea(final BlockPos p0, final int p1);
}
