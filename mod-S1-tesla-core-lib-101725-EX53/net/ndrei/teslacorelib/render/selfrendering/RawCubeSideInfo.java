// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.util.EnumFacing$Axis;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u0016\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018¨\u0006(" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/RawCubeSideInfo;", "", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "from", "Lnet/minecraft/util/math/Vec2f;", "to", "bothSides", "", "color", "", "tint", "(Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/util/math/Vec2f;ZII)V", "getBothSides", "()Z", "setBothSides", "(Z)V", "getColor", "()I", "setColor", "(I)V", "getFrom", "()Lnet/minecraft/util/math/Vec2f;", "setFrom", "(Lnet/minecraft/util/math/Vec2f;)V", "getSprite", "()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "setSprite", "(Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V", "getTint", "setTint", "getTo", "setTo", "autoUV", "", "cube", "Lnet/ndrei/teslacorelib/render/selfrendering/RawCube;", "face", "Lnet/minecraft/util/EnumFacing;", "clone", "tesla-core-lib" })
public final class RawCubeSideInfo
{
    @Nullable
    private TextureAtlasSprite sprite;
    @NotNull
    private Vec2f from;
    @NotNull
    private Vec2f to;
    private boolean bothSides;
    private int color;
    private int tint;
    
    public final void autoUV(@NotNull final RawCube cube, @NotNull final EnumFacing face) {
        Intrinsics.checkParameterIsNotNull((Object)cube, "cube");
        Intrinsics.checkParameterIsNotNull((Object)face, "face");
        final EnumFacing$Axis func_176740_k = face.func_176740_k();
        if (func_176740_k == null) {
            Intrinsics.throwNpe();
        }
        switch (RawCubeSideInfo$WhenMappings.$EnumSwitchMapping$0[func_176740_k.ordinal()]) {
            case 1: {
                this.from = new Vec2f((float)(Math.min(cube.getP1().field_72449_c, cube.getP2().field_72449_c) / 2.0), 16.0f - (float)(Math.min(cube.getP1().field_72448_b, cube.getP2().field_72448_b) / 2.0));
                this.to = new Vec2f((float)(Math.max(cube.getP1().field_72449_c, cube.getP2().field_72449_c) / 2.0), 16.0f - (float)(Math.max(cube.getP1().field_72448_b, cube.getP2().field_72448_b) / 2.0));
                break;
            }
            case 2: {
                this.from = new Vec2f((float)(Math.min(cube.getP1().field_72450_a, cube.getP2().field_72450_a) / 2.0), 16.0f - (float)(Math.min(cube.getP1().field_72449_c, cube.getP2().field_72449_c) / 2.0));
                this.to = new Vec2f((float)(Math.max(cube.getP1().field_72450_a, cube.getP2().field_72450_a) / 2.0), 16.0f - (float)(Math.max(cube.getP1().field_72449_c, cube.getP2().field_72449_c) / 2.0));
                break;
            }
            case 3: {
                this.from = new Vec2f((float)(Math.min(cube.getP1().field_72450_a, cube.getP2().field_72450_a) / 2.0), 16.0f - (float)(Math.min(cube.getP1().field_72448_b, cube.getP2().field_72448_b) / 2.0));
                this.to = new Vec2f((float)(Math.max(cube.getP1().field_72450_a, cube.getP2().field_72450_a) / 2.0), 16.0f - (float)(Math.max(cube.getP1().field_72448_b, cube.getP2().field_72448_b) / 2.0));
                break;
            }
        }
    }
    
    @NotNull
    public final RawCubeSideInfo clone() {
        return new RawCubeSideInfo(this.sprite, this.from, this.to, this.bothSides, this.color, this.tint);
    }
    
    @Nullable
    public final TextureAtlasSprite getSprite() {
        return this.sprite;
    }
    
    public final void setSprite(@Nullable final TextureAtlasSprite <set-?>) {
        this.sprite = <set-?>;
    }
    
    @NotNull
    public final Vec2f getFrom() {
        return this.from;
    }
    
    public final void setFrom(@NotNull final Vec2f <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        this.from = <set-?>;
    }
    
    @NotNull
    public final Vec2f getTo() {
        return this.to;
    }
    
    public final void setTo(@NotNull final Vec2f <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        this.to = <set-?>;
    }
    
    public final boolean getBothSides() {
        return this.bothSides;
    }
    
    public final void setBothSides(final boolean <set-?>) {
        this.bothSides = <set-?>;
    }
    
    public final int getColor() {
        return this.color;
    }
    
    public final void setColor(final int <set-?>) {
        this.color = <set-?>;
    }
    
    public final int getTint() {
        return this.tint;
    }
    
    public final void setTint(final int <set-?>) {
        this.tint = <set-?>;
    }
    
    public RawCubeSideInfo(@Nullable final TextureAtlasSprite sprite, @NotNull final Vec2f from, @NotNull final Vec2f to, final boolean bothSides, final int color, final int tint) {
        Intrinsics.checkParameterIsNotNull((Object)from, "from");
        Intrinsics.checkParameterIsNotNull((Object)to, "to");
        this.sprite = sprite;
        this.from = from;
        this.to = to;
        this.bothSides = bothSides;
        this.color = color;
        this.tint = tint;
    }
    
    public RawCubeSideInfo() {
        this(null, null, null, false, 0, 0, 63, null);
    }
}
