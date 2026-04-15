// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.block;

import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IDismantleable
{
    ArrayList<ItemStack> dismantleBlock(final World p0, final BlockPos p1, final IBlockState p2, final EntityPlayer p3, final boolean p4);
    
    boolean canDismantle(final World p0, final BlockPos p1, final IBlockState p2, final EntityPlayer p3);
}
