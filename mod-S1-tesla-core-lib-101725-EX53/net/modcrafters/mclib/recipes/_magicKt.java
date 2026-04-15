// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.recipes;

import net.modcrafters.mclib.inventory.implementations.FluidInventory;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.inventory.implementations.ItemInventory;
import net.modcrafters.mclib.inventory.IMachineInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.items.IItemHandler;
import java.util.Map;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u0000.\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0002\u0010\t\u001a\u0012\u0010\n\u001a\u00020\u000b*\u00020\b2\u0006\u0010\f\u001a\u00020\u0005\u001a\u0012\u0010\n\u001a\u00020\r*\u00020\u00062\u0006\u0010\f\u001a\u00020\u0005¨\u0006\u000e" }, d2 = { "createRecipeInventories", "", "Lnet/modcrafters/mclib/inventory/IMachineInventory;", "itemHandlers", "", "", "Lnet/minecraftforge/items/IItemHandler;", "fluidHandlers", "Lnet/minecraftforge/fluids/capability/IFluidHandler;", "(Ljava/util/Map;Ljava/util/Map;)[Lnet/modcrafters/mclib/inventory/IMachineInventory;", "createRecipeInventory", "Lnet/modcrafters/mclib/inventory/implementations/FluidInventory;", "key", "Lnet/modcrafters/mclib/inventory/implementations/ItemInventory;", "tesla-core-lib" })
public final class _magicKt
{
    @NotNull
    public static final IMachineInventory[] createRecipeInventories(@NotNull final Map<String, ? extends IItemHandler> itemHandlers, @NotNull final Map<String, ? extends IFluidHandler> fluidHandlers) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "itemHandlers"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* fluidHandlers */
        //     7: ldc             "fluidHandlers"
        //     9: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    12: new             Ljava/util/ArrayList;
        //    15: dup            
        //    16: invokespecial   java/util/ArrayList.<init>:()V
        //    19: checkcast       Ljava/util/List;
        //    22: astore_2        /* inventories */
        //    23: aload_0         /* itemHandlers */
        //    24: astore_3        /* $receiver$iv */
        //    25: aload_3         /* $receiver$iv */
        //    26: astore          4
        //    28: aload           4
        //    30: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //    35: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //    40: astore          5
        //    42: aload           5
        //    44: invokeinterface java/util/Iterator.hasNext:()Z
        //    49: ifeq            112
        //    52: aload           5
        //    54: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    59: checkcast       Ljava/util/Map$Entry;
        //    62: astore          item$iv
        //    64: aload_2         /* inventories */
        //    65: checkcast       Ljava/util/Collection;
        //    68: aload           item$iv
        //    70: astore          7
        //    72: astore          10
        //    74: aload           it
        //    76: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //    81: checkcast       Lnet/minecraftforge/items/IItemHandler;
        //    84: aload           it
        //    86: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //    91: checkcast       Ljava/lang/String;
        //    94: invokestatic    net/modcrafters/mclib/recipes/_magicKt.createRecipeInventory:(Lnet/minecraftforge/items/IItemHandler;Ljava/lang/String;)Lnet/modcrafters/mclib/inventory/implementations/ItemInventory;
        //    97: astore          11
        //    99: aload           10
        //   101: aload           11
        //   103: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   108: pop            
        //   109: goto            42
        //   112: aload_2         /* inventories */
        //   113: checkcast       Ljava/util/Collection;
        //   116: pop            
        //   117: aload_1         /* fluidHandlers */
        //   118: astore_3        /* $receiver$iv */
        //   119: aload_3         /* $receiver$iv */
        //   120: astore          4
        //   122: aload           4
        //   124: invokeinterface java/util/Map.entrySet:()Ljava/util/Set;
        //   129: invokeinterface java/util/Set.iterator:()Ljava/util/Iterator;
        //   134: astore          5
        //   136: aload           5
        //   138: invokeinterface java/util/Iterator.hasNext:()Z
        //   143: ifeq            206
        //   146: aload           5
        //   148: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   153: checkcast       Ljava/util/Map$Entry;
        //   156: astore          item$iv
        //   158: aload_2         /* inventories */
        //   159: checkcast       Ljava/util/Collection;
        //   162: aload           item$iv
        //   164: astore          7
        //   166: astore          10
        //   168: aload           it
        //   170: invokeinterface java/util/Map$Entry.getValue:()Ljava/lang/Object;
        //   175: checkcast       Lnet/minecraftforge/fluids/capability/IFluidHandler;
        //   178: aload           it
        //   180: invokeinterface java/util/Map$Entry.getKey:()Ljava/lang/Object;
        //   185: checkcast       Ljava/lang/String;
        //   188: invokestatic    net/modcrafters/mclib/recipes/_magicKt.createRecipeInventory:(Lnet/minecraftforge/fluids/capability/IFluidHandler;Ljava/lang/String;)Lnet/modcrafters/mclib/inventory/implementations/FluidInventory;
        //   191: astore          11
        //   193: aload           10
        //   195: aload           11
        //   197: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   202: pop            
        //   203: goto            136
        //   206: aload_2         /* inventories */
        //   207: checkcast       Ljava/util/Collection;
        //   210: pop            
        //   211: aload_2         /* inventories */
        //   212: checkcast       Ljava/util/Collection;
        //   215: astore_3        /* $receiver$iv */
        //   216: aload_3         /* $receiver$iv */
        //   217: astore          thisCollection$iv
        //   219: aload           thisCollection$iv
        //   221: iconst_0       
        //   222: anewarray       Lnet/modcrafters/mclib/inventory/IMachineInventory;
        //   225: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   230: dup            
        //   231: ifnonnull       244
        //   234: new             Lkotlin/TypeCastException;
        //   237: dup            
        //   238: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   240: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   243: athrow         
        //   244: checkcast       [Lnet/modcrafters/mclib/inventory/IMachineInventory;
        //   247: areturn        
        //    Signature:
        //  (Ljava/util/Map<Ljava/lang/String;+Lnet/minecraftforge/items/IItemHandler;>;Ljava/util/Map<Ljava/lang/String;+Lnet/minecraftforge/fluids/capability/IFluidHandler;>;)[Lnet/modcrafters/mclib/inventory/IMachineInventory;
        //    StackMapTable: 00 05 FF 00 2A 00 06 07 00 30 07 00 30 07 00 2E 07 00 30 07 00 30 07 00 3C 00 00 FB 00 45 17 FB 00 45 FF 00 25 00 06 07 00 30 07 00 30 07 00 2E 07 00 48 07 00 48 07 00 3C 00 01 07 00 6D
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
    public static final ItemInventory createRecipeInventory(@NotNull final IItemHandler $receiver, @NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return new ItemInventory(key, $receiver);
    }
    
    @NotNull
    public static final FluidInventory createRecipeInventory(@NotNull final IFluidHandler $receiver, @NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return new FluidInventory(key, $receiver);
    }
}
