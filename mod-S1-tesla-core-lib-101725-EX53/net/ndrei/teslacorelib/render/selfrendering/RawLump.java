// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import net.minecraft.util.EnumFacing$AxisDirection;
import net.minecraft.util.EnumFacing$Axis;
import kotlin.TuplesKt;
import kotlin.Pair;
import javax.vecmath.Vector2d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.renderer.BufferBuilder;
import javax.vecmath.Matrix4d;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraftforge.common.model.TRSRTransformation;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import kotlin.collections.CollectionsKt;
import java.util.List;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 42\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00014B\u0005¢\u0006\u0002\u0010\u0005JU\u0010\t\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017JK\u0010\t\u001a\u00020\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0019J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\bJ0\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\u001a\u0010$\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010%\u001a\u00020\u0016H\u0016J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0016J\u000e\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0*H\u0016J<\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00072\b\u0010,\u001a\u0004\u0018\u00010-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010\u00122\u0006\u00101\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0016J\u0014\u00102\u001a\b\u0012\u0004\u0012\u0002030\u00072\u0006\u0010 \u001a\u00020!R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;", "Lnet/ndrei/teslacorelib/render/selfrendering/IRawFigure;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakeable;", "Lnet/ndrei/teslacorelib/render/selfrendering/IDrawable;", "()V", "faces", "", "Lnet/ndrei/teslacorelib/render/selfrendering/RawLumpFace;", "addFace", "points", "", "Lnet/minecraft/util/math/Vec3d;", "uvs", "Lnet/minecraft/util/math/Vec2f;", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "face", "Lnet/minecraft/util/EnumFacing;", "colors", "", "bothSides", "", "([Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;Z)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;", "color", "([Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;IZ)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;", "bake", "", "quads", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "format", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "matrix", "Ljavax/vecmath/Matrix4d;", "clone", "reTexture", "draw", "buffer", "Lnet/minecraft/client/renderer/BufferBuilder;", "getFaces", "", "getQuads", "state", "Lnet/minecraft/block/state/IBlockState;", "stack", "Lnet/minecraft/item/ItemStack;", "side", "vertexFormat", "getRawQauds", "Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;", "Companion", "tesla-core-lib" })
public final class RawLump implements IRawFigure, IBakery, IBakeable, IDrawable
{
    private final List<RawLumpFace> faces;
    public static final Companion Companion;
    
    @NotNull
    @Override
    public List<RawLumpFace> getFaces() {
        return CollectionsKt.toList((Iterable)this.faces);
    }
    
    @NotNull
    public final RawLump addFace(@NotNull final Vec3d[] points, @NotNull final Vec2f[] uvs, @Nullable final TextureAtlasSprite sprite, @NotNull final EnumFacing face, final int color, final boolean bothSides) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "points"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* uvs */
        //     7: ldc             "uvs"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload           face
        //    14: ldc             "face"
        //    16: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    19: aload_0         /* this */
        //    20: new             Lnet/ndrei/teslacorelib/render/selfrendering/RawLumpFace;
        //    23: dup            
        //    24: aload_1         /* points */
        //    25: aload_2         /* uvs */
        //    26: aload_3         /* sprite */
        //    27: aload           face
        //    29: aload_1         /* points */
        //    30: astore          7
        //    32: astore          23
        //    34: astore          22
        //    36: astore          21
        //    38: astore          20
        //    40: astore          19
        //    42: astore          18
        //    44: astore          17
        //    46: aload           $receiver$iv
        //    48: astore          8
        //    50: new             Ljava/util/ArrayList;
        //    53: dup            
        //    54: aload           $receiver$iv
        //    56: arraylength    
        //    57: invokespecial   java/util/ArrayList.<init>:(I)V
        //    60: checkcast       Ljava/util/Collection;
        //    63: astore          destination$iv$iv
        //    65: aload           $receiver$iv$iv
        //    67: arraylength    
        //    68: istore          10
        //    70: iconst_0       
        //    71: istore          11
        //    73: iload           11
        //    75: iload           10
        //    77: if_icmpge       118
        //    80: aload           $receiver$iv$iv
        //    82: iload           11
        //    84: aaload         
        //    85: astore          item$iv$iv
        //    87: aload           destination$iv$iv
        //    89: aload           item$iv$iv
        //    91: astore          13
        //    93: astore          24
        //    95: iload           color
        //    97: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   100: astore          25
        //   102: aload           24
        //   104: aload           25
        //   106: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   111: pop            
        //   112: iinc            11, 1
        //   115: goto            73
        //   118: aload           destination$iv$iv
        //   120: checkcast       Ljava/util/List;
        //   123: astore          24
        //   125: aload           17
        //   127: aload           18
        //   129: aload           19
        //   131: aload           20
        //   133: aload           21
        //   135: aload           22
        //   137: aload           23
        //   139: aload           24
        //   141: checkcast       Ljava/util/Collection;
        //   144: astore          7
        //   146: astore          23
        //   148: astore          22
        //   150: astore          21
        //   152: astore          20
        //   154: astore          19
        //   156: astore          18
        //   158: astore          17
        //   160: aload           $receiver$iv
        //   162: astore          thisCollection$iv
        //   164: aload           thisCollection$iv
        //   166: iconst_0       
        //   167: anewarray       Ljava/lang/Integer;
        //   170: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   175: dup            
        //   176: ifnonnull       189
        //   179: new             Lkotlin/TypeCastException;
        //   182: dup            
        //   183: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   185: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   188: athrow         
        //   189: astore          24
        //   191: aload           17
        //   193: aload           18
        //   195: aload           19
        //   197: aload           20
        //   199: aload           21
        //   201: aload           22
        //   203: aload           23
        //   205: aload           24
        //   207: checkcast       [Ljava/lang/Integer;
        //   210: iload           bothSides
        //   212: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.<init>:([Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;Z)V
        //   215: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLumpFace;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
        //   218: areturn        
        //    StackMapTable: 00 03 FF 00 49 00 18 07 00 02 07 00 71 07 00 73 07 00 75 07 00 77 01 01 07 00 71 07 00 71 07 00 6F 01 01 00 00 00 00 00 07 00 02 08 00 14 08 00 14 07 00 71 07 00 73 07 00 75 07 00 77 00 00 2C FF 00 46 00 19 07 00 02 07 00 71 07 00 73 07 00 75 07 00 77 01 01 07 00 6F 07 00 6F 07 00 6F 01 01 00 00 00 00 00 07 00 02 08 00 14 08 00 14 07 00 71 07 00 73 07 00 75 07 00 77 07 00 83 00 01 07 00 90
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
    public final RawLump addFace(@NotNull final Vec3d[] points, @NotNull final Vec2f[] uvs, @Nullable final TextureAtlasSprite sprite, @NotNull final EnumFacing face, @Nullable final Integer[] colors, final boolean bothSides) {
        Intrinsics.checkParameterIsNotNull((Object)points, "points");
        Intrinsics.checkParameterIsNotNull((Object)uvs, "uvs");
        Intrinsics.checkParameterIsNotNull((Object)face, "face");
        return this.addFace(new RawLumpFace(points, uvs, sprite, face, colors, bothSides));
    }
    
    @NotNull
    public final RawLump addFace(@NotNull final RawLumpFace face) {
        Intrinsics.checkParameterIsNotNull((Object)face, "face");
        final RawLump it = this;
        it.faces.add(face);
        return this;
    }
    
    @NotNull
    public final List<RawQuad> getRawQauds(@NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        final List rawrs = new ArrayList();
        final Iterable $receiver$iv = this.faces;
        for (final Object element$iv : $receiver$iv) {
            final RawLumpFace it = (RawLumpFace)element$iv;
            it.bake(rawrs, transform);
        }
        return rawrs;
    }
    
    @NotNull
    @Override
    public List<BakedQuad> getQuads(@Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, @NotNull final VertexFormat vertexFormat, @NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)vertexFormat, "vertexFormat");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        final List it = new ArrayList();
        IBakeable.DefaultImpls.bake$default((IBakeable)this, it, vertexFormat, transform, (Matrix4d)null, 8, (Object)null);
        return it;
    }
    
    @Override
    public void bake(@NotNull final List<BakedQuad> quads, @NotNull final VertexFormat format, @NotNull final TRSRTransformation transform, @Nullable final Matrix4d matrix) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "quads"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_2         /* format */
        //     7: ldc             "format"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_3         /* transform */
        //    13: ldc             "transform"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: aload_0         /* this */
        //    19: aload_3         /* transform */
        //    20: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawLump.getRawQauds:(Lnet/minecraftforge/common/model/TRSRTransformation;)Ljava/util/List;
        //    23: checkcast       Ljava/lang/Iterable;
        //    26: astore          $receiver$iv
        //    28: aload           $receiver$iv
        //    30: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    35: astore          6
        //    37: aload           6
        //    39: invokeinterface java/util/Iterator.hasNext:()Z
        //    44: ifeq            131
        //    47: aload           6
        //    49: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    54: astore          item$iv
        //    56: aload_1         /* quads */
        //    57: checkcast       Ljava/util/Collection;
        //    60: aload           item$iv
        //    62: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;
        //    65: astore          8
        //    67: astore          16
        //    69: aload           it
        //    71: aload           matrix
        //    73: dup            
        //    74: ifnull          80
        //    77: goto            109
        //    80: pop            
        //    81: new             Ljavax/vecmath/Matrix4d;
        //    84: dup            
        //    85: invokespecial   javax/vecmath/Matrix4d.<init>:()V
        //    88: astore          9
        //    90: astore          10
        //    92: aload           9
        //    94: astore          it
        //    96: aload           it
        //    98: invokevirtual   javax/vecmath/Matrix4d.setIdentity:()V
        //   101: aload           9
        //   103: astore          12
        //   105: aload           10
        //   107: aload           12
        //   109: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawQuad.applyMatrix:(Ljavax/vecmath/Matrix4d;)Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;
        //   112: aload_2         /* format */
        //   113: invokevirtual   net/ndrei/teslacorelib/render/selfrendering/RawQuad.bake:(Lnet/minecraft/client/renderer/vertex/VertexFormat;)Lnet/minecraft/client/renderer/block/model/BakedQuad;
        //   116: astore          17
        //   118: aload           16
        //   120: aload           17
        //   122: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   127: pop            
        //   128: goto            37
        //   131: aload_1         /* quads */
        //   132: checkcast       Ljava/util/Collection;
        //   135: pop            
        //   136: return         
        //    Signature:
        //  (Ljava/util/List<Lnet/minecraft/client/renderer/block/model/BakedQuad;>;Lnet/minecraft/client/renderer/vertex/VertexFormat;Lnet/minecraftforge/common/model/TRSRTransformation;Ljavax/vecmath/Matrix4d;)V
        //    StackMapTable: 00 04 FD 00 25 07 00 54 07 00 BB FF 00 2A 00 11 07 00 02 07 00 83 07 00 DD 07 00 B9 07 00 DF 07 00 54 07 00 BB 07 00 04 07 00 DB 00 00 00 00 00 00 00 07 00 6F 00 02 07 00 DB 07 00 DF FF 00 1C 00 11 07 00 02 07 00 83 07 00 DD 07 00 B9 07 00 DF 07 00 54 07 00 BB 07 00 04 07 00 DB 00 00 00 00 00 00 00 07 00 6F 00 02 07 00 DB 07 00 DF FF 00 15 00 07 07 00 02 07 00 83 07 00 DD 07 00 B9 07 00 DF 07 00 54 07 00 BB 00 00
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
        final Iterable $receiver$iv = this.getRawQauds(identity);
        for (final Object element$iv : $receiver$iv) {
            final RawQuad it = (RawQuad)element$iv;
            it.draw(buffer);
        }
    }
    
    @NotNull
    @Override
    public RawLump clone(@Nullable final TextureAtlasSprite sprite, final boolean reTexture) {
        final RawLump it = new RawLump();
        final Iterable $receiver$iv = this.faces;
        for (final Object element$iv : $receiver$iv) {
            final RawLumpFace face = (RawLumpFace)element$iv;
            final RawLumpFace f = face.clone();
            if (sprite != null || reTexture) {
                f.setSprite(sprite);
            }
            it.addFace(f);
        }
        return it;
    }
    
    public RawLump() {
        this.faces = new ArrayList<RawLumpFace>();
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JL\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012JK\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014*&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00060\u00062\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010\u0019JK\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014*&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00060\u00062\u0006\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010\u0019JK\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00070\u0014*&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00060\u00062\u0006\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\u0017H\u0002¢\u0006\u0002\u0010\u0019J\u001c\u0010 \u001a\u00020\u0015*\u00020\u00152\u0006\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020\u0017H\u0002J\u0018\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0006*\u00020\u0015H\u0002¨\u0006$" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;", "", "()V", "chamfer", "Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;", "coords", "Lkotlin/Pair;", "Lnet/minecraft/util/math/Vec3d;", "axis", "Lnet/minecraft/util/EnumFacing$Axis;", "dir1", "Lnet/minecraft/util/EnumFacing$AxisDirection;", "dir2", "size", "", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "renderEnds", "", "getXFace", "", "Ljavax/vecmath/Vector2d;", "x1", "", "x2", "(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;", "getYFace", "y1", "y2", "getZFace", "z1", "z2", "offset", "x", "y", "pair", "tesla-core-lib" })
    public static final class Companion
    {
        private final Pair<Vector2d, Vector2d> pair(@NotNull final Vector2d $receiver) {
            return (Pair<Vector2d, Vector2d>)TuplesKt.to((Object)$receiver, (Object)$receiver);
        }
        
        private final Vector2d offset(@NotNull final Vector2d $receiver, final double x, final double y) {
            return new Vector2d($receiver.x + x, $receiver.y + y);
        }
        
        private final Vec3d[] getXFace(@NotNull final Pair<? extends Pair<? extends Vector2d, ? extends Vector2d>, ? extends Pair<? extends Vector2d, ? extends Vector2d>> $receiver, final double x1, final double x2) {
            return new Vec3d[] { new Vec3d(x1, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).y, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).x), new Vec3d(x1, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).y, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).x), new Vec3d(x2, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).y, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).x), new Vec3d(x2, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).y, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).x) };
        }
        
        private final Vec3d[] getYFace(@NotNull final Pair<? extends Pair<? extends Vector2d, ? extends Vector2d>, ? extends Pair<? extends Vector2d, ? extends Vector2d>> $receiver, final double y1, final double y2) {
            return new Vec3d[] { new Vec3d(((Vector2d)((Pair)$receiver.getFirst()).getSecond()).x, y1, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).y), new Vec3d(((Vector2d)((Pair)$receiver.getSecond()).getFirst()).x, y1, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).y), new Vec3d(((Vector2d)((Pair)$receiver.getSecond()).getFirst()).x, y2, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).y), new Vec3d(((Vector2d)((Pair)$receiver.getFirst()).getSecond()).x, y2, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).y) };
        }
        
        private final Vec3d[] getZFace(@NotNull final Pair<? extends Pair<? extends Vector2d, ? extends Vector2d>, ? extends Pair<? extends Vector2d, ? extends Vector2d>> $receiver, final double z1, final double z2) {
            return new Vec3d[] { new Vec3d(((Vector2d)((Pair)$receiver.getFirst()).getSecond()).x, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).y, z1), new Vec3d(((Vector2d)((Pair)$receiver.getSecond()).getFirst()).x, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).y, z1), new Vec3d(((Vector2d)((Pair)$receiver.getSecond()).getFirst()).x, ((Vector2d)((Pair)$receiver.getSecond()).getFirst()).y, z2), new Vec3d(((Vector2d)((Pair)$receiver.getFirst()).getSecond()).x, ((Vector2d)((Pair)$receiver.getFirst()).getSecond()).y, z2) };
        }
        
        @NotNull
        public final RawLump chamfer(@NotNull final Pair<? extends Vec3d, ? extends Vec3d> coords, @NotNull final EnumFacing$Axis axis, @NotNull final EnumFacing$AxisDirection dir1, @NotNull final EnumFacing$AxisDirection dir2, final float size, @NotNull final TextureAtlasSprite sprite, final boolean renderEnds) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "coords"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_2         /* axis */
            //     7: ldc             "axis"
            //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    12: aload_3         /* dir1 */
            //    13: ldc             "dir1"
            //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    18: aload           dir2
            //    20: ldc             "dir2"
            //    22: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    25: aload           sprite
            //    27: ldc             "sprite"
            //    29: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //    32: new             Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //    35: dup            
            //    36: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump.<init>:()V
            //    39: astore          lump
            //    41: aload_1         /* coords */
            //    42: invokestatic    net/ndrei/teslacorelib/render/selfrendering/Bake_magicKt.sortCoords:(Lkotlin/Pair;)Lkotlin/Pair;
            //    45: astore          11
            //    47: aload           11
            //    49: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
            //    52: checkcast       Lnet/minecraft/util/math/Vec3d;
            //    55: astore          9
            //    57: aload           11
            //    59: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
            //    62: checkcast       Lnet/minecraft/util/math/Vec3d;
            //    65: astore          to
            //    67: aload           to
            //    69: aload           from
            //    71: invokevirtual   net/minecraft/util/math/Vec3d.func_178788_d:(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;
            //    74: astore          diff
            //    76: aload_0         /* this */
            //    77: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //    80: new             Ljavax/vecmath/Vector2d;
            //    83: dup            
            //    84: dconst_0       
            //    85: dconst_0       
            //    86: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //    89: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //    92: astore          c1
            //    94: aload_0         /* this */
            //    95: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //    98: new             Ljavax/vecmath/Vector2d;
            //   101: dup            
            //   102: dconst_0       
            //   103: dconst_0       
            //   104: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   107: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   110: astore          c2
            //   112: aload_0         /* this */
            //   113: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   116: new             Ljavax/vecmath/Vector2d;
            //   119: dup            
            //   120: dconst_0       
            //   121: dconst_0       
            //   122: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   125: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   128: astore          c3
            //   130: aload_0         /* this */
            //   131: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   134: new             Ljavax/vecmath/Vector2d;
            //   137: dup            
            //   138: dconst_0       
            //   139: dconst_0       
            //   140: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   143: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   146: astore          c4
            //   148: dconst_0       
            //   149: dstore          sizeX
            //   151: dconst_0       
            //   152: dstore          sizeY
            //   154: aload_2         /* axis */
            //   155: getstatic       net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion$WhenMappings.$EnumSwitchMapping$0:[I
            //   158: swap           
            //   159: invokevirtual   net/minecraft/util/EnumFacing$Axis.ordinal:()I
            //   162: iaload         
            //   163: tableswitch {
            //                2: 188
            //                3: 317
            //                4: 446
            //          default: 572
            //        }
            //   188: aload_0         /* this */
            //   189: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   192: new             Ljavax/vecmath/Vector2d;
            //   195: dup            
            //   196: aload           from
            //   198: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   201: aload           from
            //   203: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   206: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   209: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   212: astore          c1
            //   214: aload_0         /* this */
            //   215: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   218: new             Ljavax/vecmath/Vector2d;
            //   221: dup            
            //   222: aload           from
            //   224: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   227: aload           to
            //   229: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   232: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   235: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   238: astore          c2
            //   240: aload_0         /* this */
            //   241: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   244: new             Ljavax/vecmath/Vector2d;
            //   247: dup            
            //   248: aload           to
            //   250: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   253: aload           to
            //   255: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   258: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   261: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   264: astore          c3
            //   266: aload_0         /* this */
            //   267: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   270: new             Ljavax/vecmath/Vector2d;
            //   273: dup            
            //   274: aload           to
            //   276: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   279: aload           from
            //   281: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   284: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   287: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   290: astore          c4
            //   292: fload           size
            //   294: f2d            
            //   295: aload           diff
            //   297: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   300: dmul           
            //   301: dstore          sizeX
            //   303: fload           size
            //   305: f2d            
            //   306: aload           diff
            //   308: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   311: dmul           
            //   312: dstore          sizeY
            //   314: goto            572
            //   317: aload_0         /* this */
            //   318: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   321: new             Ljavax/vecmath/Vector2d;
            //   324: dup            
            //   325: aload           from
            //   327: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   330: aload           from
            //   332: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   335: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   338: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   341: astore          c1
            //   343: aload_0         /* this */
            //   344: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   347: new             Ljavax/vecmath/Vector2d;
            //   350: dup            
            //   351: aload           from
            //   353: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   356: aload           to
            //   358: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   361: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   364: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   367: astore          c2
            //   369: aload_0         /* this */
            //   370: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   373: new             Ljavax/vecmath/Vector2d;
            //   376: dup            
            //   377: aload           to
            //   379: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   382: aload           to
            //   384: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   387: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   390: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   393: astore          c3
            //   395: aload_0         /* this */
            //   396: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   399: new             Ljavax/vecmath/Vector2d;
            //   402: dup            
            //   403: aload           to
            //   405: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   408: aload           from
            //   410: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   413: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   416: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   419: astore          c4
            //   421: fload           size
            //   423: f2d            
            //   424: aload           diff
            //   426: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   429: dmul           
            //   430: dstore          sizeX
            //   432: fload           size
            //   434: f2d            
            //   435: aload           diff
            //   437: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //   440: dmul           
            //   441: dstore          sizeY
            //   443: goto            572
            //   446: aload_0         /* this */
            //   447: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   450: new             Ljavax/vecmath/Vector2d;
            //   453: dup            
            //   454: aload           from
            //   456: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   459: aload           from
            //   461: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   464: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   467: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   470: astore          c1
            //   472: aload_0         /* this */
            //   473: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   476: new             Ljavax/vecmath/Vector2d;
            //   479: dup            
            //   480: aload           from
            //   482: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   485: aload           to
            //   487: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   490: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   493: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   496: astore          c2
            //   498: aload_0         /* this */
            //   499: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   502: new             Ljavax/vecmath/Vector2d;
            //   505: dup            
            //   506: aload           to
            //   508: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   511: aload           to
            //   513: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   516: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   519: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   522: astore          c3
            //   524: aload_0         /* this */
            //   525: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   528: new             Ljavax/vecmath/Vector2d;
            //   531: dup            
            //   532: aload           to
            //   534: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   537: aload           from
            //   539: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   542: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   545: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   548: astore          c4
            //   550: fload           size
            //   552: f2d            
            //   553: aload           diff
            //   555: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   558: dmul           
            //   559: dstore          sizeX
            //   561: fload           size
            //   563: f2d            
            //   564: aload           diff
            //   566: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //   569: dmul           
            //   570: dstore          sizeY
            //   572: aload_0         /* this */
            //   573: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   576: new             Ljavax/vecmath/Vector2d;
            //   579: dup            
            //   580: dconst_0       
            //   581: dconst_0       
            //   582: invokespecial   javax/vecmath/Vector2d.<init>:(DD)V
            //   585: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.pair:(Ljavax/vecmath/Vector2d;)Lkotlin/Pair;
            //   588: astore          chamfer
            //   590: aload_3         /* dir1 */
            //   591: aload           dir2
            //   593: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   596: astore          21
            //   598: aload           21
            //   600: getstatic       net/minecraft/util/EnumFacing$AxisDirection.NEGATIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   603: getstatic       net/minecraft/util/EnumFacing$AxisDirection.NEGATIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   606: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   609: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   612: ifeq            663
            //   615: aload_0         /* this */
            //   616: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   619: aload           c1
            //   621: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //   624: checkcast       Ljavax/vecmath/Vector2d;
            //   627: dload           sizeX
            //   629: dconst_0       
            //   630: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   633: aload_0         /* this */
            //   634: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   637: aload           c1
            //   639: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //   642: checkcast       Ljavax/vecmath/Vector2d;
            //   645: dconst_0       
            //   646: dload           sizeY
            //   648: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   651: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   654: astore          c1
            //   656: aload           c1
            //   658: astore          chamfer
            //   660: goto            859
            //   663: aload           21
            //   665: getstatic       net/minecraft/util/EnumFacing$AxisDirection.NEGATIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   668: getstatic       net/minecraft/util/EnumFacing$AxisDirection.POSITIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   671: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   674: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   677: ifeq            729
            //   680: aload_0         /* this */
            //   681: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   684: aload           c2
            //   686: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //   689: checkcast       Ljavax/vecmath/Vector2d;
            //   692: dconst_0       
            //   693: dload           sizeY
            //   695: dneg           
            //   696: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   699: aload_0         /* this */
            //   700: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   703: aload           c2
            //   705: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //   708: checkcast       Ljavax/vecmath/Vector2d;
            //   711: dload           sizeX
            //   713: dconst_0       
            //   714: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   717: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   720: astore          c2
            //   722: aload           c2
            //   724: astore          chamfer
            //   726: goto            859
            //   729: aload           21
            //   731: getstatic       net/minecraft/util/EnumFacing$AxisDirection.POSITIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   734: getstatic       net/minecraft/util/EnumFacing$AxisDirection.POSITIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   737: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   740: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   743: ifeq            796
            //   746: aload_0         /* this */
            //   747: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   750: aload           c3
            //   752: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //   755: checkcast       Ljavax/vecmath/Vector2d;
            //   758: dload           sizeX
            //   760: dneg           
            //   761: dconst_0       
            //   762: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   765: aload_0         /* this */
            //   766: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   769: aload           c3
            //   771: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //   774: checkcast       Ljavax/vecmath/Vector2d;
            //   777: dconst_0       
            //   778: dload           sizeY
            //   780: dneg           
            //   781: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   784: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   787: astore          c3
            //   789: aload           c3
            //   791: astore          chamfer
            //   793: goto            859
            //   796: aload           21
            //   798: getstatic       net/minecraft/util/EnumFacing$AxisDirection.POSITIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   801: getstatic       net/minecraft/util/EnumFacing$AxisDirection.NEGATIVE:Lnet/minecraft/util/EnumFacing$AxisDirection;
            //   804: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   807: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
            //   810: ifeq            859
            //   813: aload_0         /* this */
            //   814: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   817: aload           c4
            //   819: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //   822: checkcast       Ljavax/vecmath/Vector2d;
            //   825: dconst_0       
            //   826: dload           sizeY
            //   828: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   831: aload_0         /* this */
            //   832: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   835: aload           c4
            //   837: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //   840: checkcast       Ljavax/vecmath/Vector2d;
            //   843: dload           sizeX
            //   845: dneg           
            //   846: dconst_0       
            //   847: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.offset:(Ljavax/vecmath/Vector2d;DD)Ljavax/vecmath/Vector2d;
            //   850: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   853: astore          c4
            //   855: aload           c4
            //   857: astore          chamfer
            //   859: iconst_4       
            //   860: anewarray       Lnet/minecraft/util/math/Vec2f;
            //   863: dup            
            //   864: iconst_0       
            //   865: new             Lnet/minecraft/util/math/Vec2f;
            //   868: dup            
            //   869: fconst_0       
            //   870: fconst_0       
            //   871: invokespecial   net/minecraft/util/math/Vec2f.<init>:(FF)V
            //   874: aastore        
            //   875: dup            
            //   876: iconst_1       
            //   877: new             Lnet/minecraft/util/math/Vec2f;
            //   880: dup            
            //   881: fconst_0       
            //   882: fconst_1       
            //   883: invokespecial   net/minecraft/util/math/Vec2f.<init>:(FF)V
            //   886: aastore        
            //   887: dup            
            //   888: iconst_2       
            //   889: new             Lnet/minecraft/util/math/Vec2f;
            //   892: dup            
            //   893: fconst_1       
            //   894: fconst_1       
            //   895: invokespecial   net/minecraft/util/math/Vec2f.<init>:(FF)V
            //   898: aastore        
            //   899: dup            
            //   900: iconst_3       
            //   901: new             Lnet/minecraft/util/math/Vec2f;
            //   904: dup            
            //   905: fconst_1       
            //   906: fconst_0       
            //   907: invokespecial   net/minecraft/util/math/Vec2f.<init>:(FF)V
            //   910: aastore        
            //   911: astore          uvs
            //   913: aload_2         /* axis */
            //   914: getstatic       net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion$WhenMappings.$EnumSwitchMapping$1:[I
            //   917: swap           
            //   918: invokevirtual   net/minecraft/util/EnumFacing$Axis.ordinal:()I
            //   921: iaload         
            //   922: tableswitch {
            //                2: 948
            //                3: 1255
            //                4: 1562
            //          default: 1884
            //        }
            //   948: aload           c1
            //   950: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //   953: checkcast       Ljavax/vecmath/Vector2d;
            //   956: aload           c2
            //   958: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //   961: checkcast       Ljavax/vecmath/Tuple2d;
            //   964: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //   967: ifne            1012
            //   970: aload           lump
            //   972: aload_0         /* this */
            //   973: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //   976: aload           c1
            //   978: aload           c2
            //   980: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //   983: aload           from
            //   985: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   988: aload           to
            //   990: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //   993: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getXFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //   996: aload           uvs
            //   998: aload           sprite
            //  1000: getstatic       net/minecraft/util/EnumFacing.NORTH:Lnet/minecraft/util/EnumFacing;
            //  1003: aconst_null    
            //  1004: iconst_0       
            //  1005: bipush          48
            //  1007: aconst_null    
            //  1008: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1011: pop            
            //  1012: aload           c2
            //  1014: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1017: checkcast       Ljavax/vecmath/Vector2d;
            //  1020: aload           c3
            //  1022: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1025: checkcast       Ljavax/vecmath/Tuple2d;
            //  1028: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1031: ifne            1076
            //  1034: aload           lump
            //  1036: aload_0         /* this */
            //  1037: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1040: aload           c2
            //  1042: aload           c3
            //  1044: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1047: aload           from
            //  1049: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1052: aload           to
            //  1054: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1057: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getXFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1060: aload           uvs
            //  1062: aload           sprite
            //  1064: getstatic       net/minecraft/util/EnumFacing.UP:Lnet/minecraft/util/EnumFacing;
            //  1067: aconst_null    
            //  1068: iconst_0       
            //  1069: bipush          48
            //  1071: aconst_null    
            //  1072: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1075: pop            
            //  1076: aload           c3
            //  1078: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1081: checkcast       Ljavax/vecmath/Vector2d;
            //  1084: aload           c4
            //  1086: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1089: checkcast       Ljavax/vecmath/Tuple2d;
            //  1092: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1095: ifne            1140
            //  1098: aload           lump
            //  1100: aload_0         /* this */
            //  1101: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1104: aload           c3
            //  1106: aload           c4
            //  1108: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1111: aload           from
            //  1113: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1116: aload           to
            //  1118: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1121: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getXFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1124: aload           uvs
            //  1126: aload           sprite
            //  1128: getstatic       net/minecraft/util/EnumFacing.SOUTH:Lnet/minecraft/util/EnumFacing;
            //  1131: aconst_null    
            //  1132: iconst_0       
            //  1133: bipush          48
            //  1135: aconst_null    
            //  1136: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1139: pop            
            //  1140: aload           c4
            //  1142: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1145: checkcast       Ljavax/vecmath/Vector2d;
            //  1148: aload           c1
            //  1150: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1153: checkcast       Ljavax/vecmath/Tuple2d;
            //  1156: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1159: ifne            1204
            //  1162: aload           lump
            //  1164: aload_0         /* this */
            //  1165: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1168: aload           c4
            //  1170: aload           c1
            //  1172: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1175: aload           from
            //  1177: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1180: aload           to
            //  1182: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1185: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getXFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1188: aload           uvs
            //  1190: aload           sprite
            //  1192: getstatic       net/minecraft/util/EnumFacing.DOWN:Lnet/minecraft/util/EnumFacing;
            //  1195: aconst_null    
            //  1196: iconst_0       
            //  1197: bipush          48
            //  1199: aconst_null    
            //  1200: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1203: pop            
            //  1204: aload           lump
            //  1206: aload_0         /* this */
            //  1207: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1210: aload           chamfer
            //  1212: aload           chamfer
            //  1214: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1217: aload           from
            //  1219: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1222: aload           to
            //  1224: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
            //  1227: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getXFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1230: invokestatic    kotlin/collections/ArraysKt.reversedArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //  1233: checkcast       [Lnet/minecraft/util/math/Vec3d;
            //  1236: aload           uvs
            //  1238: aload           sprite
            //  1240: getstatic       net/minecraft/util/EnumFacing.UP:Lnet/minecraft/util/EnumFacing;
            //  1243: aconst_null    
            //  1244: iconst_0       
            //  1245: bipush          48
            //  1247: aconst_null    
            //  1248: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1251: pop            
            //  1252: goto            1884
            //  1255: aload           c1
            //  1257: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1260: checkcast       Ljavax/vecmath/Vector2d;
            //  1263: aload           c2
            //  1265: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1268: checkcast       Ljavax/vecmath/Tuple2d;
            //  1271: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1274: ifne            1319
            //  1277: aload           lump
            //  1279: aload_0         /* this */
            //  1280: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1283: aload           c1
            //  1285: aload           c2
            //  1287: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1290: aload           from
            //  1292: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1295: aload           to
            //  1297: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1300: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getYFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1303: aload           uvs
            //  1305: aload           sprite
            //  1307: getstatic       net/minecraft/util/EnumFacing.WEST:Lnet/minecraft/util/EnumFacing;
            //  1310: aconst_null    
            //  1311: iconst_0       
            //  1312: bipush          48
            //  1314: aconst_null    
            //  1315: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1318: pop            
            //  1319: aload           c2
            //  1321: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1324: checkcast       Ljavax/vecmath/Vector2d;
            //  1327: aload           c3
            //  1329: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1332: checkcast       Ljavax/vecmath/Tuple2d;
            //  1335: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1338: ifne            1383
            //  1341: aload           lump
            //  1343: aload_0         /* this */
            //  1344: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1347: aload           c2
            //  1349: aload           c3
            //  1351: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1354: aload           from
            //  1356: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1359: aload           to
            //  1361: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1364: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getYFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1367: aload           uvs
            //  1369: aload           sprite
            //  1371: getstatic       net/minecraft/util/EnumFacing.SOUTH:Lnet/minecraft/util/EnumFacing;
            //  1374: aconst_null    
            //  1375: iconst_0       
            //  1376: bipush          48
            //  1378: aconst_null    
            //  1379: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1382: pop            
            //  1383: aload           c3
            //  1385: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1388: checkcast       Ljavax/vecmath/Vector2d;
            //  1391: aload           c4
            //  1393: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1396: checkcast       Ljavax/vecmath/Tuple2d;
            //  1399: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1402: ifne            1447
            //  1405: aload           lump
            //  1407: aload_0         /* this */
            //  1408: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1411: aload           c3
            //  1413: aload           c4
            //  1415: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1418: aload           from
            //  1420: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1423: aload           to
            //  1425: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1428: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getYFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1431: aload           uvs
            //  1433: aload           sprite
            //  1435: getstatic       net/minecraft/util/EnumFacing.EAST:Lnet/minecraft/util/EnumFacing;
            //  1438: aconst_null    
            //  1439: iconst_0       
            //  1440: bipush          48
            //  1442: aconst_null    
            //  1443: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1446: pop            
            //  1447: aload           c4
            //  1449: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1452: checkcast       Ljavax/vecmath/Vector2d;
            //  1455: aload           c1
            //  1457: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1460: checkcast       Ljavax/vecmath/Tuple2d;
            //  1463: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1466: ifne            1511
            //  1469: aload           lump
            //  1471: aload_0         /* this */
            //  1472: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1475: aload           c4
            //  1477: aload           c1
            //  1479: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1482: aload           from
            //  1484: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1487: aload           to
            //  1489: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1492: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getYFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1495: aload           uvs
            //  1497: aload           sprite
            //  1499: getstatic       net/minecraft/util/EnumFacing.NORTH:Lnet/minecraft/util/EnumFacing;
            //  1502: aconst_null    
            //  1503: iconst_0       
            //  1504: bipush          48
            //  1506: aconst_null    
            //  1507: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1510: pop            
            //  1511: aload           lump
            //  1513: aload_0         /* this */
            //  1514: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1517: aload           chamfer
            //  1519: aload           chamfer
            //  1521: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1524: aload           from
            //  1526: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1529: aload           to
            //  1531: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
            //  1534: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getYFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1537: invokestatic    kotlin/collections/ArraysKt.reversedArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //  1540: checkcast       [Lnet/minecraft/util/math/Vec3d;
            //  1543: aload           uvs
            //  1545: aload           sprite
            //  1547: getstatic       net/minecraft/util/EnumFacing.UP:Lnet/minecraft/util/EnumFacing;
            //  1550: aconst_null    
            //  1551: iconst_0       
            //  1552: bipush          48
            //  1554: aconst_null    
            //  1555: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1558: pop            
            //  1559: goto            1884
            //  1562: aload           c1
            //  1564: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1567: checkcast       Ljavax/vecmath/Vector2d;
            //  1570: aload           c2
            //  1572: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1575: checkcast       Ljavax/vecmath/Tuple2d;
            //  1578: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1581: ifne            1632
            //  1584: aload           lump
            //  1586: aload_0         /* this */
            //  1587: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1590: aload           c1
            //  1592: aload           c2
            //  1594: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1597: aload           from
            //  1599: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1602: aload           to
            //  1604: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1607: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getZFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1610: invokestatic    kotlin/collections/ArraysKt.reversedArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //  1613: checkcast       [Lnet/minecraft/util/math/Vec3d;
            //  1616: aload           uvs
            //  1618: aload           sprite
            //  1620: getstatic       net/minecraft/util/EnumFacing.WEST:Lnet/minecraft/util/EnumFacing;
            //  1623: aconst_null    
            //  1624: iconst_0       
            //  1625: bipush          48
            //  1627: aconst_null    
            //  1628: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1631: pop            
            //  1632: aload           c2
            //  1634: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1637: checkcast       Ljavax/vecmath/Vector2d;
            //  1640: aload           c3
            //  1642: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1645: checkcast       Ljavax/vecmath/Tuple2d;
            //  1648: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1651: ifne            1702
            //  1654: aload           lump
            //  1656: aload_0         /* this */
            //  1657: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1660: aload           c2
            //  1662: aload           c3
            //  1664: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1667: aload           from
            //  1669: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1672: aload           to
            //  1674: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1677: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getZFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1680: invokestatic    kotlin/collections/ArraysKt.reversedArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //  1683: checkcast       [Lnet/minecraft/util/math/Vec3d;
            //  1686: aload           uvs
            //  1688: aload           sprite
            //  1690: getstatic       net/minecraft/util/EnumFacing.UP:Lnet/minecraft/util/EnumFacing;
            //  1693: aconst_null    
            //  1694: iconst_0       
            //  1695: bipush          48
            //  1697: aconst_null    
            //  1698: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1701: pop            
            //  1702: aload           c3
            //  1704: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1707: checkcast       Ljavax/vecmath/Vector2d;
            //  1710: aload           c4
            //  1712: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1715: checkcast       Ljavax/vecmath/Tuple2d;
            //  1718: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1721: ifne            1772
            //  1724: aload           lump
            //  1726: aload_0         /* this */
            //  1727: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1730: aload           c3
            //  1732: aload           c4
            //  1734: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1737: aload           from
            //  1739: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1742: aload           to
            //  1744: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1747: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getZFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1750: invokestatic    kotlin/collections/ArraysKt.reversedArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //  1753: checkcast       [Lnet/minecraft/util/math/Vec3d;
            //  1756: aload           uvs
            //  1758: aload           sprite
            //  1760: getstatic       net/minecraft/util/EnumFacing.EAST:Lnet/minecraft/util/EnumFacing;
            //  1763: aconst_null    
            //  1764: iconst_0       
            //  1765: bipush          48
            //  1767: aconst_null    
            //  1768: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1771: pop            
            //  1772: aload           c4
            //  1774: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
            //  1777: checkcast       Ljavax/vecmath/Vector2d;
            //  1780: aload           c1
            //  1782: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
            //  1785: checkcast       Ljavax/vecmath/Tuple2d;
            //  1788: invokevirtual   javax/vecmath/Vector2d.equals:(Ljavax/vecmath/Tuple2d;)Z
            //  1791: ifne            1842
            //  1794: aload           lump
            //  1796: aload_0         /* this */
            //  1797: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1800: aload           c4
            //  1802: aload           c1
            //  1804: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1807: aload           from
            //  1809: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1812: aload           to
            //  1814: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1817: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getZFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1820: invokestatic    kotlin/collections/ArraysKt.reversedArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //  1823: checkcast       [Lnet/minecraft/util/math/Vec3d;
            //  1826: aload           uvs
            //  1828: aload           sprite
            //  1830: getstatic       net/minecraft/util/EnumFacing.DOWN:Lnet/minecraft/util/EnumFacing;
            //  1833: aconst_null    
            //  1834: iconst_0       
            //  1835: bipush          48
            //  1837: aconst_null    
            //  1838: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1841: pop            
            //  1842: aload           lump
            //  1844: aload_0         /* this */
            //  1845: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/RawLump$Companion;
            //  1848: aload           chamfer
            //  1850: aload           chamfer
            //  1852: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
            //  1855: aload           from
            //  1857: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1860: aload           to
            //  1862: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
            //  1865: invokespecial   net/ndrei/teslacorelib/render/selfrendering/RawLump$Companion.getZFace:(Lkotlin/Pair;DD)[Lnet/minecraft/util/math/Vec3d;
            //  1868: aload           uvs
            //  1870: aload           sprite
            //  1872: getstatic       net/minecraft/util/EnumFacing.UP:Lnet/minecraft/util/EnumFacing;
            //  1875: aconst_null    
            //  1876: iconst_0       
            //  1877: bipush          48
            //  1879: aconst_null    
            //  1880: invokestatic    net/ndrei/teslacorelib/render/selfrendering/RawLump.addFace$default:(Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;[Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;ZILjava/lang/Object;)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //  1883: pop            
            //  1884: aload           lump
            //  1886: areturn        
            //    Signature:
            //  (Lkotlin/Pair<+Lnet/minecraft/util/math/Vec3d;+Lnet/minecraft/util/math/Vec3d;>;Lnet/minecraft/util/EnumFacing$Axis;Lnet/minecraft/util/EnumFacing$AxisDirection;Lnet/minecraft/util/EnumFacing$AxisDirection;FLnet/minecraft/client/renderer/texture/TextureAtlasSprite;Z)Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;
            //    StackMapTable: 00 18 FF 00 BC 00 12 07 00 02 07 00 4E 07 00 80 07 00 86 07 00 86 02 07 00 88 01 07 00 33 07 00 4C 07 00 4C 07 00 4C 07 00 4E 07 00 4E 07 00 4E 07 00 4E 03 03 00 00 FB 00 80 FB 00 80 FB 00 7D FD 00 5A 07 00 4E 07 00 4E FB 00 41 FB 00 42 3E FF 00 58 00 14 07 00 02 07 00 4E 07 00 80 07 00 86 07 00 86 02 07 00 88 01 07 00 33 07 00 4C 07 00 4C 07 00 4C 07 00 4E 07 00 4E 07 00 4E 07 00 4E 03 03 07 00 4E 07 00 A7 00 00 3F 3F 3F 3F 32 3F 3F 3F 3F 32 FB 00 45 FB 00 45 FB 00 45 FB 00 45 29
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        
        private Companion() {
        }
    }
}
