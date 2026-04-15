// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import java.util.ArrayList;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.items.IItemHandler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.EnumFacing;
import net.ndrei.teslacorelib.capabilities.inventory.SidedItemHandlerConfig;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u001d\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/SidedItemHandler;", "Lnet/ndrei/teslacorelib/inventory/MultiItemHandler;", "Lnet/ndrei/teslacorelib/inventory/ISidedItemHandler;", "sidedConfig", "Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;", "(Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;)V", "handlers", "", "Lnet/minecraftforge/items/IItemHandler;", "(Ljava/util/List;Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;)V", "getSideWrapper", "Lnet/ndrei/teslacorelib/inventory/SidedItemHandlerWrapper;", "side", "Lnet/minecraft/util/EnumFacing;", "getSlotsForFace", "", "tesla-core-lib" })
public final class SidedItemHandler extends MultiItemHandler implements ISidedItemHandler
{
    private final SidedItemHandlerConfig sidedConfig;
    
    @NotNull
    @Override
    public int[] getSlotsForFace(@NotNull final EnumFacing side) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "side"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: iconst_0       
        //     7: newarray        I
        //     9: astore_2        /* result */
        //    10: iconst_0       
        //    11: istore_3        /* index */
        //    12: iconst_0       
        //    13: istore          4
        //    15: aload_0         /* this */
        //    16: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventories:()I
        //    19: iconst_1       
        //    20: isub           
        //    21: istore          5
        //    23: iload           4
        //    25: iload           5
        //    27: if_icmpgt       163
        //    30: aload_0         /* this */
        //    31: iload           i
        //    33: invokevirtual   net/ndrei/teslacorelib/inventory/SidedItemHandler.getInventory:(I)Lnet/minecraftforge/items/IItemHandler;
        //    36: astore          handler
        //    38: aload           handler
        //    40: invokeinterface net/minecraftforge/items/IItemHandler.getSlots:()I
        //    45: istore          size
        //    47: aload           handler
        //    49: instanceof      Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //    52: ifeq            145
        //    55: aload           handler
        //    57: checkcast       Lnet/ndrei/teslacorelib/inventory/ColoredItemHandler;
        //    60: invokevirtual   net/ndrei/teslacorelib/inventory/ColoredItemHandler.getColor:()Lnet/minecraft/item/EnumDyeColor;
        //    63: astore          color
        //    65: aload_0         /* this */
        //    66: getfield        net/ndrei/teslacorelib/inventory/SidedItemHandler.sidedConfig:Lnet/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig;
        //    69: dup            
        //    70: ifnonnull       76
        //    73: invokestatic    kotlin/jvm/internal/Intrinsics.throwNpe:()V
        //    76: aload           color
        //    78: aload_1         /* side */
        //    79: invokevirtual   net/ndrei/teslacorelib/capabilities/inventory/SidedItemHandlerConfig.isSideSet:(Lnet/minecraft/item/EnumDyeColor;Lnet/minecraft/util/EnumFacing;)Z
        //    82: ifeq            145
        //    85: aload_2         /* result */
        //    86: arraylength    
        //    87: istore          startIndex
        //    89: aload_2         /* result */
        //    90: aload_2         /* result */
        //    91: arraylength    
        //    92: iload           size
        //    94: iadd           
        //    95: invokestatic    java/util/Arrays.copyOf:([II)[I
        //    98: dup            
        //    99: ldc             "Arrays.copyOf(result, result.size + size)"
        //   101: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   104: astore_2        /* result */
        //   105: iconst_0       
        //   106: istore          10
        //   108: iload           size
        //   110: iconst_1       
        //   111: isub           
        //   112: istore          11
        //   114: iload           10
        //   116: iload           11
        //   118: if_icmpgt       145
        //   121: aload_2         /* result */
        //   122: iload           startIndex
        //   124: iload           x
        //   126: iadd           
        //   127: iload_3         /* index */
        //   128: iload           x
        //   130: iadd           
        //   131: iastore        
        //   132: iload           x
        //   134: iload           11
        //   136: if_icmpeq       145
        //   139: iinc            x, 1
        //   142: goto            121
        //   145: iload_3         /* index */
        //   146: iload           size
        //   148: iadd           
        //   149: istore_3        /* index */
        //   150: iload           i
        //   152: iload           5
        //   154: if_icmpeq       163
        //   157: iinc            i, 1
        //   160: goto            30
        //   163: aload_2         /* result */
        //   164: areturn        
        //    StackMapTable: 00 05 FF 00 1E 00 06 07 00 02 07 00 31 07 00 33 01 01 01 00 00 FF 00 2D 00 09 07 00 02 07 00 31 07 00 33 01 01 01 07 00 39 01 07 00 4A 00 01 07 00 4C FE 00 2C 01 01 01 FF 00 17 00 08 07 00 02 07 00 31 07 00 33 01 01 01 07 00 39 01 00 00 F9 00 11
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
    public final SidedItemHandlerWrapper getSideWrapper(@NotNull final EnumFacing side) {
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        return new SidedItemHandlerWrapper(this, side);
    }
    
    public SidedItemHandler(@Nullable final List<IItemHandler> handlers, @NotNull final SidedItemHandlerConfig sidedConfig) {
        Intrinsics.checkParameterIsNotNull((Object)sidedConfig, "sidedConfig");
        SidedItemHandler sidedItemHandler = this;
        List<IItemHandler> handlers2 = handlers;
        if (handlers == null) {
            final List list = new ArrayList();
            sidedItemHandler = this;
            handlers2 = list;
        }
        new MultiItemHandler(handlers2);
        this.sidedConfig = sidedConfig;
    }
    
    public SidedItemHandler(@NotNull final SidedItemHandlerConfig sidedConfig) {
        Intrinsics.checkParameterIsNotNull((Object)sidedConfig, "sidedConfig");
        this(null, sidedConfig);
    }
}
