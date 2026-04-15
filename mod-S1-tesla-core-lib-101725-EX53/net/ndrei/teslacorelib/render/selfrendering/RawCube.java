// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import java.util.LinkedHashMap;
import net.minecraft.client.renderer.BufferBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.util.math.Vec2f;
import java.util.Iterator;
import javax.vecmath.Matrix4d;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B!\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u000fJ\u0006\u0010\u001a\u001a\u00020\u0000J\u0010\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\fJ0\u0010\u001d\u001a\u00020\u001e2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u001a\u0010(\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010)\u001a\u00020\fH\u0016J\u000e\u0010*\u001a\u00020\u00002\u0006\u0010*\u001a\u00020+J\u0010\u0010,\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020.H\u0016J\u0010\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u001c\u001a\u00020\fJ\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020201H\u0016J\b\u00103\u001a\u00020\u0012H\u0002J<\u00104\u001a\b\u0012\u0004\u0012\u00020!0 2\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001082\b\u00109\u001a\u0004\u0018\u00010\u000f2\u0006\u0010:\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0016J\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020<012\u0006\u0010$\u001a\u00020%J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010=\u001a\u00020\u00002\u0006\u0010=\u001a\u00020+J&\u0010>\u001a\u00020\u00002\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020@2\u0006\u0010C\u001a\u00020@J\u0016\u0010>\u001a\u00020\u00002\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020ER\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006G" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/RawCube;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "Lnet/ndrei/teslacorelib/render/selfrendering/IRawFigure;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakeable;", "Lnet/ndrei/teslacorelib/render/selfrendering/IDrawable;", "p1", "Lnet/minecraft/util/math/Vec3d;", "p2", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "(Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V", "autoUVFlag", "", "dualSideFlag", "lastSide", "Lnet/minecraft/util/EnumFacing;", "map", "", "Lnet/ndrei/teslacorelib/render/selfrendering/RawCubeSideInfo;", "getP1", "()Lnet/minecraft/util/math/Vec3d;", "getP2", "getSprite", "()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "addFace", "face", "addMissingFaces", "autoUV", "flag", "bake", "", "quads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "matrix", "Ljavax/vecmath/Matrix4d;", "clone", "reTexture", "color", "", "draw", "buffer", "Lnet/minecraft/client/renderer/BufferBuilder;", "dualSide", "getFaces", "", "Lnet/ndrei/teslacorelib/render/selfrendering/IRawFace;", "getLastSideInfo", "getQuads", "state", "Lnet/minecraft/block/state/IBlockState;", "stack", "Lnet/minecraft/item/ItemStack;", "side", "vertexFormat", "getRawQuads", "Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;", "tint", "uv", "u1", "", "v1", "u2", "v2", "t1", "Lnet/minecraft/util/math/Vec2f;", "t2", "tesla-core-lib" })
public final class RawCube implements IBakery, IRawFigure, IBakeable, IDrawable
{
    private final Map<EnumFacing, RawCubeSideInfo> map;
    private EnumFacing lastSide;
    private boolean autoUVFlag;
    private boolean dualSideFlag;
    @NotNull
    private final Vec3d p1;
    @NotNull
    private final Vec3d p2;
    @Nullable
    private final TextureAtlasSprite sprite;
    
    @NotNull
    @Override
    public List<BakedQuad> getQuads(@Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, @NotNull final VertexFormat vertexFormat, @NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)vertexFormat, "vertexFormat");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        final List it = new ArrayList();
        IBakeable.DefaultImpls.bake$default((IBakeable)this, it, vertexFormat, transform, (Matrix4d)null, 8, (Object)null);
        return it;
    }
    
    @NotNull
    @Override
    public List<IRawFace> getFaces() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.map:Ljava/util/Map;
        //     4: astore_1        /* $receiver$iv */
        //     5: aload_1         /* $receiver$iv */
        //     6: astore_2       
        //     7: new             Ljava/util/ArrayList;
        //    10: dup            
        //    11: aload_1         /* $receiver$iv */
        //    12: invokeinterface java/util/Map.size:()I
        //    17: invokespecial   java/util/ArrayList.<init>:(I)V
        //    20: checkcast       Ljava/util/Collection;
        //    23: astore_3        /* destination$iv$iv */
        //    24: aload_2         /* $receiver$iv$iv */
        //    25: astore          4
        //    27: aload           4
        //    29: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    34: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    39: astore          5
        //    41: aload           5
        //    43: invokeinterface java/util/Iterator.hasNext:()Z
        //    48: ifeq            115
        //    51: aload           5
        //    53: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    58: checkcast       Ljava/util/Map$Entry;
        //    61: astore          item$iv$iv
        //    63: aload_3         /* destination$iv$iv */
        //    64: aload           item$iv$iv
        //    66: astore          7
        //    68: astore          11
        //    70: new             Lnet/ndrei/teslacorelib/render/selfrendering/RawCube$getFaces$1$1;
        //    73: dup            
        //    74: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawCube$getFaces$1$1.<init>:()V
        //    77: aload           it
        //    79: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    84: checkcast       Lnet/minecraft/util/EnumFacing;
        //    87: aload           it
        //    89: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    94: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawCubeSideInfo;
        //    97: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawCube$getFaces$1$1.initialize:(Lnet/minecraft/util/EnumFacing;Lnet/ndrei/teslacorelib/render/selfrendering/RawCubeSideInfo;)Lnet/ndrei/teslacorelib/render/selfrendering/RawCube$getFaces$1$1;
        //   100: astore          12
        //   102: aload           11
        //   104: aload           12
        //   106: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   111: pop            
        //   112: goto            41
        //   115: aload_3         /* destination$iv$iv */
        //   116: checkcast       Ljava/util/List;
        //   119: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lnet/ndrei/teslacorelib/render/selfrendering/IRawFace;>;
        //    StackMapTable: 00 02 FF 00 29 00 06 07 00 02 07 00 82 07 00 82 07 00 8B 07 00 82 07 00 97 00 00 FB 00 49
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @NotNull
    @Override
    public RawCube clone(@Nullable final TextureAtlasSprite sprite, final boolean reTexture) {
        final RawCube it;
        final RawCube rawCube = it = new RawCube(this.p1, this.p2, this.sprite);
        final Map $receiver$iv = this.map;
        for (final Map.Entry pair : $receiver$iv.entrySet()) {
            final Map.Entry element$iv = pair;
            it.map.put(pair.getKey(), pair.getValue().clone());
            if (reTexture || sprite != null) {
                final RawCubeSideInfo value = it.map.get(pair.getKey());
                if (value == null) {
                    Intrinsics.throwNpe();
                }
                value.setSprite(sprite);
            }
        }
        return rawCube;
    }
    
    @NotNull
    public final RawCube addFace(@NotNull final EnumFacing face) {
        Intrinsics.checkParameterIsNotNull((Object)face, "face");
        final RawCube it = this;
        this.map.put(face, new RawCubeSideInfo(null, null, null, false, 0, 0, 63, null));
        this.lastSide = face;
        final RawCubeSideInfo it2 = this.getLastSideInfo();
        if (this.autoUVFlag) {
            it2.autoUV(this, face);
        }
        it2.setBothSides(this.dualSideFlag);
        return this;
    }
    
    private final RawCubeSideInfo getLastSideInfo() {
        RawCubeSideInfo rawCubeSideInfo2;
        RawCubeSideInfo rawCubeSideInfo;
        if (this.lastSide != null) {
            final Map<EnumFacing, RawCubeSideInfo> map = this.map;
            final EnumFacing lastSide = this.lastSide;
            if (lastSide == null) {
                Intrinsics.throwNpe();
            }
            rawCubeSideInfo = (rawCubeSideInfo2 = map.get(lastSide));
        }
        else {
            rawCubeSideInfo = (rawCubeSideInfo2 = null);
        }
        if (rawCubeSideInfo2 != null) {
            return rawCubeSideInfo;
        }
        throw new Exception("No side created yet!");
    }
    
    @NotNull
    public final RawCube sprite(@NotNull final TextureAtlasSprite sprite) {
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        final RawCube it = this;
        this.getLastSideInfo().setSprite(sprite);
        return this;
    }
    
    @NotNull
    public final RawCube autoUV(final boolean flag) {
        final RawCube it = this;
        if (this.lastSide != null) {
            throw new Exception("You can only set this before creating any sides!");
        }
        this.autoUVFlag = flag;
        return this;
    }
    
    @NotNull
    public final RawCube uv(final float u1, final float v1, final float u2, final float v2) {
        return this.uv(new Vec2f(u1, v1), new Vec2f(u2, v2));
    }
    
    @NotNull
    public final RawCube uv(@NotNull final Vec2f t1, @NotNull final Vec2f t2) {
        Intrinsics.checkParameterIsNotNull((Object)t1, "t1");
        Intrinsics.checkParameterIsNotNull((Object)t2, "t2");
        final RawCube it = this;
        final RawCubeSideInfo it2 = this.getLastSideInfo();
        it2.setFrom(t1);
        it2.setTo(t2);
        return this;
    }
    
    @NotNull
    public final RawCube color(final int color) {
        final RawCube it = this;
        this.getLastSideInfo().setColor(color);
        return this;
    }
    
    @NotNull
    public final RawCube tint(final int tint) {
        final RawCube it = this;
        this.getLastSideInfo().setTint(tint);
        return this;
    }
    
    @NotNull
    public final RawCube dualSide(final boolean flag) {
        final RawCube it = this;
        if (this.lastSide != null) {
            this.getLastSideInfo().setBothSides(flag);
        }
        else {
            this.dualSideFlag = flag;
        }
        return this;
    }
    
    @NotNull
    public final RawCube addMissingFaces() {
        final EnumFacing[] field_82609_l = EnumFacing.field_82609_l;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_82609_l, "EnumFacing.VALUES");
        for (final EnumFacing it : field_82609_l) {
            final Object element$iv = it;
            if (!this.map.containsKey(it)) {
                final EnumFacing face = it;
                Intrinsics.checkExpressionValueIsNotNull((Object)face, "it");
                this.addFace(face);
            }
        }
        return this;
    }
    
    @NotNull
    public final List<RawQuad> getRawQuads(@NotNull final TRSRTransformation transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "transform"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: new             Ljava/util/ArrayList;
        //     9: dup            
        //    10: invokespecial   java/util/ArrayList.<init>:()V
        //    13: checkcast       Ljava/util/List;
        //    16: astore_2        /* rawrs */
        //    17: new             Ljavax/vecmath/Vector3f;
        //    20: dup            
        //    21: aload_0         /* this */
        //    22: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.p1:Lnet/minecraft/util/math/Vec3d;
        //    25: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //    28: d2f            
        //    29: aload_0         /* this */
        //    30: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.p1:Lnet/minecraft/util/math/Vec3d;
        //    33: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //    36: d2f            
        //    37: aload_0         /* this */
        //    38: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.p1:Lnet/minecraft/util/math/Vec3d;
        //    41: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //    44: d2f            
        //    45: invokespecial   javax/vecmath/Vector3f.<init>:(FFF)V
        //    48: astore_3        /* p1 */
        //    49: new             Ljavax/vecmath/Vector3f;
        //    52: dup            
        //    53: aload_0         /* this */
        //    54: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.p2:Lnet/minecraft/util/math/Vec3d;
        //    57: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //    60: d2f            
        //    61: aload_0         /* this */
        //    62: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.p2:Lnet/minecraft/util/math/Vec3d;
        //    65: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //    68: d2f            
        //    69: aload_0         /* this */
        //    70: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.p2:Lnet/minecraft/util/math/Vec3d;
        //    73: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //    76: d2f            
        //    77: invokespecial   javax/vecmath/Vector3f.<init>:(FFF)V
        //    80: astore          p2
        //    82: aload_3         /* p1 */
        //    83: getfield        javax/vecmath/Vector3f.x:F
        //    86: aload           p2
        //    88: getfield        javax/vecmath/Vector3f.x:F
        //    91: fcmpg          
        //    92: ifge            120
        //    95: new             Lkotlin/Pair;
        //    98: dup            
        //    99: aload_3         /* p1 */
        //   100: getfield        javax/vecmath/Vector3f.x:F
        //   103: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   106: aload           p2
        //   108: getfield        javax/vecmath/Vector3f.x:F
        //   111: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   114: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   117: goto            142
        //   120: new             Lkotlin/Pair;
        //   123: dup            
        //   124: aload           p2
        //   126: getfield        javax/vecmath/Vector3f.x:F
        //   129: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   132: aload_3         /* p1 */
        //   133: getfield        javax/vecmath/Vector3f.x:F
        //   136: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   139: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   142: astore          7
        //   144: aload           7
        //   146: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   149: checkcast       Ljava/lang/Number;
        //   152: invokevirtual   java/lang/Number.floatValue:()F
        //   155: fstore          5
        //   157: aload           7
        //   159: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   162: checkcast       Ljava/lang/Number;
        //   165: invokevirtual   java/lang/Number.floatValue:()F
        //   168: fstore          x2
        //   170: aload_3         /* p1 */
        //   171: getfield        javax/vecmath/Vector3f.y:F
        //   174: aload           p2
        //   176: getfield        javax/vecmath/Vector3f.y:F
        //   179: fcmpg          
        //   180: ifge            208
        //   183: new             Lkotlin/Pair;
        //   186: dup            
        //   187: aload_3         /* p1 */
        //   188: getfield        javax/vecmath/Vector3f.y:F
        //   191: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   194: aload           p2
        //   196: getfield        javax/vecmath/Vector3f.y:F
        //   199: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   202: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   205: goto            230
        //   208: new             Lkotlin/Pair;
        //   211: dup            
        //   212: aload           p2
        //   214: getfield        javax/vecmath/Vector3f.y:F
        //   217: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   220: aload_3         /* p1 */
        //   221: getfield        javax/vecmath/Vector3f.y:F
        //   224: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   227: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   230: astore          9
        //   232: aload           9
        //   234: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   237: checkcast       Ljava/lang/Number;
        //   240: invokevirtual   java/lang/Number.floatValue:()F
        //   243: fstore          7
        //   245: aload           9
        //   247: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   250: checkcast       Ljava/lang/Number;
        //   253: invokevirtual   java/lang/Number.floatValue:()F
        //   256: fstore          y2
        //   258: aload_3         /* p1 */
        //   259: getfield        javax/vecmath/Vector3f.z:F
        //   262: aload           p2
        //   264: getfield        javax/vecmath/Vector3f.z:F
        //   267: fcmpg          
        //   268: ifge            296
        //   271: new             Lkotlin/Pair;
        //   274: dup            
        //   275: aload_3         /* p1 */
        //   276: getfield        javax/vecmath/Vector3f.z:F
        //   279: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   282: aload           p2
        //   284: getfield        javax/vecmath/Vector3f.z:F
        //   287: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   290: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   293: goto            318
        //   296: new             Lkotlin/Pair;
        //   299: dup            
        //   300: aload           p2
        //   302: getfield        javax/vecmath/Vector3f.z:F
        //   305: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   308: aload_3         /* p1 */
        //   309: getfield        javax/vecmath/Vector3f.z:F
        //   312: invokestatic    java/lang/Float.valueOf:(F)Ljava/lang/Float;
        //   315: invokespecial   kotlin/Pair.<init>:(Ljava/lang/Object;Ljava/lang/Object;)V
        //   318: astore          11
        //   320: aload           11
        //   322: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   325: checkcast       Ljava/lang/Number;
        //   328: invokevirtual   java/lang/Number.floatValue:()F
        //   331: fstore          9
        //   333: aload           11
        //   335: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   338: checkcast       Ljava/lang/Number;
        //   341: invokevirtual   java/lang/Number.floatValue:()F
        //   344: fstore          z2
        //   346: aload_0         /* this */
        //   347: getfield        net/ndrei/teslacorelib/render/selfrendering/RawCube.map:Ljava/util/Map;
        //   350: new             Lnet/ndrei/teslacorelib/render/selfrendering/RawCube$getRawQuads$1;
        //   353: dup            
        //   354: aload_0         /* this */
        //   355: fload           x1
        //   357: fload           y1
        //   359: fload           z1
        //   361: fload           x2
        //   363: fload           y2
        //   365: fload           z2
        //   367: aload_2         /* rawrs */
        //   368: aload_1         /* transform */
        //   369: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawCube$getRawQuads$1.<init>:(Lnet/ndrei/teslacorelib/render/selfrendering/RawCube;FFFFFFLjava/util/List;Lnet/minecraftforge/common/model/TRSRTransformation;)V
        //   372: checkcast       Ljava/util/function/BiConsumer;
        //   375: invokeinterface java/util/Map.forEach:(Ljava/util/function/BiConsumer;)V
        //   380: aload_2         /* rawrs */
        //   381: areturn        
        //    Signature:
        //  (Lnet/minecraftforge/common/model/TRSRTransformation;)Ljava/util/List<Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;>;
        //    StackMapTable: 00 06 FE 00 78 07 00 72 07 01 3C 07 01 3C 55 07 01 50 FE 00 41 02 02 07 01 50 55 07 01 50 FF 00 41 00 0A 07 00 02 07 01 6D 07 00 72 07 01 3C 07 01 3C 02 02 02 02 07 01 50 00 00 55 07 01 50
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void bake(@NotNull final List<BakedQuad> quads, @NotNull final VertexFormat format, @NotNull final TRSRTransformation transform, @Nullable final Matrix4d matrix) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc_w           "quads"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload_2         /* format */
        //     8: ldc_w           "format"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_3         /* transform */
        //    15: ldc             "transform"
        //    17: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    20: aload_0         /* this */
        //    21: aload_3         /* transform */
        //    22: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawCube.getRawQuads:(Lnet/minecraftforge/common/model/TRSRTransformation;)Ljava/util/List;
        //    25: checkcast       Ljava/lang/Iterable;
        //    28: astore          $receiver$iv
        //    30: aload           $receiver$iv
        //    32: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    37: astore          6
        //    39: aload           6
        //    41: invokeinterface java/util/Iterator.hasNext:()Z
        //    46: ifeq            133
        //    49: aload           6
        //    51: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    56: astore          item$iv
        //    58: aload_1         /* quads */
        //    59: checkcast       Ljava/util/Collection;
        //    62: aload           item$iv
        //    64: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;
        //    67: astore          8
        //    69: astore          16
        //    71: aload           it
        //    73: aload           matrix
        //    75: dup            
        //    76: ifnull          82
        //    79: goto            111
        //    82: pop            
        //    83: new             Ljavax/vecmath/Matrix4d;
        //    86: dup            
        //    87: invokespecial   javax/vecmath/Matrix4d.<init>:()V
        //    90: astore          9
        //    92: astore          10
        //    94: aload           9
        //    96: astore          it
        //    98: aload           it
        //   100: invokevirtual   javax/vecmath/Matrix4d.setIdentity:()V
        //   103: aload           9
        //   105: astore          12
        //   107: aload           10
        //   109: aload           12
        //   111: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawQuad.applyMatrix:(Ljavax/vecmath/Matrix4d;)Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;
        //   114: aload_2         /* format */
        //   115: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawQuad.bake:(Lnet/minecraft/client/renderer/vertex/VertexFormat;)Lnet/minecraft/client/renderer/block/model/BakedQuad;
        //   118: astore          17
        //   120: aload           16
        //   122: aload           17
        //   124: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   129: pop            
        //   130: goto            39
        //   133: aload_1         /* quads */
        //   134: checkcast       Ljava/util/Collection;
        //   137: pop            
        //   138: return         
        //    Signature:
        //  (Ljava/util/List<Lnet/minecraft/client/renderer/block/model/BakedQuad;>;Lnet/minecraft/client/renderer/vertex/VertexFormat;Lnet/minecraftforge/common/model/TRSRTransformation;Ljavax/vecmath/Matrix4d;)V
        //    StackMapTable: 00 04 FD 00 27 07 01 85 07 00 97 FF 00 2A 00 11 07 00 02 07 00 72 07 01 8A 07 01 6D 07 01 8C 07 01 85 07 00 97 07 00 04 07 01 88 00 00 00 00 00 00 00 07 00 8B 00 02 07 01 88 07 01 8C FF 00 1C 00 11 07 00 02 07 00 72 07 01 8A 07 01 6D 07 01 8C 07 01 85 07 00 97 07 00 04 07 01 88 00 00 00 00 00 00 00 07 00 8B 00 02 07 01 88 07 01 8C FF 00 15 00 07 07 00 02 07 00 72 07 01 8A 07 01 6D 07 01 8C 07 01 85 07 00 97 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.ast.AstBuilder.convertLocalVariables(AstBuilder.java:2945)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2501)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:144)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public void draw(@NotNull final BufferBuilder buffer) {
        Intrinsics.checkParameterIsNotNull((Object)buffer, "buffer");
        final TRSRTransformation identity = TRSRTransformation.identity();
        Intrinsics.checkExpressionValueIsNotNull((Object)identity, "TRSRTransformation.identity()");
        final Iterable $receiver$iv = this.getRawQuads(identity);
        for (final Object element$iv : $receiver$iv) {
            final RawQuad it = (RawQuad)element$iv;
            it.draw(buffer);
        }
    }
    
    @NotNull
    public final Vec3d getP1() {
        return this.p1;
    }
    
    @NotNull
    public final Vec3d getP2() {
        return this.p2;
    }
    
    @Nullable
    public final TextureAtlasSprite getSprite() {
        return this.sprite;
    }
    
    public RawCube(@NotNull final Vec3d p1, @NotNull final Vec3d p2, @Nullable final TextureAtlasSprite sprite) {
        Intrinsics.checkParameterIsNotNull((Object)p1, "p1");
        Intrinsics.checkParameterIsNotNull((Object)p2, "p2");
        this.p1 = p1;
        this.p2 = p2;
        this.sprite = sprite;
        this.map = new LinkedHashMap<EnumFacing, RawCubeSideInfo>();
    }
}
