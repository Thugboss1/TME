// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.capabilities.wrench;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.items.TeslaWrench;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JP\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H&¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/wrench/ITeslaWrenchHandler;", "", "onWrenchUse", "Lnet/minecraft/util/EnumActionResult;", "wrench", "Lnet/ndrei/teslacorelib/items/TeslaWrench;", "player", "Lnet/minecraft/entity/player/EntityPlayer;", "world", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "hand", "Lnet/minecraft/util/EnumHand;", "facing", "Lnet/minecraft/util/EnumFacing;", "hitX", "", "hitY", "hitZ", "tesla-core-lib" })
public interface ITeslaWrenchHandler
{
    @NotNull
    EnumActionResult onWrenchUse(@NotNull final TeslaWrench p0, @NotNull final EntityPlayer p1, @NotNull final World p2, @NotNull final BlockPos p3, @NotNull final EnumHand p4, @NotNull final EnumFacing p5, final float p6, final float p7, final float p8);
}
