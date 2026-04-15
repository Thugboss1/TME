// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.compatibility;

import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import net.minecraft.world.IBlockAccess;
import org.jetbrains.annotations.NotNull;
import net.minecraft.block.state.IBlockState;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0003H&¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/compatibility/IBlockColorDelegate;", "", "colorMultiplier", "", "state", "Lnet/minecraft/block/state/IBlockState;", "worldIn", "Lnet/minecraft/world/IBlockAccess;", "pos", "Lnet/minecraft/util/math/BlockPos;", "tintIndex", "tesla-core-lib" })
public interface IBlockColorDelegate
{
    int colorMultiplier(@NotNull final IBlockState p0, @Nullable final IBlockAccess p1, @Nullable final BlockPos p2, final int p3);
}
