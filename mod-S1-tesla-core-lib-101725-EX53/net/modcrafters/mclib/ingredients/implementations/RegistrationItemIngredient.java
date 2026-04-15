// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.ingredients.implementations;

import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import java.util.List;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.reflect.KDeclarationContainer;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import kotlin.Lazy;
import kotlin.reflect.KProperty;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\u0006\u0010\u0018\u001a\u00020\rH\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0003H\u0014R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001c" }, d2 = { "Lnet/modcrafters/mclib/ingredients/implementations/RegistrationItemIngredient;", "Lnet/modcrafters/mclib/ingredients/implementations/BaseFilterItemIngredient;", "modId", "", "pathMask", "amount", "", "meta", "(Ljava/lang/String;Ljava/lang/String;II)V", "getAmount", "()I", "itemStacks", "", "Lnet/minecraft/item/ItemStack;", "getItemStacks", "()Ljava/util/List;", "lazyItemStacks", "getLazyItemStacks", "lazyItemStacks$delegate", "Lkotlin/Lazy;", "getMeta", "getModId", "()Ljava/lang/String;", "getStringsFor", "stack", "isMatch", "", "info", "tesla-core-lib" })
public final class RegistrationItemIngredient extends BaseFilterItemIngredient
{
    static final /* synthetic */ KProperty[] $$delegatedProperties;
    private final Lazy lazyItemStacks$delegate;
    @NotNull
    private final String modId;
    private final int amount;
    private final int meta;
    
    static {
        $$delegatedProperties = new KProperty[] { (KProperty)Reflection.property1((PropertyReference1)new PropertyReference1Impl((KDeclarationContainer)Reflection.getOrCreateKotlinClass((Class)RegistrationItemIngredient.class), "lazyItemStacks", "getLazyItemStacks()Ljava/util/List;")) };
    }
    
    private final List<ItemStack> getLazyItemStacks() {
        final Lazy lazyItemStacks$delegate = this.lazyItemStacks$delegate;
        final KProperty kProperty = RegistrationItemIngredient.$$delegatedProperties[0];
        return (List)lazyItemStacks$delegate.getValue();
    }
    
    @NotNull
    @Override
    public List<String> getStringsFor(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        final Item func_77973_b = stack.func_77973_b();
        Intrinsics.checkExpressionValueIsNotNull((Object)func_77973_b, "stack.item");
        final ResourceLocation registryName = func_77973_b.getRegistryName();
        String string;
        if (registryName == null || (string = registryName.toString()) == null) {
            string = "";
        }
        return CollectionsKt.listOf((Object)string);
    }
    
    @Override
    protected boolean isMatch(@NotNull final String info) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "info"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_1         /* info */
        //     7: checkcast       Ljava/lang/CharSequence;
        //    10: bipush          58
        //    12: iconst_0       
        //    13: iconst_2       
        //    14: aconst_null    
        //    15: invokestatic    kotlin/text/StringsKt.contains$default:(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z
        //    18: ifeq            139
        //    21: aload_1         /* info */
        //    22: checkcast       Ljava/lang/CharSequence;
        //    25: bipush          58
        //    27: iconst_0       
        //    28: iconst_0       
        //    29: bipush          6
        //    31: aconst_null    
        //    32: invokestatic    kotlin/text/StringsKt.indexOf$default:(Ljava/lang/CharSequence;CIZILjava/lang/Object;)I
        //    35: istore          5
        //    37: iload           5
        //    39: istore          it
        //    41: aload_1         /* info */
        //    42: iconst_0       
        //    43: istore          7
        //    45: new             Lkotlin/ranges/IntRange;
        //    48: dup            
        //    49: iload           7
        //    51: iload           it
        //    53: iconst_1       
        //    54: isub           
        //    55: invokespecial   kotlin/ranges/IntRange.<init>:(II)V
        //    58: invokestatic    kotlin/text/StringsKt.substring:(Ljava/lang/String;Lkotlin/ranges/IntRange;)Ljava/lang/String;
        //    61: aload_1         /* info */
        //    62: astore          7
        //    64: iload           it
        //    66: iconst_1       
        //    67: iadd           
        //    68: istore          8
        //    70: astore          9
        //    72: aload           7
        //    74: iload           8
        //    76: invokevirtual   java/lang/String.substring:(I)Ljava/lang/String;
        //    79: dup            
        //    80: ldc             "(this as java.lang.String).substring(startIndex)"
        //    82: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    85: astore          10
        //    87: aload           9
        //    89: aload           10
        //    91: invokestatic    kotlin/TuplesKt.to:(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;
        //    94: astore          4
        //    96: aload           4
        //    98: invokevirtual   kotlin/Pair.component1:()Ljava/lang/Object;
        //   101: checkcast       Ljava/lang/String;
        //   104: astore_2       
        //   105: aload           4
        //   107: invokevirtual   kotlin/Pair.component2:()Ljava/lang/Object;
        //   110: checkcast       Ljava/lang/String;
        //   113: astore_3        /* path */
        //   114: aload_0         /* this */
        //   115: getfield        net/modcrafters/mclib/ingredients/implementations/RegistrationItemIngredient.modId:Ljava/lang/String;
        //   118: aload_2         /* modId */
        //   119: invokestatic    kotlin/jvm/internal/Intrinsics.areEqual:(Ljava/lang/Object;Ljava/lang/Object;)Z
        //   122: ifeq            137
        //   125: aload_0         /* this */
        //   126: aload_3         /* path */
        //   127: invokespecial   net/modcrafters/mclib/ingredients/implementations/BaseFilterItemIngredient.isMatch:(Ljava/lang/String;)Z
        //   130: ifeq            137
        //   133: iconst_1       
        //   134: goto            138
        //   137: iconst_0       
        //   138: ireturn        
        //   139: aload_0         /* this */
        //   140: aload_1         /* info */
        //   141: invokespecial   net/modcrafters/mclib/ingredients/implementations/BaseFilterItemIngredient.isMatch:(Ljava/lang/String;)Z
        //   144: ireturn        
        //    StackMapTable: 00 03 FF 00 89 00 0B 07 00 02 07 00 78 07 00 78 07 00 78 07 00 A2 01 01 07 00 78 01 07 00 78 07 00 78 00 00 40 01 FF 00 00 00 02 07 00 02 07 00 78 00 00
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
    public List<ItemStack> getItemStacks() {
        return this.getLazyItemStacks();
    }
    
    @NotNull
    public final String getModId() {
        return this.modId;
    }
    
    @Override
    public int getAmount() {
        return this.amount;
    }
    
    public final int getMeta() {
        return this.meta;
    }
    
    public RegistrationItemIngredient(@NotNull final String modId, @NotNull final String pathMask, final int amount, final int meta) {
        Intrinsics.checkParameterIsNotNull((Object)modId, "modId");
        Intrinsics.checkParameterIsNotNull((Object)pathMask, "pathMask");
        super(pathMask);
        this.modId = modId;
        this.amount = amount;
        this.meta = meta;
        this.lazyItemStacks$delegate = LazyKt.lazy((Function0)new RegistrationItemIngredient$lazyItemStacks.RegistrationItemIngredient$lazyItemStacks$2(this));
    }
}
