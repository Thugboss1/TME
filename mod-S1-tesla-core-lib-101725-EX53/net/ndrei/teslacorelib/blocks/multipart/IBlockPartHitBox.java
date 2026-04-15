// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.AxisAlignedBB;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;", "", "aabb", "Lnet/minecraft/util/math/AxisAlignedBB;", "getAabb", "()Lnet/minecraft/util/math/AxisAlignedBB;", "tesla-core-lib" })
public interface IBlockPartHitBox
{
    @NotNull
    AxisAlignedBB getAabb();
}
