// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.Unit;
import kotlin.jvm.functions.Function11;
import net.minecraft.util.EnumFacing;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec2f;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad$Builder;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000n\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aµ\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u00f4\u0001\u0010\u000e\u001a\u00ef\u0001\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0014\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0002\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0004\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00010\u000f\u001a\\\u0010\u0016\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u001a2\u0010\u0016\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u001a\u00dc\u0001\u0010\u001c\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020#2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u001a\u0092\u0001\u00104\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u001a\u0092\u0001\u00105\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u001a\u00dc\u0001\u00106\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u00101\u001a\u00020\u001f2\u0006\u00102\u001a\u00020#2\u0006\u00103\u001a\u00020#2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u001aZ\u00107\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u0007\u001a>\u00108\u001a\u000209*\u00020\u00052\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020#2\u0006\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020#2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a.\u00108\u001a\u000209*\u00020\u00052\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020\f2\b\b\u0002\u0010:\u001a\u00020;2\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001aT\u0010>\u001a\u00020\u0001*\u00020?2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010@\u001a\u00020\t2\u0006\u0010A\u001a\u00020\u001f2\u0006\u0010B\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020\u001f2\u0006\u0010D\u001a\u00020#2\u0006\u0010E\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a¨\u0006F" }, d2 = { "addFace", "", "facing", "Lnet/minecraft/util/EnumFacing;", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "color", "", "p1", "Lnet/minecraft/util/math/Vec3d;", "p2", "t1", "Lnet/minecraft/util/math/Vec2f;", "t2", "thingy", "Lkotlin/Function11;", "Lkotlin/ParameterName;", "name", "p3", "t3", "p4", "t4", "addDoubleFace", "", "Lnet/ndrei/teslacorelib/render/selfrendering/RawQuad;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "tintIndex", "addDoubleQuad", "side", "x1", "", "y1", "z1", "u1", "", "v1", "x2", "y2", "z2", "u2", "v2", "x3", "y3", "z3", "u3", "v3", "x4", "y4", "z4", "u4", "v4", "addFullDoubleQuad", "addFullQuad", "addQuad", "addSingleFace", "buildInfo", "Lnet/ndrei/teslacorelib/render/selfrendering/RawCubeSideInfo;", "bothSides", "", "from", "to", "putVertex", "Lnet/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder;", "normal", "x", "y", "z", "u", "v", "tesla-core-lib" })
public final class Baking_utilsKt
{
    public static final void putVertex(@NotNull final UnpackedBakedQuad$Builder $receiver, @NotNull final TextureAtlasSprite sprite, @NotNull final Vec3d normal, final double x, final double y, final double z, final float u, final float v, final int color, @Nullable final TRSRTransformation transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* sprite */
        //     7: ldc             "sprite"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: aload_2         /* normal */
        //    13: ldc             "normal"
        //    15: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    18: iconst_0       
        //    19: istore          13
        //    21: aload_0         /* $receiver */
        //    22: invokevirtual   net/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder.getVertexFormat:()Lnet/minecraft/client/renderer/vertex/VertexFormat;
        //    25: dup            
        //    26: ldc             "this.vertexFormat"
        //    28: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    31: invokevirtual   net/minecraft/client/renderer/vertex/VertexFormat.func_177345_h:()I
        //    34: istore          14
        //    36: iload           13
        //    38: iload           14
        //    40: if_icmpge       352
        //    43: aload_0         /* $receiver */
        //    44: invokevirtual   net/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder.getVertexFormat:()Lnet/minecraft/client/renderer/vertex/VertexFormat;
        //    47: iload           e
        //    49: invokevirtual   net/minecraft/client/renderer/vertex/VertexFormat.func_177348_c:(I)Lnet/minecraft/client/renderer/vertex/VertexFormatElement;
        //    52: dup            
        //    53: ldc             "this.vertexFormat.getElement(e)"
        //    55: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    58: invokevirtual   net/minecraft/client/renderer/vertex/VertexFormatElement.func_177375_c:()Lnet/minecraft/client/renderer/vertex/VertexFormatElement$EnumUsage;
        //    61: dup            
        //    62: ifnonnull       69
        //    65: pop            
        //    66: goto            337
        //    69: getstatic       net/ndrei/teslacorelib/render/selfrendering/Baking_utilsKt$WhenMappings.$EnumSwitchMapping$0:[I
        //    72: swap           
        //    73: invokevirtual   net/minecraft/client/renderer/vertex/VertexFormatElement$EnumUsage.ordinal:()I
        //    76: iaload         
        //    77: tableswitch {
        //                2: 108
        //                3: 194
        //                4: 267
        //                5: 297
        //          default: 337
        //        }
        //   108: new             Ljavax/vecmath/Vector3f;
        //   111: dup            
        //   112: dload_3         /* x */
        //   113: d2f            
        //   114: ldc             0.5
        //   116: fsub           
        //   117: dload           y
        //   119: d2f            
        //   120: ldc             0.5
        //   122: fsub           
        //   123: dload           z
        //   125: d2f            
        //   126: ldc             0.5
        //   128: fsub           
        //   129: invokespecial   javax/vecmath/Vector3f.<init>:(FFF)V
        //   132: astore          v
        //   134: aload           transform
        //   136: ifnull          149
        //   139: aload           transform
        //   141: invokevirtual   net/minecraftforge/common/model/TRSRTransformation.getMatrix:()Ljavax/vecmath/Matrix4f;
        //   144: aload           v
        //   146: invokevirtual   javax/vecmath/Matrix4f.transform:(Ljavax/vecmath/Vector3f;)V
        //   149: aload_0         /* $receiver */
        //   150: iload           e
        //   152: iconst_3       
        //   153: newarray        F
        //   155: dup            
        //   156: iconst_0       
        //   157: aload           v
        //   159: getfield        javax/vecmath/Vector3f.x:F
        //   162: ldc             0.5
        //   164: fadd           
        //   165: fastore        
        //   166: dup            
        //   167: iconst_1       
        //   168: aload           v
        //   170: getfield        javax/vecmath/Vector3f.y:F
        //   173: ldc             0.5
        //   175: fadd           
        //   176: fastore        
        //   177: dup            
        //   178: iconst_2       
        //   179: aload           v
        //   181: getfield        javax/vecmath/Vector3f.z:F
        //   184: ldc             0.5
        //   186: fadd           
        //   187: fastore        
        //   188: invokevirtual   net/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder.put:(I[F)V
        //   191: goto            346
        //   194: aload_0         /* $receiver */
        //   195: iload           e
        //   197: iconst_4       
        //   198: newarray        F
        //   200: dup            
        //   201: iconst_0       
        //   202: iload           color
        //   204: bipush          16
        //   206: iushr          
        //   207: sipush          255
        //   210: iand           
        //   211: i2f            
        //   212: ldc             255.0
        //   214: fdiv           
        //   215: fastore        
        //   216: dup            
        //   217: iconst_1       
        //   218: iload           color
        //   220: bipush          8
        //   222: iushr          
        //   223: sipush          255
        //   226: iand           
        //   227: i2f            
        //   228: ldc             255.0
        //   230: fdiv           
        //   231: fastore        
        //   232: dup            
        //   233: iconst_2       
        //   234: iload           color
        //   236: sipush          255
        //   239: iand           
        //   240: i2f            
        //   241: ldc             255.0
        //   243: fdiv           
        //   244: fastore        
        //   245: dup            
        //   246: iconst_3       
        //   247: iload           color
        //   249: bipush          24
        //   251: iushr          
        //   252: sipush          255
        //   255: iand           
        //   256: i2f            
        //   257: ldc             255.0
        //   259: fdiv           
        //   260: fastore        
        //   261: invokevirtual   net/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder.put:(I[F)V
        //   264: goto            346
        //   267: aload_0         /* $receiver */
        //   268: iload           e
        //   270: iconst_4       
        //   271: newarray        F
        //   273: dup            
        //   274: iconst_0       
        //   275: fload           u
        //   277: fastore        
        //   278: dup            
        //   279: iconst_1       
        //   280: fload           v
        //   282: fastore        
        //   283: dup            
        //   284: iconst_2       
        //   285: fconst_0       
        //   286: fastore        
        //   287: dup            
        //   288: iconst_3       
        //   289: fconst_1       
        //   290: fastore        
        //   291: invokevirtual   net/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder.put:(I[F)V
        //   294: goto            346
        //   297: aload_0         /* $receiver */
        //   298: iload           e
        //   300: iconst_4       
        //   301: newarray        F
        //   303: dup            
        //   304: iconst_0       
        //   305: aload_2         /* normal */
        //   306: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //   309: d2f            
        //   310: fastore        
        //   311: dup            
        //   312: iconst_1       
        //   313: aload_2         /* normal */
        //   314: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //   317: d2f            
        //   318: fastore        
        //   319: dup            
        //   320: iconst_2       
        //   321: aload_2         /* normal */
        //   322: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //   325: d2f            
        //   326: fastore        
        //   327: dup            
        //   328: iconst_3       
        //   329: fconst_0       
        //   330: fastore        
        //   331: invokevirtual   net/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder.put:(I[F)V
        //   334: goto            346
        //   337: aload_0         /* $receiver */
        //   338: iload           e
        //   340: iconst_0       
        //   341: newarray        F
        //   343: invokevirtual   net/minecraftforge/client/model/pipeline/UnpackedBakedQuad$Builder.put:(I[F)V
        //   346: iinc            e, 1
        //   349: goto            36
        //   352: return         
        //    StackMapTable: 00 0A FD 00 24 01 01 60 07 00 82 26 FC 00 28 07 00 8D FA 00 2C FB 00 48 1D 27 08 05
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
    public static final RawCubeSideInfo buildInfo(@NotNull final TextureAtlasSprite $receiver, @NotNull final Vec2f from, @NotNull final Vec2f to, final boolean bothSides, final int color) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)from, "from");
        Intrinsics.checkParameterIsNotNull((Object)to, "to");
        return new RawCubeSideInfo($receiver, from, to, bothSides, color, 0, 32, null);
    }
    
    @NotNull
    public static final RawCubeSideInfo buildInfo(@NotNull final TextureAtlasSprite $receiver, final float u1, final float v1, final float u2, final float v2, final boolean bothSides, final int color) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new RawCubeSideInfo($receiver, new Vec2f(u1, v1), new Vec2f(u2, v2), bothSides, color, 0, 32, null);
    }
    
    public static final void addQuad(@NotNull final List<RawQuad> $receiver, @NotNull final EnumFacing side, @NotNull final TextureAtlasSprite sprite, final int color, final double x1, final double y1, final double z1, final float u1, final float v1, final double x2, final double y2, final double z2, final float u2, final float v2, final double x3, final double y3, final double z3, final float u3, final float v3, final double x4, final double y4, final double z4, final float u4, final float v4, @Nullable final TRSRTransformation transform, final int tintIndex) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        $receiver.add(new RawQuad(new Vec3d(x1, y1, z1), u1, v1, new Vec3d(x2, y2, z2), u2, v2, new Vec3d(x3, y3, z3), u3, v3, new Vec3d(x4, y4, z4), u4, v4, side, sprite, color, transform, tintIndex));
    }
    
    public static final void addDoubleQuad(@NotNull final List<RawQuad> $receiver, @NotNull final EnumFacing side, @NotNull final TextureAtlasSprite sprite, final int color, final double x1, final double y1, final double z1, final float u1, final float v1, final double x2, final double y2, final double z2, final float u2, final float v2, final double x3, final double y3, final double z3, final float u3, final float v3, final double x4, final double y4, final double z4, final float u4, final float v4, @Nullable final TRSRTransformation transform, final int tintIndex) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        addQuad($receiver, side, sprite, color, x1, y1, z1, u1, v1, x2, y2, z2, u2, v2, x3, y3, z3, u3, v3, x4, y4, z4, u4, v4, transform, tintIndex);
        addQuad($receiver, side, sprite, color, x4, y4, z4, u4, v4, x3, y3, z3, u3, v3, x2, y2, z2, u2, v2, x1, y1, z1, u1, v1, transform, tintIndex);
    }
    
    public static final void addFullQuad(@NotNull final List<RawQuad> $receiver, @NotNull final EnumFacing side, @NotNull final TextureAtlasSprite sprite, final int color, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2, final double x3, final double y3, final double z3, final double x4, final double y4, final double z4, @Nullable final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        addQuad$default((List)$receiver, side, sprite, color, x1, y1, z1, 0.0f, 0.0f, x2, y2, z2, 16.0f, 0.0f, x3, y3, z3, 16.0f, 16.0f, x4, y4, z4, 0.0f, 16.0f, transform, 0, 16777216, (Object)null);
    }
    
    public static final void addFullDoubleQuad(@NotNull final List<RawQuad> $receiver, @NotNull final EnumFacing side, @NotNull final TextureAtlasSprite sprite, final int color, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2, final double x3, final double y3, final double z3, final double x4, final double y4, final double z4, @Nullable final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        addDoubleQuad$default((List)$receiver, side, sprite, color, x1, y1, z1, 0.0f, 0.0f, x2, y2, z2, 16.0f, 0.0f, x3, y3, z3, 16.0f, 16.0f, x4, y4, z4, 0.0f, 16.0f, transform, 0, 16777216, (Object)null);
    }
    
    public static final void addDoubleFace(@NotNull final List<RawQuad> $receiver, @NotNull final EnumFacing facing, @NotNull final TextureAtlasSprite sprite, final int color, @Nullable final TRSRTransformation transform) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        addDoubleFace$default((List)$receiver, facing, sprite, color, new Vec3d(0.0, 0.0, 0.0), new Vec3d(32.0, 32.0, 32.0), new Vec2f(0.0f, 0.0f), new Vec2f(16.0f, 16.0f), transform, 0, 256, (Object)null);
    }
    
    public static final void addDoubleFace(@NotNull final List<RawQuad> $receiver, @NotNull final EnumFacing facing, @NotNull final TextureAtlasSprite sprite, final int color, @NotNull final Vec3d p1, @NotNull final Vec3d p2, @NotNull final Vec2f t1, @NotNull final Vec2f t2, @Nullable final TRSRTransformation transform, final int tintIndex) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        Intrinsics.checkParameterIsNotNull((Object)p1, "p1");
        Intrinsics.checkParameterIsNotNull((Object)p2, "p2");
        Intrinsics.checkParameterIsNotNull((Object)t1, "t1");
        Intrinsics.checkParameterIsNotNull((Object)t2, "t2");
        addFace(facing, sprite, color, p1, p2, t1, t2, (Function11<? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super EnumFacing, ? super TextureAtlasSprite, ? super Integer, Unit>)new Baking_utilsKt$addDoubleFace.Baking_utilsKt$addDoubleFace$1((List)$receiver, transform, tintIndex));
    }
    
    public static final void addSingleFace(@NotNull final List<RawQuad> $receiver, @NotNull final EnumFacing facing, @NotNull final TextureAtlasSprite sprite, final int color, @NotNull final Vec3d p1, @NotNull final Vec3d p2, @NotNull final Vec2f t1, @NotNull final Vec2f t2, @NotNull final TRSRTransformation transform, final int tintIndex) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        Intrinsics.checkParameterIsNotNull((Object)p1, "p1");
        Intrinsics.checkParameterIsNotNull((Object)p2, "p2");
        Intrinsics.checkParameterIsNotNull((Object)t1, "t1");
        Intrinsics.checkParameterIsNotNull((Object)t2, "t2");
        Intrinsics.checkParameterIsNotNull((Object)transform, "transform");
        addFace(facing, sprite, color, p1, p2, t1, t2, (Function11<? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super EnumFacing, ? super TextureAtlasSprite, ? super Integer, Unit>)new Baking_utilsKt$addSingleFace.Baking_utilsKt$addSingleFace$1((List)$receiver, transform, tintIndex));
    }
    
    public static final void addFace(@NotNull final EnumFacing facing, @NotNull final TextureAtlasSprite sprite, final int color, @NotNull final Vec3d p1, @NotNull final Vec3d p2, @NotNull final Vec2f t1, @NotNull final Vec2f t2, @NotNull final Function11<? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super Vec3d, ? super Vec2f, ? super EnumFacing, ? super TextureAtlasSprite, ? super Integer, Unit> thingy) {
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        Intrinsics.checkParameterIsNotNull((Object)p1, "p1");
        Intrinsics.checkParameterIsNotNull((Object)p2, "p2");
        Intrinsics.checkParameterIsNotNull((Object)t1, "t1");
        Intrinsics.checkParameterIsNotNull((Object)t2, "t2");
        Intrinsics.checkParameterIsNotNull((Object)thingy, "thingy");
        switch (Baking_utilsKt$WhenMappings.$EnumSwitchMapping$1[facing.ordinal()]) {
            case 1: {
                thingy.invoke((Object)new Vec3d(p1.field_72450_a, p1.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p1.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p1.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p1.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t2.field_189983_j), (Object)facing, (Object)sprite, (Object)color);
                break;
            }
            case 2: {
                thingy.invoke((Object)new Vec3d(p2.field_72450_a, p2.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p2.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p2.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p2.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t2.field_189983_j), (Object)facing, (Object)sprite, (Object)color);
                break;
            }
            case 3: {
                thingy.invoke((Object)new Vec3d(p1.field_72450_a, p2.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p2.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p1.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p1.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t1.field_189983_j), (Object)facing, (Object)sprite, (Object)color);
                break;
            }
            case 4: {
                thingy.invoke((Object)new Vec3d(p2.field_72450_a, p2.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p2.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p1.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p1.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t1.field_189983_j), (Object)facing, (Object)sprite, (Object)color);
                break;
            }
            case 5: {
                thingy.invoke((Object)new Vec3d(p2.field_72450_a, p2.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p2.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p1.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p2.field_72450_a, p1.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t1.field_189983_j), (Object)facing, (Object)sprite, (Object)color);
                break;
            }
            case 6: {
                thingy.invoke((Object)new Vec3d(p1.field_72450_a, p2.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p2.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t2.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p1.field_72448_b, p1.field_72449_c), (Object)new Vec2f(t1.field_189982_i, t1.field_189983_j), (Object)new Vec3d(p1.field_72450_a, p1.field_72448_b, p2.field_72449_c), (Object)new Vec2f(t2.field_189982_i, t1.field_189983_j), (Object)facing, (Object)sprite, (Object)color);
                break;
            }
        }
    }
}
