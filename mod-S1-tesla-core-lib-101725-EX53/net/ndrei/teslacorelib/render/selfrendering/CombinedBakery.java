// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.render.selfrendering;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraftforge.common.model.TRSRTransformation;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import net.minecraft.block.state.IBlockState;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u0003\"\u00020\u0001¢\u0006\u0002\u0010\u0004B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\u0010\u0006J<\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0016" }, d2 = { "Lnet/ndrei/teslacorelib/render/selfrendering/CombinedBakery;", "Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;", "bakeries", "", "([Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;)V", "", "(Ljava/lang/Iterable;)V", "getBakeries", "()Ljava/lang/Iterable;", "getQuads", "", "Lnet/minecraft/client/renderer/block/model/BakedQuad;", "state", "Lnet/minecraft/block/state/IBlockState;", "stack", "Lnet/minecraft/item/ItemStack;", "side", "Lnet/minecraft/util/EnumFacing;", "vertexFormat", "Lnet/minecraft/client/renderer/vertex/VertexFormat;", "transform", "Lnet/minecraftforge/common/model/TRSRTransformation;", "tesla-core-lib" })
public final class CombinedBakery implements IBakery
{
    @NotNull
    private final Iterable<IBakery> bakeries;
    
    @NotNull
    @Override
    public List<BakedQuad> getQuads(@Nullable final IBlockState state, @Nullable final ItemStack stack, @Nullable final EnumFacing side, @NotNull final VertexFormat vertexFormat, @NotNull final TRSRTransformation transform) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: ldc             "vertexFormat"
        //     4: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     7: aload           transform
        //     9: ldc             "transform"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: aload_0         /* this */
        //    15: getfield        net/ndrei/teslacorelib/render/selfrendering/CombinedBakery.bakeries:Ljava/lang/Iterable;
        //    18: astore          6
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: invokespecial   java/util/ArrayList.<init>:()V
        //    27: checkcast       Ljava/util/List;
        //    30: astore          7
        //    32: nop            
        //    33: aload           initial$iv
        //    35: astore          accumulator$iv
        //    37: aload           $receiver$iv
        //    39: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    44: astore          9
        //    46: aload           9
        //    48: invokeinterface java/util/Iterator.hasNext:()Z
        //    53: ifeq            116
        //    56: aload           9
        //    58: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    63: astore          element$iv
        //    65: aload           accumulator$iv
        //    67: aload           element$iv
        //    69: checkcast       Lnet/ndrei/teslacorelib/render/selfrendering/IBakery;
        //    72: astore          11
        //    74: astore          list
        //    76: aload           list
        //    78: astore          13
        //    80: aload           13
        //    82: astore          it
        //    84: aload           it
        //    86: aload           bakery
        //    88: aload_1         /* state */
        //    89: aload_2         /* stack */
        //    90: aload_3         /* side */
        //    91: aload           vertexFormat
        //    93: aload           transform
        //    95: invokeinterface net/ndrei/teslacorelib/render/selfrendering/IBakery.getQuads:(Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/client/renderer/vertex/VertexFormat;Lnet/minecraftforge/common/model/TRSRTransformation;)Ljava/util/List;
        //   100: checkcast       Ljava/util/Collection;
        //   103: invokeinterface java/util/List.addAll:(Ljava/util/Collection;)Z
        //   108: pop            
        //   109: aload           13
        //   111: astore          accumulator$iv
        //   113: goto            46
        //   116: aload           accumulator$iv
        //   118: areturn        
        //    Signature:
        //  (Lnet/minecraft/block/state/IBlockState;Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/client/renderer/vertex/VertexFormat;Lnet/minecraftforge/common/model/TRSRTransformation;)Ljava/util/List<Lnet/minecraft/client/renderer/block/model/BakedQuad;>;
        //    StackMapTable: 00 02 FF 00 2E 00 0A 07 00 02 07 00 46 07 00 48 07 00 4A 07 00 4C 07 00 4E 07 00 40 07 00 3E 07 00 3E 07 00 50 00 00 FB 00 45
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
    public final Iterable<IBakery> getBakeries() {
        return this.bakeries;
    }
    
    public CombinedBakery(@NotNull final Iterable<? extends IBakery> bakeries) {
        Intrinsics.checkParameterIsNotNull((Object)bakeries, "bakeries");
        this.bakeries = (Iterable<IBakery>)bakeries;
    }
    
    public CombinedBakery(@NotNull final IBakery... bakeries) {
        Intrinsics.checkParameterIsNotNull((Object)bakeries, "bakeries");
        this(ArraysKt.asIterable((Object[])bakeries));
    }
}
