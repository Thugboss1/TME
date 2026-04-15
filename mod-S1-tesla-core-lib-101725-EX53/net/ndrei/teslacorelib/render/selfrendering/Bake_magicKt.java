// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import javax.vecmath.Vector3f;
import java.nio.FloatBuffer;
import javax.vecmath.Matrix4f;
import java.util.Map;
import net.minecraft.client.renderer.block.statemap.DefaultStateMapper;
import net.minecraft.block.state.IBlockState;
import kotlin.NoWhenBranchMatchedException;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$AxisDirection;
import java.util.ArrayList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.List;
import net.minecraft.util.EnumFacing$Axis;
import kotlin.TuplesKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.Vec3d;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.AxisAlignedBB;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a<\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012\u001a8\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\n0\b*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e\u001a\u0015\u0010\u0014\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0086\u0002\u001a$\u0010\u0017\u001a\u00020\u0002*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u000e\u001a8\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\n*\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u001a\u001a\u00020\u000e\u001a\u0012\u0010\u001c\u001a\n \u001e*\u0004\u0018\u00010\u001d0\u001d*\u00020\u001f\u001a\u0015\u0010 \u001a\u00020\u0015*\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0086\u0002\u001a\u0015\u0010\"\u001a\u00020\u0015*\u00020\u00152\u0006\u0010!\u001a\u00020\u0015H\u0086\u0002\u001a\"\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\n*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\n\u001a\u0015\u0010$\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0010H\u0086\u0002\u001a\n\u0010%\u001a\u00020&*\u00020'\u001a\n\u0010(\u001a\u00020\u0001*\u00020\u0015\u001a\n\u0010)\u001a\u00020\u0015*\u00020\u0001\u001a\r\u0010*\u001a\u00020\u0015*\u00020\u0015H\u0086\u0002\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0015\u0010\u0005\u001a\u00020\u0001*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006+" }, d2 = { "max", "Lnet/minecraft/util/math/Vec3d;", "Lnet/minecraft/util/math/AxisAlignedBB;", "getMax", "(Lnet/minecraft/util/math/AxisAlignedBB;)Lnet/minecraft/util/math/Vec3d;", "min", "getMin", "chamfers", "", "Lnet/ndrei/teslacorelib/render/selfrendering/RawLump;", "Lkotlin/Pair;", "axis", "Lnet/minecraft/util/EnumFacing$Axis;", "size", "", "chamfer", "", "sprite", "Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;", "corners", "div", "Ljavax/vecmath/Vector3f;", "scale", "getAxisAlignedAABB32", "Lnet/minecraft/util/EnumFacing;", "padding", "offset", "getAxisSizedCoords32", "getPropertyString", "", "kotlin.jvm.PlatformType", "Lnet/minecraft/block/state/IBlockState;", "minus", "other", "plus", "sortCoords", "times", "toFloatBuffer", "Ljava/nio/FloatBuffer;", "Ljavax/vecmath/Matrix4f;", "toVec3d", "toVector3f", "unaryMinus", "tesla-core-lib" })
public final class Bake_magicKt
{
    @NotNull
    public static final Vec3d getMin(@NotNull final AxisAlignedBB $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Vec3d($receiver.field_72340_a, $receiver.field_72338_b, $receiver.field_72339_c);
    }
    
    @NotNull
    public static final Vec3d getMax(@NotNull final AxisAlignedBB $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Vec3d($receiver.field_72336_d, $receiver.field_72337_e, $receiver.field_72334_f);
    }
    
    @NotNull
    public static final Pair<Vec3d, Vec3d> sortCoords(@NotNull final Pair<? extends Vec3d, ? extends Vec3d> $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return (Pair<Vec3d, Vec3d>)TuplesKt.to((Object)new Vec3d(Math.min(((Vec3d)$receiver.getFirst()).field_72450_a, ((Vec3d)$receiver.getSecond()).field_72450_a), Math.min(((Vec3d)$receiver.getFirst()).field_72448_b, ((Vec3d)$receiver.getSecond()).field_72448_b), Math.min(((Vec3d)$receiver.getFirst()).field_72449_c, ((Vec3d)$receiver.getSecond()).field_72449_c)), (Object)new Vec3d(Math.max(((Vec3d)$receiver.getFirst()).field_72450_a, ((Vec3d)$receiver.getSecond()).field_72450_a), Math.max(((Vec3d)$receiver.getFirst()).field_72448_b, ((Vec3d)$receiver.getSecond()).field_72448_b), Math.max(((Vec3d)$receiver.getFirst()).field_72449_c, ((Vec3d)$receiver.getSecond()).field_72449_c)));
    }
    
