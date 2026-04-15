// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/OreItemIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseItemIngredient;", "oreKey", "", "amount", "", "(Ljava/lang/String;I)V", "getAmount", "()I", "itemStacks", "", "Lnet/minecraft/item/ItemStack;", "getItemStacks", "()Ljava/util/List;", "getOreKey", "()Ljava/lang/String;", "tesla-core-lib" })
public final class OreItemIngredient extends BaseItemIngredient
{
    @NotNull
    private final String oreKey;
    private final int amount;
    
    @NotNull
    @Override
    public List<ItemStack> getItemStacks() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        net/modcrafters/mclib/ingredients/implementations/OreItemIngredient.oreKey:Ljava/lang/String;
        //     4: invokestatic    net/minecraftforge/oredict/OreDictionary.getOres:(Ljava/lang/String;)Lnet/minecraft/util/NonNullList;
        //     7: dup            
        //     8: ldc             "OreDictionary.getOres(this.oreKey)"
        //    10: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    13: checkcast       Ljava/lang/Iterable;
        //    16: astore_1        /* $receiver$iv */
        //    17: aload_1         /* $receiver$iv */
        //    18: astore_2       
        //    19: new             Ljava/util/ArrayList;
        //    22: dup            
        //    23: aload_1         /* $receiver$iv */
        //    24: bipush          10
        //    26: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    29: invokespecial   java/util/ArrayList.<init>:(I)V
        //    32: checkcast       Ljava/util/Collection;
        //    35: astore_3        /* destination$iv$iv */
        //    36: aload_2         /* $receiver$iv$iv */
        //    37: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    42: astore          4
        //    44: aload           4
        //    46: invokeinterface java/util/Iterator.hasNext:()Z
        //    51: ifeq            103
        //    54: aload           4
        //    56: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    61: astore          item$iv$iv
        //    63: aload_3         /* destination$iv$iv */
        //    64: aload           item$iv$iv
        //    66: checkcast       Lnet/minecraft/item/ItemStack;
        //    69: astore          6
        //    71: astore          10
        //    73: aload           it
        //    75: dup            
        //    76: ldc             "it"
        //    78: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    81: aload_0         /* this */
        //    82: invokevirtual   net/modcrafters/mclib/ingredients/implementations/OreItemIngredient.getAmount:()I
        //    85: invokestatic    net/ndrei/teslacorelib/utils/ItemextensionsKt.copyWithSize:(Lnet/minecraft/item/ItemStack;I)Lnet/minecraft/item/ItemStack;
        //    88: astore          11
        //    90: aload           10
        //    92: aload           11
        //    94: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    99: pop            
        //   100: goto            44
        //   103: aload_3         /* destination$iv$iv */
        //   104: checkcast       Ljava/util/List;
        //   107: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lnet/minecraft/item/ItemStack;>;
        //    StackMapTable: 00 02 FF 00 2C 00 05 07 00 02 07 00 34 07 00 34 07 00 42 07 00 48 00 00 3A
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
    public final String getOreKey() {
        return this.oreKey;
    }
    
    @Override
    public int getAmount() {
        return this.amount;
    }
    
    public OreItemIngredient(@NotNull final String oreKey, final int amount) {
        Intrinsics.checkParameterIsNotNull((Object)oreKey, "oreKey");
        this.oreKey = oreKey;
        this.amount = amount;
    }
}
