// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface IHiveDrop
{
    IBee getBeeType(final IBlockAccess p0, final BlockPos p1);
    
    NonNullList<ItemStack> getExtraItems(final IBlockAccess p0, final BlockPos p1, final int p2);
    
    double getChance(final IBlockAccess p0, final BlockPos p1, final int p2);
    
    double getIgnobleChance(final IBlockAccess p0, final BlockPos p1, final int p2);
}