    @NotNull
    public static final List<Pair<Vec3d, Vec3d>> corners(@NotNull final Pair<? extends Vec3d, ? extends Vec3d> $receiver, @NotNull final EnumFacing$Axis axis, final double size) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* axis */
        //     7: ldc             "axis"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: invokespecial   java/util/ArrayList.<init>:()V
        //    19: checkcast       Ljava/util/List;
        //    22: astore          list
        //    24: aload_0         /* $receiver */
        //    25: invokestatic    net/ndrei/teslacorelib/render/selfrendering/Bake_magicKt.sortCoords:(Lkotlin/Pair;)Lkotlin/Pair;
        //    28: astore          pair
        //    30: aload           pair
        //    32: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //    35: checkcast       Lnet/minecraft/util/math/Vec3d;
        //    38: aload           pair
        //    40: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //    43: checkcast       Lnet/minecraft/util/math/Vec3d;
        //    46: invokevirtual   net/minecraft/util/math/Vec3d.func_178788_d:(Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;
        //    49: astore          diff
        //    51: aload_1         /* axis */
        //    52: getstatic       net/ndrei/teslacorelib/render/selfrendering/Bake_magicKt$WhenMappings.$EnumSwitchMapping$0:[I
        //    55: swap           
        //    56: invokevirtual   net/minecraft/util/EnumFacing$Axis.ordinal:()I
        //    59: iaload         
        //    60: tableswitch {
        //                2: 88
        //                3: 266
        //                4: 444
        //          default: 619
        //        }
        //    88: aload           list
        //    90: aload           pair
        //    92: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //    95: aload           pair
        //    97: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   100: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   103: aload           diff
        //   105: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //   108: dload_2         /* size */
        //   109: dload_2         /* size */
        //   110: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   113: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   116: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   121: pop            
        //   122: aload           list
        //   124: aload           pair
        //   126: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   129: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   132: dconst_0       
        //   133: dconst_0       
        //   134: aload           diff
        //   136: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //   139: dload_2         /* size */
        //   140: dsub           
        //   141: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   144: aload           pair
        //   146: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   149: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   152: dconst_0       
        //   153: aload           diff
        //   155: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //   158: dneg           
        //   159: dload_2         /* size */
        //   160: dadd           
        //   161: dconst_0       
        //   162: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   165: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   168: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   173: pop            
        //   174: aload           list
        //   176: aload           pair
        //   178: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   181: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   184: aload           diff
        //   186: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //   189: dneg           
        //   190: dload_2         /* size */
        //   191: dneg           
        //   192: dload_2         /* size */
        //   193: dneg           
        //   194: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   197: aload           pair
        //   199: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   202: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   205: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   210: pop            
        //   211: aload           list
        //   213: aload           pair
        //   215: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   218: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   221: dconst_0       
        //   222: aload           diff
        //   224: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //   227: dload_2         /* size */
        //   228: dsub           
        //   229: dconst_0       
        //   230: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   233: aload           pair
        //   235: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   238: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   241: dconst_0       
        //   242: dconst_0       
        //   243: aload           diff
        //   245: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //   248: dneg           
        //   249: dload_2         /* size */
        //   250: dadd           
        //   251: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   254: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   257: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   262: pop            
        //   263: goto            619
        //   266: aload           list
        //   268: aload           pair
        //   270: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   273: aload           pair
        //   275: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   278: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   281: dload_2         /* size */
        //   282: aload           diff
        //   284: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //   287: dload_2         /* size */
        //   288: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   291: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   294: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   299: pop            
        //   300: aload           list
        //   302: aload           pair
        //   304: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   307: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   310: dconst_0       
        //   311: dconst_0       
        //   312: aload           diff
        //   314: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //   317: dload_2         /* size */
        //   318: dsub           
        //   319: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   322: aload           pair
        //   324: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   327: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   330: aload           diff
        //   332: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //   335: dneg           
        //   336: dload_2         /* size */
        //   337: dadd           
        //   338: dconst_0       
        //   339: dconst_0       
        //   340: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   343: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   346: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   351: pop            
        //   352: aload           list
        //   354: aload           pair
        //   356: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   359: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   362: dload_2         /* size */
        //   363: dneg           
        //   364: aload           diff
        //   366: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //   369: dneg           
        //   370: dload_2         /* size */
        //   371: dneg           
        //   372: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   375: aload           pair
        //   377: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   380: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   383: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   388: pop            
        //   389: aload           list
        //   391: aload           pair
        //   393: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   396: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   399: aload           diff
        //   401: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //   404: dload_2         /* size */
        //   405: dsub           
        //   406: dconst_0       
        //   407: dconst_0       
        //   408: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   411: aload           pair
        //   413: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   416: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   419: dconst_0       
        //   420: dconst_0       
        //   421: aload           diff
        //   423: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //   426: dneg           
        //   427: dload_2         /* size */
        //   428: dadd           
        //   429: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   432: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   435: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   440: pop            
        //   441: goto            619
        //   444: aload           list
        //   446: aload           pair
        //   448: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   451: aload           pair
        //   453: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   456: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   459: dload_2         /* size */
        //   460: dload_2         /* size */
        //   461: aload           diff
        //   463: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //   466: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   469: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   472: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   477: pop            
        //   478: aload           list
        //   480: aload           pair
        //   482: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   485: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   488: aload           diff
        //   490: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //   493: dload_2         /* size */
        //   494: dsub           
        //   495: dconst_0       
        //   496: dconst_0       
        //   497: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   500: aload           pair
        //   502: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   505: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   508: dconst_0       
        //   509: aload           diff
        //   511: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //   514: dneg           
        //   515: dload_2         /* size */
        //   516: dadd           
        //   517: dconst_0       
        //   518: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   521: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   524: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   529: pop            
        //   530: aload           list
        //   532: aload           pair
        //   534: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   537: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   540: dload_2         /* size */
        //   541: dneg           
        //   542: dload_2         /* size */
        //   543: dneg           
        //   544: aload           diff
        //   546: getfield        net/minecraft/util/math/Vec3d.field_72449_c:D
        //   549: dneg           
        //   550: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   553: aload           pair
        //   555: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   558: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   561: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   566: pop            
        //   567: aload           list
        //   569: aload           pair
        //   571: invokevirtual   kotlin/Pair.getFirst:()Ljava/lang/Object;
        //   574: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   577: dconst_0       
        //   578: aload           diff
        //   580: getfield        net/minecraft/util/math/Vec3d.field_72448_b:D
        //   583: dload_2         /* size */
        //   584: dsub           
        //   585: dconst_0       
        //   586: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   589: aload           pair
        //   591: invokevirtual   kotlin/Pair.getSecond:()Ljava/lang/Object;
        //   594: checkcast       Lnet/minecraft/util/math/Vec3d;
        //   597: aload           diff
        //   599: getfield        net/minecraft/util/math/Vec3d.field_72450_a:D
        //   602: dneg           
        //   603: dload_2         /* size */
        //   604: dadd           
        //   605: dconst_0       
        //   606: dconst_0       
        //   607: invokevirtual   net/minecraft/util/math/Vec3d.func_72441_c:(DDD)Lnet/minecraft/util/math/Vec3d;
        //   610: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //   613: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   618: pop            
        //   619: invokestatic    net/minecraft/client/Minecraft.func_71410_x:()Lnet/minecraft/client/Minecraft;
        //   622: getfield        net/minecraft/client/Minecraft.field_71439_g:Lnet/minecraft/client/entity/EntityPlayerSP;
        //   625: dup            
        //   626: ldc             "Minecraft.getMinecraft().player"
        //   628: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   631: invokevirtual   net/minecraft/client/entity/EntityPlayerSP.func_180425_c:()Lnet/minecraft/util/math/BlockPos;
        //   634: astore          p
        //   636: aload           list
        //   638: checkcast       Ljava/lang/Iterable;
        //   641: astore          $receiver$iv
        //   643: aload           $receiver$iv
        //   645: astore          9
        //   647: new             Ljava/util/ArrayList;
        //   650: dup            
        //   651: aload           $receiver$iv
        //   653: bipush          10
        //   655: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   658: invokespecial   java/util/ArrayList.<init>:(I)V
        //   661: checkcast       Ljava/util/Collection;
        //   664: astore          destination$iv$iv
        //   666: aload           $receiver$iv$iv
        //   668: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   673: astore          11
        //   675: aload           11
        //   677: invokeinterface java/util/Iterator.hasNext:()Z
        //   682: ifeq            725
        //   685: aload           11
        //   687: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   692: astore          item$iv$iv
        //   694: aload           destination$iv$iv
        //   696: aload           item$iv$iv
        //   698: checkcast       Lkotlin/Pair;
        //   701: astore          13
        //   703: astore          17
        //   705: aload           it
        //   707: invokestatic    net/ndrei/teslacorelib/render/selfrendering/Bake_magicKt.sortCoords:(Lkotlin/Pair;)Lkotlin/Pair;
        //   710: astore          18
        //   712: aload           17
        //   714: aload           18
        //   716: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   721: pop            
        //   722: goto            675
        //   725: aload           destination$iv$iv
        //   727: checkcast       Ljava/util/List;
        //   730: areturn        
        //    Signature:
        //  (Lkotlin/Pair<+Lnet/minecraft/util/math/Vec3d;+Lnet/minecraft/util/math/Vec3d;>;Lnet/minecraft/util/EnumFacing$Axis;D)Ljava/util/List<Lkotlin/Pair<Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;>;>;
        //    StackMapTable: 00 06 FE 00 58 07 00 86 07 00 60 07 00 44 FB 00 B1 FB 00 B1 FB 00 AE FF 00 37 00 0B 07 00 60 07 00 94 03 07 00 86 07 00 60 07 00 44 07 00 C8 07 00 B7 07 00 B7 07 00 C2 07 00 CA 00 00 31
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
    public static final List<RawLump> chamfers(@NotNull final Pair<? extends Vec3d, ? extends Vec3d> $receiver, @NotNull final EnumFacing$Axis axis, final double size, final float chamfer, @NotNull final TextureAtlasSprite sprite) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)axis, "axis");
        Intrinsics.checkParameterIsNotNull((Object)sprite, "sprite");
        final List lumps = new ArrayList();
        final List corners = corners($receiver, axis, size);
        if (axis != EnumFacing$Axis.Y) {
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(0), axis, EnumFacing$AxisDirection.NEGATIVE, EnumFacing$AxisDirection.NEGATIVE, chamfer, sprite, false, 64, (Object)null));
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(1), axis, EnumFacing$AxisDirection.POSITIVE, EnumFacing$AxisDirection.NEGATIVE, chamfer, sprite, false, 64, (Object)null));
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(2), axis, EnumFacing$AxisDirection.POSITIVE, EnumFacing$AxisDirection.POSITIVE, chamfer, sprite, false, 64, (Object)null));
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(3), axis, EnumFacing$AxisDirection.NEGATIVE, EnumFacing$AxisDirection.POSITIVE, chamfer, sprite, false, 64, (Object)null));
        }
        else {
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(0), axis, EnumFacing$AxisDirection.NEGATIVE, EnumFacing$AxisDirection.NEGATIVE, chamfer, sprite, false, 64, (Object)null));
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(1), axis, EnumFacing$AxisDirection.NEGATIVE, EnumFacing$AxisDirection.POSITIVE, chamfer, sprite, false, 64, (Object)null));
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(2), axis, EnumFacing$AxisDirection.POSITIVE, EnumFacing$AxisDirection.POSITIVE, chamfer, sprite, false, 64, (Object)null));
            lumps.add(RawLump.Companion.chamfer$default(RawLump.Companion, (Pair)corners.get(3), axis, EnumFacing$AxisDirection.POSITIVE, EnumFacing$AxisDirection.NEGATIVE, chamfer, sprite, false, 64, (Object)null));
        }
        return lumps;
    }
    
    @NotNull
    public static final Pair<Double, Double> getAxisSizedCoords32(@NotNull final EnumFacing $receiver, @NotNull final EnumFacing$Axis axis, final double padding, final double size, final double offset) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)axis, "axis");
        if ($receiver.func_176740_k() == axis) {
            final EnumFacing$AxisDirection func_176743_c = $receiver.func_176743_c();
            if (func_176743_c != null) {
                switch (Bake_magicKt$WhenMappings.$EnumSwitchMapping$1[func_176743_c.ordinal()]) {
                    case 1: {
                        final Pair pair = TuplesKt.to((Object)offset, (Object)size);
                        return (Pair<Double, Double>)pair;
                    }
                    case 2: {
                        final Pair pair = TuplesKt.to((Object)(32.0 - size - offset), (Object)size);
                        return (Pair<Double, Double>)pair;
                    }
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        final Pair pair = TuplesKt.to((Object)padding, (Object)(32.0 - padding * 2.0));
        return (Pair<Double, Double>)pair;
    }
    
    @NotNull
    public static final AxisAlignedBB getAxisAlignedAABB32(@NotNull final EnumFacing $receiver, final double padding, final double size, final double offset) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $receiver */
        //     7: getstatic       net/minecraft/util/EnumFacing$Axis.X:Lnet/minecraft/util/EnumFacing$Axis;
        //    10: dload_1         /* padding */
        //    11: dload_3         /* size */
        //    12: dload           offset
        //    14: invokestatic    net/ndrei/teslacorelib/render/selfrendering/Bake_magicKt.getAxisSizedCoords32:(Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/EnumFacing$Axis;DDD)Lkotlin/Pair;
        //    17: astore          11
        //    19: aload           11
        //    21: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //    24: checkcast       Ljava/lang/Number;
        //    27: invokevirtual   java/lang/Number.doubleValue:()D
        //    30: dstore          7
        //    32: aload           11
        //    34: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //    37: checkcast       Ljava/lang/Number;
        //    40: invokevirtual   java/lang/Number.doubleValue:()D
        //    43: dstore          width
        //    45: aload_0         /* $receiver */
        //    46: getstatic       net/minecraft/util/EnumFacing$Axis.Y:Lnet/minecraft/util/EnumFacing$Axis;
        //    49: dload_1         /* padding */
        //    50: dload_3         /* size */
        //    51: dload           offset
        //    53: invokestatic    net/ndrei/teslacorelib/render/selfrendering/Bake_magicKt.getAxisSizedCoords32:(Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/EnumFacing$Axis;DDD)Lkotlin/Pair;
        //    56: astore          15
        //    58: aload           15
        //    60: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //    63: checkcast       Ljava/lang/Number;
        //    66: invokevirtual   java/lang/Number.doubleValue:()D
        //    69: dstore          11
        //    71: aload           15
        //    73: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //    76: checkcast       Ljava/lang/Number;
        //    79: invokevirtual   java/lang/Number.doubleValue:()D
        //    82: dstore          height
        //    84: aload_0         /* $receiver */
        //    85: getstatic       net/minecraft/util/EnumFacing$Axis.Z:Lnet/minecraft/util/EnumFacing$Axis;
        //    88: dload_1         /* padding */
        //    89: dload_3         /* size */
        //    90: dload           offset
        //    92: invokestatic    net/ndrei/teslacorelib/render/selfrendering/Bake_magicKt.getAxisSizedCoords32:(Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/EnumFacing$Axis;DDD)Lkotlin/Pair;
        //    95: astore          19
        //    97: aload           19
        //    99: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   102: checkcast       Ljava/lang/Number;
        //   105: invokevirtual   java/lang/Number.doubleValue:()D
        //   108: dstore          15
        //   110: aload           19
        //   112: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   115: checkcast       Ljava/lang/Number;
        //   118: invokevirtual   java/lang/Number.doubleValue:()D
        //   121: dstore          depth
        //   123: getstatic       net/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox.Companion:Lnet/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox$Companion;
        //   126: dload           x
        //   128: dload           y
        //   130: dload           z
        //   132: dload           width
        //   134: dload           height
        //   136: dload           depth
        //   138: invokevirtual   net/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox$Companion.big32Sized:(DDDDDD)Lnet/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox;
        //   141: invokevirtual   net/ndrei/teslacorelib/blocks/multipart/BlockPartHitBox.getAabb:()Lnet/minecraft/util/math/AxisAlignedBB;
        //   144: areturn        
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
    
    public static final String getPropertyString(@NotNull final IBlockState $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new DefaultStateMapper().func_178131_a((Map)$receiver.func_177228_b());
    }
    
    @NotNull
    public static final FloatBuffer toFloatBuffer(@NotNull final Matrix4f $receiver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: bipush          16
        //     8: invokestatic    org/lwjgl/BufferUtils.createFloatBuffer:(I)Ljava/nio/FloatBuffer;
        //    11: astore_1        /* matrixBuf */
        //    12: aload_1         /* matrixBuf */
        //    13: invokevirtual   java/nio/FloatBuffer.clear:()Ljava/nio/Buffer;
        //    16: pop            
        //    17: iconst_4       
        //    18: newarray        F
        //    20: astore_2        /* t */
        //    21: iconst_0       
        //    22: istore_3       
        //    23: iconst_3       
        //    24: istore          4
        //    26: iload_3        
        //    27: iload           4
        //    29: if_icmpgt       50
        //    32: aload_0         /* $receiver */
        //    33: iload_3         /* i */
        //    34: aload_2         /* t */
        //    35: invokevirtual   javax/vecmath/Matrix4f.getColumn:(I[F)V
        //    38: aload_1         /* matrixBuf */
        //    39: aload_2         /* t */
        //    40: invokevirtual   java/nio/FloatBuffer.put:([F)Ljava/nio/FloatBuffer;
        //    43: pop            
        //    44: iinc            i, 1
        //    47: goto            26
        //    50: aload_1         /* matrixBuf */
        //    51: invokevirtual   java/nio/FloatBuffer.flip:()Ljava/nio/Buffer;
        //    54: pop            
        //    55: aload_1         /* matrixBuf */
        //    56: dup            
        //    57: ldc_w           "matrixBuf"
        //    60: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    63: areturn        
        //    StackMapTable: 00 02 FF 00 1A 00 05 07 01 73 07 01 6D 07 01 75 01 01 00 00 17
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
    public static final Vector3f toVector3f(@NotNull final Vec3d $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Vector3f((float)$receiver.field_72450_a, (float)$receiver.field_72448_b, (float)$receiver.field_72449_c);
    }
    
    @NotNull
    public static final Vec3d toVec3d(@NotNull final Vector3f $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Vec3d((double)$receiver.x, (double)$receiver.y, (double)$receiver.z);
    }
    
    @NotNull
    public static final Vector3f unaryMinus(@NotNull final Vector3f $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Vector3f(-$receiver.x, -$receiver.y, -$receiver.z);
    }
    
    @NotNull
    public static final Vector3f minus(@NotNull final Vector3f $receiver, @NotNull final Vector3f other) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)other, "other");
        return new Vector3f($receiver.x - other.x, $receiver.y - other.y, $receiver.z - other.z);
    }
    
    @NotNull
    public static final Vector3f plus(@NotNull final Vector3f $receiver, @NotNull final Vector3f other) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)other, "other");
        return new Vector3f($receiver.x + other.x, $receiver.y + other.y, $receiver.z + other.z);
    }
    
    @NotNull
    public static final Vector3f times(@NotNull final Vector3f $receiver, final float scale) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Vector3f($receiver.x * scale, $receiver.y * scale, $receiver.z * scale);
    }
    
    @NotNull
    public static final Vector3f div(@NotNull final Vector3f $receiver, final float scale) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return new Vector3f($receiver.x / scale, $receiver.y / scale, $receiver.z / scale);
    }
}
