// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.component;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IInteraction
{
    public interface RightClick
    {
        void onRightClick(final World p0, final BlockPos p1, final IBlockState p2, final EntityPlayer p3, final EnumHand p4, final EnumFacing p5, final float p6, final float p7, final float p8);
    }
    
    public interface Invalidation
    {
        void onInvalidation();
    }
    
    public interface ChunkUnload
    {
        void onChunkUnload();
    }
}
