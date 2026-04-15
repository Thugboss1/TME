// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.common.model.TRSRTransformation;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.EnumFacing;
import org.jetbrains.annotations.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001BO\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u001c\u0010\u001e\u001a\u00020\u001f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010#\u001a\u00020$J\b\u0010%\u001a\u00020\u0000H\u0016R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001d¨\u0006&" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/RawLumpFace;", "Lnet/ndrei/teslacorelib/render/selfrendering/IRawFace;", "points", "", "Lnet/minecraft/util/math/Vec3d;", "uvs", "Lnet/minecraft/util/math/Vec2f;", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "face", "Lnet/minecraft/util/EnumFacing;", "colors", "", "bothSides", "", "([Lnet/minecraft/util/math/Vec3d;[Lnet/minecraft/util/math/Vec2f;Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;Lnet/minecraft/util/EnumFacing;[Ljava/lang/Integer;Z)V", "[Ljava/lang/Integer;", "getFace", "()Lnet/minecraft/util/EnumFacing;", "[Lnet/minecraft/util/math/Vec3d;", "getSprite", "()Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "setSprite", "(Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;)V", "tintIndex", "getTintIndex", "()I", "setTintIndex", "(I)V", "[Lnet/minecraft/util/math/Vec2f;", "bake", "", "rawrs", "", "Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "clone", "tesla-core-lib" })
public final class RawLumpFace implements IRawFace
{
    private final Vec3d[] points;
    private final Vec2f[] uvs;
    private final Integer[] colors;
    private int tintIndex;
    @Nullable
    private TextureAtlasSprite sprite;
    @NotNull
    private final EnumFacing face;
    private final boolean bothSides;
    
    @Override
    public int getTintIndex() {
        return this.tintIndex;
    }
    
    @Override
    public void setTintIndex(final int <set-?>) {
        this.tintIndex = <set-?>;
    }
    
