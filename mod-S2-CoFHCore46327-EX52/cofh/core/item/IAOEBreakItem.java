// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item;

import com.google.common.collect.ImmutableList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;

public interface IAOEBreakItem
{
    ImmutableList<BlockPos> getAOEBlocks(final ItemStack p0, final BlockPos p1, final EntityPlayer p2);
    
    default float getReachDistance(final ItemStack stack) {
        return 4.5f;
    }
}
