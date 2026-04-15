// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import net.minecraft.block.Block;
import net.minecraftforge.oredict.OreDictionary;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.Item;
import java.util.List;
import net.minecraftforge.registries.IForgeRegistry;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraftforge.registries.IForgeRegistryEntry;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B6\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012'\u0010\u0006\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0002\u0010\fJ\u0014\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u0012*\u0004\u0018\u00010\u00110\u00110\u0010J\u0019\u0010\u0013\u001a\u00028\u00002\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR/\u0010\u0006\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00000\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00028\u00000\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015" }, d2 = { "Lnet/ndrei/teslacorelib/MaterialInfo;", "T", "Lnet/minecraftforge/registries/IForgeRegistryEntry;", "", "oreDictName", "", "registerCallback", "Lkotlin/Function1;", "Lnet/minecraftforge/registries/IForgeRegistry;", "Lkotlin/ParameterName;", "name", "registry", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getOreDictName", "()Ljava/lang/String;", "getItems", "", "Lnet/minecraft/item/Item;", "kotlin.jvm.PlatformType", "registerItem", "(Lnet/minecraftforge/registries/IForgeRegistry;)Lnet/minecraftforge/registries/IForgeRegistryEntry;", "tesla-core-lib" })
public final class MaterialInfo<T extends IForgeRegistryEntry<T>>
{
    @NotNull
    private final String oreDictName;
    private final Function1<IForgeRegistry<T>, T> registerCallback;
    
    @NotNull
    public final List<Item> getItems() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/ndrei/teslacorelib/MaterialInfo.oreDictName:Ljava/lang/String;
        //     4: invokestatic    net/minecraftforge/oredict/OreDictionary.getOres:(Ljava/lang/String;)Lnet/minecraft/util/NonNullList;
        //     7: dup            
        //     8: ldc             "OreDictionary.getOres(this.oreDictName)"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_1       
        //    17: nop            
        //    18: aload_1         /* $receiver$iv */
        //    19: astore_2       
        //    20: new             Ljava/util/ArrayList;
        //    23: dup            
        //    24: aload_1         /* $receiver$iv */
        //    25: bipush          10
        //    27: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    30: invokespecial   java/util/ArrayList.<init>:(I)V
        //    33: checkcast       Ljava/util/Collection;
        //    36: astore_3        /* destination$iv$iv */
        //    37: aload_2         /* $receiver$iv$iv */
        //    38: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    43: astore          4
        //    45: aload           4
        //    47: invokeinterface java/util/Iterator.hasNext:()Z
        //    52: ifeq            100
        //    55: aload           4
        //    57: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    62: astore          item$iv$iv
        //    64: aload_3         /* destination$iv$iv */
        //    65: aload           item$iv$iv
        //    67: checkcast       Lnet/minecraft/item/ItemStack;
        //    70: astore          6
        //    72: astore          10
        //    74: aload           it
        //    76: dup            
        //    77: ldc             "it"
        //    79: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    82: invokevirtual   net/minecraft/item/ItemStack.func_77973_b:()Lnet/minecraft/item/Item;
        //    85: astore          11
        //    87: aload           10
        //    89: aload           11
        //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    96: pop            
        //    97: goto            45
        //   100: aload_3         /* destination$iv$iv */
        //   101: checkcast       Ljava/util/List;
        //   104: checkcast       Ljava/lang/Iterable;
        //   107: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //   110: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lnet/minecraft/item/Item;>;
        //    StackMapTable: 00 02 FF 00 2D 00 05 07 00 02 07 00 3C 07 00 3C 07 00 4A 07 00 50 00 00 36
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
    public final T registerItem(@NotNull final IForgeRegistry<T> registry) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        final IForgeRegistryEntry forgeRegistryEntry;
        final IForgeRegistryEntry item = forgeRegistryEntry = (IForgeRegistryEntry)this.registerCallback.invoke((Object)registry);
        if (forgeRegistryEntry instanceof Item) {
            OreDictionary.registerOre(this.oreDictName, (Item)item);
        }
        else if (forgeRegistryEntry instanceof Block) {
            OreDictionary.registerOre(this.oreDictName, (Block)item);
        }
        else {
            TeslaCoreLib.INSTANCE.getLogger().warn("Don't know how to register '" + item + "' in ore dictionary.");
        }
        return (T)item;
    }
    
    @NotNull
    public final String getOreDictName() {
        return this.oreDictName;
    }
    
    public MaterialInfo(@NotNull final String oreDictName, @NotNull final Function1<? super IForgeRegistry<T>, ? extends T> registerCallback) {
        Intrinsics.checkParameterIsNotNull((Object)oreDictName, "oreDictName");
        Intrinsics.checkParameterIsNotNull((Object)registerCallback, "registerCallback");
        this.oreDictName = oreDictName;
        this.registerCallback = (Function1<IForgeRegistry<T>, T>)registerCallback;
    }
}
