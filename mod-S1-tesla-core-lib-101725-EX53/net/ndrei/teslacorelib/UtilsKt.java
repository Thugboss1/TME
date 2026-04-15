// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.BlockPos;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t" }, d2 = { "getFacingFromEntity", "Lnet/minecraft/util/EnumFacing;", "pos", "Lnet/minecraft/util/math/BlockPos;", "entityX", "", "entityZ", "entity", "Lnet/minecraft/entity/Entity;", "tesla-core-lib" })
public final class UtilsKt
{
    @NotNull
    public static final EnumFacing getFacingFromEntity(@NotNull final BlockPos pos, @NotNull final Entity entity) {
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        Intrinsics.checkParameterIsNotNull((Object)entity, "entity");
        return getFacingFromEntity(pos, entity.field_70165_t, entity.field_70161_v);
    }
    
    @NotNull
    public static final EnumFacing getFacingFromEntity(@NotNull final BlockPos pos, final double entityX, final double entityZ) {
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        final EnumFacing func_176737_a = EnumFacing.func_176737_a((float)(entityX - pos.func_177958_n()), 0.0f, (float)(entityZ - pos.func_177952_p()));
        Intrinsics.checkExpressionValueIsNotNull((Object)func_176737_a, "EnumFacing.getFacingFrom\u2026tityZ - pos.z).toFloat())");
        return func_176737_a;
    }
}
