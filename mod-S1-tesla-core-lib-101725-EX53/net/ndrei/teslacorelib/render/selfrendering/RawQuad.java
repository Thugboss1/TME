// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad$Builder;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.vertex.VertexFormat;
import javax.vecmath.Tuple4d;
import kotlin.jvm.internal.Intrinsics;
import javax.vecmath.Matrix4d;
import javax.vecmath.Vector4d;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.Vec3d;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0091\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0015¢\u0006\u0002\u0010\u0019J\u000e\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u000203J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u000207J\u000e\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;J\f\u0010<\u001a\u00020\u0003*\u00020=H\u0002J\f\u0010>\u001a\u00020=*\u00020\u0003H\u0002J\f\u0010?\u001a\u00020\u0005*\u00020\u0005H\u0002J\f\u0010@\u001a\u00020\u0005*\u00020\u0005H\u0002R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\u0018\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010)R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010)R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010)R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010)¨\u0006A" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;", "", "p1", "Lnet/minecraft/util/math/Vec3d;", "u1", "", "v1", "p2", "u2", "v2", "p3", "u3", "v3", "p4", "u4", "v4", "side", "Lnet/minecraft/util/EnumFacing;", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "color", "", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "tintIndex", "(Lnet/minecraft/util/math/Vec3d;FFLnet/minecraft/util/math/Vec3d;FFLnet/minecraft/util/math/Vec3d;FFLnet/minecraft/util/math/Vec3d;FFLnet/minecraft/util/EnumFacing;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;ILnet/minecraftforge/common/model/TRSRTransformation;I)V", "getColor", "()I", "getP1", "()Lnet/minecraft/util/math/Vec3d;", "getP2", "getP3", "getP4", "getSide", "()Lnet/minecraft/util/EnumFacing;", "getSprite", "()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "getTintIndex", "getTransform", "()Lnet/minecraftforge/common/model/TRSRTransformation;", "getU1", "()F", "getU2", "getU3", "getU4", "getV1", "getV2", "getV3", "getV4", "applyMatrix", "matrix", "Ljavax/vecmath/Matrix4d;", "bake", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "draw", "", "buffer", "Lnet/minecraft/client/renderer/BufferBuilder;", "toVec3d", "Ljavax/vecmath/Vector4d;", "toVector4d", "u", "v", "tesla-core-lib" })
public final class RawQuad
{
    @NotNull
    private final Vec3d p1;
    private final float u1;
    private final float v1;
    @NotNull
    private final Vec3d p2;
    private final float u2;
    private final float v2;
    @NotNull
    private final Vec3d p3;
    private final float u3;
    private final float v3;
    @NotNull
    private final Vec3d p4;
    private final float u4;
    private final float v4;
    @NotNull
    private final EnumFacing side;
    @NotNull
    private final TextureAtlasSprite sprite;
    private final int color;
    @Nullable
    private final TRSRTransformation transform;
    private final int tintIndex;
    
    private final float u(final float $receiver) {
        return this.sprite.func_94214_a((double)$receiver);
    }
    
    private final float v(final float $receiver) {
        return this.sprite.func_94207_b((double)$receiver);
    }
    
    private final Vector4d toVector4d(@NotNull final Vec3d $receiver) {
        return new Vector4d($receiver.field_72450_a, $receiver.field_72448_b, $receiver.field_72449_c, 1.0);
    }
    
    private final Vec3d toVec3d(@NotNull final Vector4d $receiver) {
        return new Vec3d($receiver.x, $receiver.y, $receiver.z);
    }
    
    @NotNull
    public final RawQuad applyMatrix(@NotNull final Matrix4d matrix) {
        Intrinsics.checkParameterIsNotNull((Object)matrix, "matrix");
        final Vector4d it = this.toVector4d(this.p1);
        matrix.transform((Tuple4d)it);
        final Vec3d p1 = this.toVec3d(it);
        final Vector4d it2 = this.toVector4d(this.p2);
        matrix.transform((Tuple4d)it2);
        final Vec3d p2 = this.toVec3d(it2);
        final Vector4d it3 = this.toVector4d(this.p3);
        matrix.transform((Tuple4d)it3);
        final Vec3d p3 = this.toVec3d(it3);
        final Vector4d it4 = this.toVector4d(this.p4);
        matrix.transform((Tuple4d)it4);
        final Vec3d p4 = this.toVec3d(it4);
        return new RawQuad(p1, this.u1, this.v1, p2, this.u2, this.v2, p3, this.u3, this.v3, p4, this.u4, this.v4, this.side, this.sprite, this.color, this.transform, this.tintIndex);
    }
    
