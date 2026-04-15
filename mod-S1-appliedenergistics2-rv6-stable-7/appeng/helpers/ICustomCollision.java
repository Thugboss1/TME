// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ICustomCollision
{
    Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World p0, final BlockPos p1, final Entity p2, final boolean p3);
    
    void addCollidingBlockToList(final World p0, final BlockPos p1, final AxisAlignedBB p2, final List<AxisAlignedBB> p3, final Entity p4);
}
