// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.iface;

import javax.annotation.Nullable;
import WayofTime.bloodmagic.block.enums.BloodRuneType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public interface IBloodRune
{
    @Nullable
    BloodRuneType getBloodRune(final IBlockAccess p0, final BlockPos p1, final IBlockState p2);
}
