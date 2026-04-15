// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.worldgen;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;

public interface ITreeBlockType
{
    void setDirection(final EnumFacing p0);
    
    boolean setBlock(final World p0, final BlockPos p1);
}
