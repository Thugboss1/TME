// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.harvest;

import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface IHarvestHandler
{
    boolean harvest(final World p0, final BlockPos p1, final IBlockState p2, final List<ItemStack> p3);
    
    boolean test(final World p0, final BlockPos p1, final IBlockState p2);
}
