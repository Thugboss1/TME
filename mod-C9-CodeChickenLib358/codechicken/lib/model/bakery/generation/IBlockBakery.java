// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery.generation;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.property.IExtendedBlockState;

public interface IBlockBakery extends IItemBakery
{
    @SideOnly(Side.CLIENT)
    IExtendedBlockState handleState(final IExtendedBlockState p0, final IBlockAccess p1, final BlockPos p2);
}
