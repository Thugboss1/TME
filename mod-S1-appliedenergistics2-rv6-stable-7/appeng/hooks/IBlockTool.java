// 
// Decompiled by Procyon v0.6.0
// 

package appeng.hooks;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IBlockTool
{
    EnumActionResult onItemUse(final ItemStack p0, final EntityPlayer p1, final World p2, final BlockPos p3, final EnumHand p4, final EnumFacing p5, final float p6, final float p7, final float p8);
    
    EnumActionResult onItemUse(final EntityPlayer p0, final World p1, final BlockPos p2, final EnumHand p3, final EnumFacing p4, final float p5, final float p6, final float p7);
}
