// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.config;

import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import com.google.gson.JsonElement;
import kotlin.collections.CollectionsKt;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import org.jetbrains.annotations.Nullable;
import net.minecraft.util.JsonUtils;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.NotNull;
import com.google.gson.JsonObject;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 2, d1 = { "\u00002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u001e\u0010\b\u001a\u0004\u0018\u00010\u0002*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\f\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b\u001a\u0014\u0010\t\u001a\u0004\u0018\u00010\n*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004\u001a\f\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u000b\u001a\u0014\u0010\f\u001a\u0004\u0018\u00010\r*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004\u001a\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f*\u00020\u000b\u001a\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f*\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0010" }, d2 = { "getLong", "", "Lcom/google/gson/JsonElement;", "memberName", "", "fallback", "throwError", "", "getMember", "readFluidStack", "Lnet/minecraftforge/fluids/FluidStack;", "Lcom/google/gson/JsonObject;", "readItemStack", "Lnet/minecraft/item/ItemStack;", "readItemStacks", "", "tesla-core-lib" })
public final class ConfigutilsKt
{
    @Nullable
    public static final FluidStack readFluidStack(@NotNull final JsonObject $receiver, @NotNull final String memberName) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)memberName, "memberName");
        FluidStack fluidStack;
        if ($receiver.has(memberName)) {
            final JsonObject func_152754_s = JsonUtils.func_152754_s($receiver, memberName);
            fluidStack = ((func_152754_s != null) ? readFluidStack(func_152754_s) : null);
        }
        else {
            fluidStack = null;
        }
        return fluidStack;
    }
    
    @Nullable
    public static final FluidStack readFluidStack(@NotNull final JsonObject $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        final String it = JsonUtils.func_151219_a($receiver, "name", "");
        final Fluid fluid2 = FluidRegistry.getFluid(it);
        if (fluid2 != null) {
            final Fluid fluid = fluid2;
            final int amount = JsonUtils.func_151208_a($receiver, "quantity", 0);
            return (amount <= 0) ? null : new FluidStack(fluid, amount);
        }
        return null;
    }
    
    @NotNull
    public static final List<ItemStack> readItemStacks(@NotNull final JsonObject $receiver, @NotNull final String memberName) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)memberName, "memberName");
        List<ItemStack> list;
        if ($receiver.has(memberName)) {
            final JsonObject func_152754_s = JsonUtils.func_152754_s($receiver, memberName);
            Intrinsics.checkExpressionValueIsNotNull((Object)func_152754_s, "JsonUtils.getJsonObject(this, memberName)");
            list = readItemStacks(func_152754_s);
        }
        else {
            list = CollectionsKt.emptyList();
        }
        return list;
    }
    
    @NotNull
    public static final List<ItemStack> readItemStacks(@NotNull final JsonObject $receiver) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "$receiver"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* $receiver */
        //     7: ldc             "name"
        //     9: ldc             ""
        //    11: invokestatic    net/minecraft/util/JsonUtils.func_151219_a:(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //    14: astore_2       
        //    15: aload_2        
        //    16: astore_3        /* it */
        //    17: aload_3         /* it */
        //    18: checkcast       Ljava/lang/CharSequence;
        //    21: astore          4
        //    23: aload           4
        //    25: ifnull          38
        //    28: aload           4
        //    30: invokeinterface java/lang/CharSequence.length:()I
        //    35: ifne            42
        //    38: iconst_1       
        //    39: goto            43
        //    42: iconst_0       
        //    43: ifeq            50
        //    46: aconst_null    
        //    47: goto            58
        //    50: new             Lnet/minecraft/util/ResourceLocation;
        //    53: dup            
        //    54: aload_3         /* it */
        //    55: invokespecial   net/minecraft/util/ResourceLocation.<init>:(Ljava/lang/String;)V
        //    58: astore          registryName
        //    60: aload           registryName
        //    62: ifnull          90
        //    65: getstatic       net/minecraft/item/Item.field_150901_e:Lnet/minecraft/util/registry/RegistryNamespaced;
        //    68: aload           registryName
        //    70: invokevirtual   net/minecraft/util/registry/RegistryNamespaced.func_148741_d:(Ljava/lang/Object;)Z
        //    73: ifeq            90
        //    76: getstatic       net/minecraft/item/Item.field_150901_e:Lnet/minecraft/util/registry/RegistryNamespaced;
        //    79: aload           registryName
        //    81: invokevirtual   net/minecraft/util/registry/RegistryNamespaced.func_82594_a:(Ljava/lang/Object;)Ljava/lang/Object;
        //    84: checkcast       Lnet/minecraft/item/Item;
        //    87: goto            91
        //    90: aconst_null    
        //    91: nop            
        //    92: nop            
        //    93: astore_1        /* item */
        //    94: aload_1         /* item */
        //    95: ifnull          128
        //    98: aload_0         /* $receiver */
        //    99: ldc             "meta"
        //   101: iconst_0       
        //   102: invokestatic    net/minecraft/util/JsonUtils.func_151208_a:(Lcom/google/gson/JsonObject;Ljava/lang/String;I)I
        //   105: istore_2        /* meta */
        //   106: aload_0         /* $receiver */
        //   107: ldc             "quantity"
        //   109: iconst_1       
        //   110: invokestatic    net/minecraft/util/JsonUtils.func_151208_a:(Lcom/google/gson/JsonObject;Ljava/lang/String;I)I
        //   113: istore_3        /* amount */
        //   114: new             Lnet/minecraft/item/ItemStack;
        //   117: dup            
        //   118: aload_1         /* item */
        //   119: iload_3         /* amount */
        //   120: iload_2         /* meta */
        //   121: invokespecial   net/minecraft/item/ItemStack.<init>:(Lnet/minecraft/item/Item;II)V
        //   124: invokestatic    kotlin/collections/CollectionsKt.listOf:(Ljava/lang/Object;)Ljava/util/List;
        //   127: areturn        
        //   128: aload_0         /* $receiver */
        //   129: ldc             "ore"
        //   131: ldc             ""
        //   133: invokestatic    net/minecraft/util/JsonUtils.func_151219_a:(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   136: astore_2        /* ore */
        //   137: aload_2         /* ore */
        //   138: checkcast       Ljava/lang/CharSequence;
        //   141: astore_3       
        //   142: aload_3        
        //   143: ifnull          155
        //   146: aload_3        
        //   147: invokeinterface java/lang/CharSequence.length:()I
        //   152: ifne            159
        //   155: iconst_1       
        //   156: goto            160
        //   159: iconst_0       
        //   160: ifne            282
        //   163: aload_0         /* $receiver */
        //   164: ldc             "quantity"
        //   166: iconst_1       
        //   167: invokestatic    net/minecraft/util/JsonUtils.func_151208_a:(Lcom/google/gson/JsonObject;Ljava/lang/String;I)I
        //   170: istore_3        /* amount */
        //   171: aload_2         /* ore */
        //   172: invokestatic    net/minecraftforge/oredict/OreDictionary.getOres:(Ljava/lang/String;)Lnet/minecraft/util/NonNullList;
        //   175: dup            
        //   176: ldc             "OreDictionary.getOres(ore)"
        //   178: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   181: checkcast       Ljava/lang/Iterable;
        //   184: astore          4
        //   186: nop            
        //   187: aload           $receiver$iv
        //   189: astore          5
        //   191: new             Ljava/util/ArrayList;
        //   194: dup            
        //   195: aload           $receiver$iv
        //   197: bipush          10
        //   199: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   202: invokespecial   java/util/ArrayList.<init>:(I)V
        //   205: checkcast       Ljava/util/Collection;
        //   208: astore          destination$iv$iv
        //   210: aload           $receiver$iv$iv
        //   212: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   217: astore          7
        //   219: aload           7
        //   221: invokeinterface java/util/Iterator.hasNext:()Z
        //   226: ifeq            276
        //   229: aload           7
        //   231: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   236: astore          item$iv$iv
        //   238: aload           destination$iv$iv
        //   240: aload           item$iv$iv
        //   242: checkcast       Lnet/minecraft/item/ItemStack;
        //   245: astore          9
        //   247: astore          13
        //   249: aload           it
        //   251: dup            
        //   252: ldc             "it"
        //   254: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   257: iload_3         /* amount */
        //   258: invokestatic    net/ndrei/teslacorelib/utils/ItemextensionsKt.copyWithSize:(Lnet/minecraft/item/ItemStack;I)Lnet/minecraft/item/ItemStack;
        //   261: astore          14
        //   263: aload           13
        //   265: aload           14
        //   267: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   272: pop            
        //   273: goto            219
        //   276: aload           destination$iv$iv
        //   278: checkcast       Ljava/util/List;
        //   281: areturn        
        //   282: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
        //   285: areturn        
        //    Signature:
        //  (Lcom/google/gson/JsonObject;)Ljava/util/List<Lnet/minecraft/item/ItemStack;>;
        //    StackMapTable: 00 0E FF 00 26 00 05 07 00 2C 00 07 00 4B 07 00 4B 07 00 70 00 00 03 40 01 06 47 07 00 76 FC 00 1F 07 00 76 40 07 00 7B FF 00 24 00 06 07 00 2C 07 00 7B 07 00 4B 07 00 4B 07 00 70 07 00 76 00 00 FF 00 1A 00 06 07 00 2C 07 00 7B 07 00 4B 07 00 70 07 00 70 07 00 76 00 00 03 40 01 FF 00 3A 00 08 07 00 2C 07 00 7B 07 00 4B 01 07 00 A0 07 00 A0 07 00 AB 07 00 B1 00 00 38 FF 00 05 00 06 07 00 2C 07 00 7B 07 00 4B 07 00 70 07 00 70 07 00 76 00 00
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
    
    @Nullable
    public static final ItemStack readItemStack(@NotNull final JsonObject $receiver, @NotNull final String memberName) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)memberName, "memberName");
        return (ItemStack)CollectionsKt.firstOrNull((List)readItemStacks($receiver, memberName));
    }
    
    @Nullable
    public static final ItemStack readItemStack(@NotNull final JsonObject $receiver) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        return (ItemStack)CollectionsKt.firstOrNull((List)readItemStacks($receiver));
    }
    
    @Nullable
    public static final JsonElement getMember(@NotNull final JsonElement $receiver, @NotNull final String memberName, final boolean throwError) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)memberName, "memberName");
        JsonElement value;
        if ($receiver instanceof JsonObject && ((JsonObject)$receiver).has(memberName)) {
            value = ((JsonObject)$receiver).get(memberName);
        }
        else if ($receiver.isJsonPrimitive()) {
            value = $receiver;
        }
        else {
            if (throwError) {
                throw (Throwable)new JsonSyntaxException("Missing " + memberName + '.');
            }
            value = null;
        }
        return value;
    }
    
    public static final long getLong(@NotNull final JsonElement $receiver, @NotNull final String memberName, final long fallback, final boolean throwError) {
        Intrinsics.checkParameterIsNotNull((Object)$receiver, "$receiver");
        Intrinsics.checkParameterIsNotNull((Object)memberName, "memberName");
        final JsonElement member2;
        final JsonElement member = member2 = getMember($receiver, memberName, throwError);
        if (member2 != null) {
            if (member2.isJsonPrimitive()) {
                final JsonPrimitive asJsonPrimitive = member.getAsJsonPrimitive();
                Intrinsics.checkExpressionValueIsNotNull((Object)asJsonPrimitive, "member.asJsonPrimitive");
                return asJsonPrimitive.getAsLong();
            }
        }
        if (throwError) {
            throw (Throwable)new JsonSyntaxException("Missing " + memberName + ", expected to find a Long.");
        }
        return fallback;
    }
}
