// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.utils;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.BlockPos;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n¨\u0006\f" }, d2 = { "Lnet/ndrei/teslacorelib/utils/BlockPosUtils;", "", "()V", "getCube", "Lnet/ndrei/teslacorelib/utils/BlockCube;", "entityPos", "Lnet/minecraft/util/math/BlockPos;", "facing", "Lnet/minecraft/util/EnumFacing;", "radius", "", "height", "tesla-core-lib" })
public final class BlockPosUtils
{
    public static final BlockPosUtils INSTANCE;
    
    @NotNull
    public final BlockCube getCube(@NotNull final BlockPos entityPos, @Nullable final EnumFacing facing, final int radius, final int height) {
        Intrinsics.checkParameterIsNotNull((Object)entityPos, "entityPos");
        BlockPos pos1;
        BlockPos pos2;
        if (facing != null) {
            if (facing == EnumFacing.UP) {
                final BlockPos func_177981_b = entityPos.func_177967_a(EnumFacing.EAST, radius).func_177967_a(EnumFacing.SOUTH, radius).func_177981_b(1);
                Intrinsics.checkExpressionValueIsNotNull((Object)func_177981_b, "entityPos\n              \u2026                   .up(1)");
                pos1 = func_177981_b;
                final BlockPos func_177981_b2 = entityPos.func_177967_a(EnumFacing.WEST, radius).func_177967_a(EnumFacing.NORTH, radius).func_177981_b(height);
                Intrinsics.checkExpressionValueIsNotNull((Object)func_177981_b2, "entityPos\n              \u2026              .up(height)");
                pos2 = func_177981_b2;
            }
            else if (facing == EnumFacing.DOWN) {
                final BlockPos func_177979_c = entityPos.func_177967_a(EnumFacing.EAST, radius).func_177967_a(EnumFacing.SOUTH, radius).func_177979_c(1);
                Intrinsics.checkExpressionValueIsNotNull((Object)func_177979_c, "entityPos\n              \u2026                 .down(1)");
                pos1 = func_177979_c;
                final BlockPos func_177979_c2 = entityPos.func_177967_a(EnumFacing.WEST, radius).func_177967_a(EnumFacing.NORTH, radius).func_177979_c(height);
                Intrinsics.checkExpressionValueIsNotNull((Object)func_177979_c2, "entityPos\n              \u2026            .down(height)");
                pos2 = func_177979_c2;
            }
            else {
                final EnumFacing left = facing.func_176735_f();
                final EnumFacing right = facing.func_176746_e();
                final BlockPos func_177967_a = entityPos.func_177967_a(left, radius).func_177967_a(facing, 1);
                Intrinsics.checkExpressionValueIsNotNull((Object)func_177967_a, "entityPos\n              \u2026       .offset(facing, 1)");
                pos1 = func_177967_a;
                final BlockPos func_177967_a2 = entityPos.func_177967_a(right, radius).func_177967_a(facing, radius * 2 + 1);
                Intrinsics.checkExpressionValueIsNotNull((Object)func_177967_a2, "entityPos\n              \u2026t(facing, radius * 2 + 1)");
                pos2 = func_177967_a2;
            }
        }
        else {
            pos1 = new BlockPos(entityPos.func_177958_n() - radius, entityPos.func_177956_o(), entityPos.func_177952_p() - radius);
            pos2 = new BlockPos(entityPos.func_177958_n() + radius, entityPos.func_177956_o(), entityPos.func_177952_p() + radius);
        }
        final BlockPos func_177967_a3 = pos2.func_177967_a(EnumFacing.UP, height - 1);
        Intrinsics.checkExpressionValueIsNotNull((Object)func_177967_a3, "pos2.offset(EnumFacing.UP, height - 1)");
        pos2 = func_177967_a3;
        return new BlockCube(pos1, pos2);
    }
    
    private BlockPosUtils() {
    }
    
    static {
        INSTANCE = new BlockPosUtils();
    }
}