    public final void bake(@NotNull final List<RawQuad> rawrs, @NotNull final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)rawrs, "rawrs");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        final Vec3d p1 = this.points[0];
        final float field_189982_i = this.uvs[0].field_189982_i;
        final float field_189983_j = this.uvs[0].field_189983_j;
        final Vec3d p2 = this.points[1];
        final float field_189982_i2 = this.uvs[1].field_189982_i;
        final float field_189983_j2 = this.uvs[1].field_189983_j;
        final Vec3d p3 = this.points[2];
        final float field_189982_i3 = this.uvs[2].field_189982_i;
        final float field_189983_j3 = this.uvs[2].field_189983_j;
        final Vec3d p4 = this.points[3];
        final float field_189982_i4 = this.uvs[3].field_189982_i;
        final float field_189983_j4 = this.uvs[3].field_189983_j;
        final EnumFacing face = this.getFace();
        TextureAtlasSprite sprite;
        if ((sprite = this.getSprite()) == null) {
            final Minecraft func_71410_x = Minecraft.func_71410_x();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x, "Minecraft.getMinecraft()");
            final TextureMap func_147117_R = func_71410_x.func_147117_R();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_147117_R, "Minecraft.getMinecraft().textureMapBlocks");
            Intrinsics.checkExpressionValueIsNotNull((Object)(sprite = func_147117_R.func_174944_f()), "Minecraft.getMinecraft()\u2026reMapBlocks.missingSprite");
        }
        rawrs.add(new RawQuad(p1, field_189982_i, field_189983_j, p2, field_189982_i2, field_189983_j2, p3, field_189982_i3, field_189983_j3, p4, field_189982_i4, field_189983_j4, face, sprite, this.colors[0], transform, this.getTintIndex()));
        if (this.bothSides) {
            final Vec3d p5 = this.points[0];
            final float field_189982_i5 = this.uvs[0].field_189982_i;
            final float field_189983_j5 = this.uvs[0].field_189983_j;
            final Vec3d p6 = this.points[3];
            final float field_189982_i6 = this.uvs[3].field_189982_i;
            final float field_189983_j6 = this.uvs[3].field_189983_j;
            final Vec3d p7 = this.points[2];
            final float field_189982_i7 = this.uvs[2].field_189982_i;
            final float field_189983_j7 = this.uvs[2].field_189983_j;
            final Vec3d p8 = this.points[1];
            final float field_189982_i8 = this.uvs[1].field_189982_i;
            final float field_189983_j8 = this.uvs[1].field_189983_j;
            final EnumFacing func_176734_d = this.getFace().func_176734_d();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_176734_d, "this.face.opposite");
            TextureAtlasSprite sprite2;
            if ((sprite2 = this.getSprite()) == null) {
                final Minecraft func_71410_x2 = Minecraft.func_71410_x();
                Intrinsics.checkExpressionValueIsNotNull((Object)func_71410_x2, "Minecraft.getMinecraft()");
                final TextureMap func_147117_R2 = func_71410_x2.func_147117_R();
                Intrinsics.checkExpressionValueIsNotNull((Object)func_147117_R2, "Minecraft.getMinecraft().textureMapBlocks");
                Intrinsics.checkExpressionValueIsNotNull((Object)(sprite2 = func_147117_R2.func_174944_f()), "Minecraft.getMinecraft()\u2026reMapBlocks.missingSprite");
            }
            rawrs.add(new RawQuad(p5, field_189982_i5, field_189983_j5, p6, field_189982_i6, field_189983_j6, p7, field_189982_i7, field_189983_j7, p8, field_189982_i8, field_189983_j8, func_176734_d, sprite2, this.colors[0], transform, this.getTintIndex()));
        }
    }
    
    @NotNull
    @Override
    public RawLumpFace clone() {
        final RawLumpFace it = new RawLumpFace(this.points, this.uvs, this.getSprite(), this.getFace(), this.colors, this.bothSides);
        it.setTintIndex(this.getTintIndex());
        return it;
    }
    
    @Nullable
    @Override
    public TextureAtlasSprite getSprite() {
        return this.sprite;
    }
    
    @Override
    public void setSprite(@Nullable final TextureAtlasSprite <set-?>) {
        this.sprite = <set-?>;
    }
    
    @NotNull
    @Override
    public EnumFacing getFace() {
        return this.face;
    }
    
    public RawLumpFace(@NotNull final Vec3d[] points, @NotNull final Vec2f[] uvs, @Nullable final TextureAtlasSprite sprite, @NotNull final EnumFacing face, @Nullable final Integer[] colors, final boolean bothSides) {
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
        //    20: invokespecial   java/lang/Object.<init>:()V
        //    23: aload_0         /* this */
        //    24: aload_3         /* sprite */
        //    25: putfield        net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.sprite:Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;
        //    28: aload_0         /* this */
        //    29: aload           face
        //    31: putfield        net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.face:Lnet/minecraft/util/EnumFacing;
        //    34: aload_0         /* this */
        //    35: iload           bothSides
        //    37: putfield        net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.bothSides:Z
        //    40: aload_0         /* this */
        //    41: iconst_m1      
        //    42: putfield        net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.tintIndex:I
        //    45: aload_1         /* points */
        //    46: arraylength    
        //    47: iconst_3       
        //    48: if_icmpeq       70
        //    51: aload_1         /* points */
        //    52: arraylength    
        //    53: iconst_4       
        //    54: if_icmpeq       70
        //    57: new             Ljava/lang/IllegalArgumentException;
        //    60: dup            
        //    61: ldc             "Only accepting faces with 3 or 4 points."
        //    63: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    66: checkcast       Ljava/lang/Throwable;
        //    69: athrow         
        //    70: aload_2         /* uvs */
        //    71: arraylength    
        //    72: iconst_3       
        //    73: if_icmpeq       95
        //    76: aload_2         /* uvs */
        //    77: arraylength    
        //    78: iconst_4       
        //    79: if_icmpeq       95
        //    82: new             Ljava/lang/IllegalArgumentException;
        //    85: dup            
        //    86: ldc             "Only accepting faces with 3 or 4 texture points."
        //    88: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //    91: checkcast       Ljava/lang/Throwable;
        //    94: athrow         
        //    95: aload_0         /* this */
        //    96: aload_1         /* points */
        //    97: arraylength    
        //    98: iconst_3       
        //    99: if_icmpne       133
        //   102: iconst_4       
        //   103: anewarray       Lnet/minecraft/util/math/Vec3d;
        //   106: dup            
        //   107: iconst_0       
        //   108: aload_1         /* points */
        //   109: iconst_0       
        //   110: aaload         
        //   111: aastore        
        //   112: dup            
        //   113: iconst_1       
        //   114: aload_1         /* points */
        //   115: iconst_1       
        //   116: aaload         
        //   117: aastore        
        //   118: dup            
        //   119: iconst_2       
        //   120: aload_1         /* points */
        //   121: iconst_2       
        //   122: aaload         
        //   123: aastore        
        //   124: dup            
        //   125: iconst_3       
        //   126: aload_1         /* points */
        //   127: iconst_0       
        //   128: aaload         
        //   129: aastore        
        //   130: goto            134
        //   133: aload_1         /* points */
        //   134: putfield        net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.points:[Lnet/minecraft/util/math/Vec3d;
        //   137: aload_0         /* this */
        //   138: aload_2         /* uvs */
        //   139: arraylength    
        //   140: iconst_3       
        //   141: if_icmpne       175
        //   144: iconst_4       
        //   145: anewarray       Lnet/minecraft/util/math/Vec2f;
        //   148: dup            
        //   149: iconst_0       
        //   150: aload_2         /* uvs */
        //   151: iconst_0       
        //   152: aaload         
        //   153: aastore        
        //   154: dup            
        //   155: iconst_1       
        //   156: aload_2         /* uvs */
        //   157: iconst_1       
        //   158: aaload         
        //   159: aastore        
        //   160: dup            
        //   161: iconst_2       
        //   162: aload_2         /* uvs */
        //   163: iconst_2       
        //   164: aaload         
        //   165: aastore        
        //   166: dup            
        //   167: iconst_3       
        //   168: aload_2         /* uvs */
        //   169: iconst_0       
        //   170: aaload         
        //   171: aastore        
        //   172: goto            176
        //   175: aload_2         /* uvs */
        //   176: putfield        net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.uvs:[Lnet/minecraft/util/math/Vec2f;
        //   179: aload           colors
        //   181: ifnull          205
        //   184: aload           colors
        //   186: arraylength    
        //   187: aload_1         /* points */
        //   188: arraylength    
        //   189: if_icmpeq       205
        //   192: new             Ljava/lang/IllegalArgumentException;
        //   195: dup            
        //   196: ldc             "Number of points must be the same as the number of colors."
        //   198: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
        //   201: checkcast       Ljava/lang/Throwable;
        //   204: athrow         
        //   205: aload           colors
        //   207: ifnull          215
        //   210: aload           colors
        //   212: goto            332
        //   215: aload_1         /* points */
        //   216: astore          $receiver$iv
        //   218: aload           $receiver$iv
        //   220: astore          9
        //   222: new             Ljava/util/ArrayList;
        //   225: dup            
        //   226: aload           $receiver$iv
        //   228: arraylength    
        //   229: invokespecial   java/util/ArrayList.<init>:(I)V
        //   232: checkcast       Ljava/util/Collection;
        //   235: astore          destination$iv$iv
        //   237: aload           $receiver$iv$iv
        //   239: arraylength    
        //   240: istore          11
        //   242: iconst_0       
        //   243: istore          12
        //   245: iload           12
        //   247: iload           11
        //   249: if_icmpge       289
        //   252: aload           $receiver$iv$iv
        //   254: iload           12
        //   256: aaload         
        //   257: astore          item$iv$iv
        //   259: aload           destination$iv$iv
        //   261: aload           item$iv$iv
        //   263: astore          14
        //   265: astore          18
        //   267: iconst_m1      
        //   268: invokestatic    java/lang/Integer.valueOf:(I)Ljava/lang/Integer;
        //   271: astore          19
        //   273: aload           18
        //   275: aload           19
        //   277: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   282: pop            
        //   283: iinc            12, 1
        //   286: goto            245
        //   289: aload           destination$iv$iv
        //   291: checkcast       Ljava/util/List;
        //   294: checkcast       Ljava/util/Collection;
        //   297: astore          8
        //   299: nop            
        //   300: aload           $receiver$iv
        //   302: astore          thisCollection$iv
        //   304: aload           thisCollection$iv
        //   306: iconst_0       
        //   307: anewarray       Ljava/lang/Integer;
        //   310: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   315: dup            
        //   316: ifnonnull       329
        //   319: new             Lkotlin/TypeCastException;
        //   322: dup            
        //   323: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   325: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   328: athrow         
        //   329: checkcast       [Ljava/lang/Integer;
        //   332: astore          rawColors
        //   334: aload_0         /* this */
        //   335: aload           rawColors
        //   337: arraylength    
        //   338: iconst_3       
        //   339: if_icmpne       377
        //   342: iconst_4       
        //   343: anewarray       Ljava/lang/Integer;
        //   346: dup            
        //   347: iconst_0       
        //   348: aload           rawColors
        //   350: iconst_0       
        //   351: aaload         
        //   352: aastore        
        //   353: dup            
        //   354: iconst_1       
        //   355: aload           rawColors
        //   357: iconst_1       
        //   358: aaload         
        //   359: aastore        
        //   360: dup            
        //   361: iconst_2       
        //   362: aload           rawColors
        //   364: iconst_2       
        //   365: aaload         
        //   366: aastore        
        //   367: dup            
        //   368: iconst_3       
        //   369: aload           rawColors
        //   371: iconst_0       
        //   372: aaload         
        //   373: aastore        
        //   374: goto            379
        //   377: aload           rawColors
        //   379: putfield        net/ndrei/teslacorelib/render/selfrendering/RawLumpFace.colors:[Ljava/lang/Integer;
        //   382: return         
        //    StackMapTable: 00 0E FF 00 46 00 07 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 00 00 18 65 07 00 02 FF 00 00 00 07 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 00 02 07 00 02 07 00 B2 68 07 00 02 FF 00 00 00 07 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 00 02 07 00 02 07 00 B3 1C 09 FF 00 1D 00 0D 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 00 07 00 B2 07 00 B2 07 00 BE 01 01 00 00 2B FF 00 27 00 0D 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 00 07 00 BE 07 00 BE 07 00 BE 01 01 00 01 07 00 CE FF 00 02 00 07 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 00 01 07 00 B4 FF 00 2C 00 08 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 07 00 B4 00 01 07 00 02 FF 00 01 00 08 07 00 02 07 00 B2 07 00 B3 07 00 63 07 00 61 07 00 B4 01 07 00 B4 00 02 07 00 02 07 00 B4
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
}