    @NotNull
    public final BakedQuad bake(@NotNull final VertexFormat format) {
        Intrinsics.checkParameterIsNotNull((Object)format, "format");
        final Vec3d normal = new Vec3d((double)this.side.func_82601_c(), (double)this.side.func_96559_d(), (double)this.side.func_82599_e());
        final UnpackedBakedQuad$Builder builder = new UnpackedBakedQuad$Builder(format);
        builder.setTexture(this.sprite);
        builder.setQuadOrientation(this.side);
        builder.setQuadTint(this.tintIndex);
        Baking_utilsKt.putVertex(builder, this.sprite, normal, this.p1.field_72450_a / 32.0, this.p1.field_72448_b / 32.0, this.p1.field_72449_c / 32.0, this.u(this.u1), this.v(this.v1), this.color, this.transform);
        Baking_utilsKt.putVertex(builder, this.sprite, normal, this.p2.field_72450_a / 32.0, this.p2.field_72448_b / 32.0, this.p2.field_72449_c / 32.0, this.u(this.u2), this.v(this.v2), this.color, this.transform);
        Baking_utilsKt.putVertex(builder, this.sprite, normal, this.p3.field_72450_a / 32.0, this.p3.field_72448_b / 32.0, this.p3.field_72449_c / 32.0, this.u(this.u3), this.v(this.v3), this.color, this.transform);
        Baking_utilsKt.putVertex(builder, this.sprite, normal, this.p4.field_72450_a / 32.0, this.p4.field_72448_b / 32.0, this.p4.field_72449_c / 32.0, this.u(this.u4), this.v(this.v4), this.color, this.transform);
        final UnpackedBakedQuad build = builder.build();
        Intrinsics.checkExpressionValueIsNotNull((Object)build, "builder.build()");
        return (BakedQuad)build;
    }
    
    public final void draw(@NotNull final BufferBuilder buffer) {
        Intrinsics.checkParameterIsNotNull((Object)buffer, "buffer");
        final int b = this.color & 0xFF;
        final int g = this.color >> 8 & 0xFF;
        final int r = this.color >> 16 & 0xFF;
        final int a = this.color >>> 24 & 0xFF;
        buffer.func_181662_b(this.p1.field_72450_a, this.p1.field_72448_b, this.p1.field_72449_c).func_187315_a((double)this.u(this.u1), (double)this.v(this.v1)).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(this.p2.field_72450_a, this.p2.field_72448_b, this.p2.field_72449_c).func_187315_a((double)this.u(this.u2), (double)this.v(this.v2)).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(this.p3.field_72450_a, this.p3.field_72448_b, this.p3.field_72449_c).func_187315_a((double)this.u(this.u3), (double)this.v(this.v3)).func_181669_b(r, g, b, a).func_181675_d();
        buffer.func_181662_b(this.p4.field_72450_a, this.p4.field_72448_b, this.p4.field_72449_c).func_187315_a((double)this.u(this.u4), (double)this.v(this.v4)).func_181669_b(r, g, b, a).func_181675_d();
    }
    
    @NotNull
    public final Vec3d getP1() {
        return this.p1;
    }
    
    public final float getU1() {
        return this.u1;
    }
    
    public final float getV1() {
        return this.v1;
    }
    
    @NotNull
    public final Vec3d getP2() {
        return this.p2;
    }
    
    public final float getU2() {
        return this.u2;
    }
    
    public final float getV2() {
        return this.v2;
    }
    
    @NotNull
    public final Vec3d getP3() {
        return this.p3;
    }
    
    public final float getU3() {
        return this.u3;
    }
    
    public final float getV3() {
        return this.v3;
    }
    
    @NotNull
    public final Vec3d getP4() {
        return this.p4;
    }
    
    public final float getU4() {
        return this.u4;
    }
    
    public final float getV4() {
        return this.v4;
    }
    
    @NotNull
    public final EnumFacing getSide() {
        return this.side;
    }
    
    @NotNull
    public final TextureAtlasSprite getSprite() {
        return this.sprite;
    }
    
    public final int getColor() {
        return this.color;
    }
    
    @Nullable
    public final TRSRTransformation getTransform() {
        return this.transform;
    }
    
    public final int getTintIndex() {
        return this.tintIndex;
    }
    
    public RawQuad(@NotNull final Vec3d p1, final float u1, final float v1, @NotNull final Vec3d p2, final float u2, final float v2, @NotNull final Vec3d p3, final float u3, final float v3, @NotNull final Vec3d p4, final float u4, final float v4, @NotNull final EnumFacing side, @NotNull final TextureAtlasSprite sprite, final int color, @Nullable final TRSRTransformation transform, final int tintIndex) {
        Intrinsics.checkParameterIsNotNull((Object)p1, "p1");
        Intrinsics.checkParameterIsNotNull((Object)p2, "p2");
        Intrinsics.checkParameterIsNotNull((Object)p3, "p3");
        Intrinsics.checkParameterIsNotNull((Object)p4, "p4");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        this.p1 = p1;
        this.u1 = u1;
        this.v1 = v1;
        this.p2 = p2;
        this.u2 = u2;
        this.v2 = v2;
        this.p3 = p3;
        this.u3 = u3;
        this.v3 = v3;
        this.p4 = p4;
        this.u4 = u4;
        this.v4 = v4;
        this.side = side;
        this.sprite = sprite;
        this.color = color;
        this.transform = transform;
        this.tintIndex = tintIndex;
    }
}
