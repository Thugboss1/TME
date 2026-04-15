// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public interface IBlockRotatable
{
    void rotateAfterPlacement(final EntityPlayer p0, final World p1, final BlockPos p2, final EnumFacing p3);
}
