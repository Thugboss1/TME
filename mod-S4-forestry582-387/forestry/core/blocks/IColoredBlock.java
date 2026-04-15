// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;

public interface IColoredBlock
{
    @SideOnly(Side.CLIENT)
    int colorMultiplier(final IBlockState p0, @Nullable final IBlockAccess p1, @Nullable final BlockPos p2, final int p3);
}
