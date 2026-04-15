// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;

public interface ITinkerStationBlock
{
    int getGuiNumber(final IBlockState p0);
    
    boolean openGui(final EntityPlayer p0, final World p1, final BlockPos p2);
}
