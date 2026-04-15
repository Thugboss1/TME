// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.AxisAlignedBB;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox;", "Lnet/ndrei/teslacorelib/blocks/multipart/IBlockPartHitBox;", "aabb", "Lnet/minecraft/util/math/AxisAlignedBB;", "(Lnet/minecraft/util/math/AxisAlignedBB;)V", "getAabb", "()Lnet/minecraft/util/math/AxisAlignedBB;", "Companion", "tesla-core-lib" })
public class BlockPartHitBox implements IBlockPartHitBox
{
    @NotNull
    private final AxisAlignedBB aabb;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public AxisAlignedBB getAabb() {
        return this.aabb;
    }
    
    public BlockPartHitBox(@NotNull final AxisAlignedBB aabb) {
        Intrinsics.checkParameterIsNotNull((Object)aabb, "aabb");
        this.aabb = aabb;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J>\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J6\u0010\r\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J6\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006J6\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006J6\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006¨\u0006\u0014" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox$Companion;", "", "()V", "big", "Lnet/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox;", "size", "", "x1", "y1", "z1", "x2", "y2", "z2", "big16", "big16Sized", "width", "height", "depth", "big32", "big32Sized", "tesla-core-lib" })
    public static final class Companion
    {
        @NotNull
        public final BlockPartHitBox big(final double size, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
            return new BlockPartHitBox(new AxisAlignedBB(x1 / size, y1 / size, z1 / size, x2 / size, y2 / size, z2 / size));
        }
        
        @NotNull
        public final BlockPartHitBox big16(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
            return this.big(16.0, x1, y1, z1, x2, y2, z2);
        }
        
        @NotNull
        public final BlockPartHitBox big16Sized(final double x1, final double y1, final double z1, final double width, final double height, final double depth) {
            return this.big16(x1, y1, z1, x1 + width, y1 + height, z1 + depth);
        }
        
        @NotNull
        public final BlockPartHitBox big32(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
            return this.big(32.0, x1, y1, z1, x2, y2, z2);
        }
        
        @NotNull
        public final BlockPartHitBox big32Sized(final double x1, final double y1, final double z1, final double width, final double height, final double depth) {
            return this.big32(x1, y1, z1, x1 + width, y1 + height, z1 + depth);
        }
        
        private Companion() {
        }
    }
}
