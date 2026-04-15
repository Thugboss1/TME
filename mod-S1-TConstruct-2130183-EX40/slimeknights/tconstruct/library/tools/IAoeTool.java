// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools;

import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IAoeTool
{
    ImmutableList<BlockPos> getAOEBlocks(@Nonnull final ItemStack p0, final World p1, final EntityPlayer p2, final BlockPos p3);
    
    boolean isAoeHarvestTool();
}
