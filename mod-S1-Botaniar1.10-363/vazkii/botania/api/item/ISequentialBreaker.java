// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface ISequentialBreaker
{
    void breakOtherBlock(final EntityPlayer p0, final ItemStack p1, final BlockPos p2, final BlockPos p3, final EnumFacing p4);
    
    boolean disposeOfTrashBlocks(final ItemStack p0);
}
