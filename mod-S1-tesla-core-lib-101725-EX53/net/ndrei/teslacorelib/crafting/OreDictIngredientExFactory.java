// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.crafting;

import java.util.Iterator;
import net.minecraft.util.NonNullList;
import kotlin.TypeCastException;
import java.util.Collection;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import kotlin.text.StringsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.item.ItemStack;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.crafting.Ingredient;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.common.crafting.JsonContext;
import kotlin.Metadata;
import net.minecraftforge.common.crafting.IIngredientFactory;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\n" }, d2 = { "Lnet/ndrei/teslacorelib/crafting/OreDictIngredientExFactory;", "Lnet/minecraftforge/common/crafting/IIngredientFactory;", "()V", "parse", "Lnet/minecraft/item/crafting/Ingredient;", "context", "Lnet/minecraftforge/common/crafting/JsonContext;", "json", "Lcom/google/gson/JsonObject;", "Companion", "tesla-core-lib" })
public final class OreDictIngredientExFactory implements IIngredientFactory
{
    public static final Companion Companion;
    
    @NotNull
    public Ingredient parse(@Nullable final JsonContext context, @Nullable final JsonObject json) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "ore"
        //     3: ldc             ""
        //     5: invokestatic    net/minecraft/util/JsonUtils.func_151219_a:(Lcom/google/gson/JsonObject;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //     8: dup            
        //     9: ldc             "JsonUtils.getString(json, \"ore\", \"\")"
        //    11: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //    14: checkcast       Ljava/lang/CharSequence;
        //    17: iconst_1       
        //    18: newarray        C
        //    20: dup            
        //    21: iconst_0       
        //    22: bipush          44
        //    24: castore        
        //    25: iconst_0       
        //    26: iconst_0       
        //    27: bipush          6
        //    29: aconst_null    
        //    30: invokestatic    kotlin/text/StringsKt.split$default:(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;
        //    33: checkcast       Ljava/lang/Iterable;
        //    36: astore          4
        //    38: nop            
        //    39: aload           $receiver$iv
        //    41: astore          5
        //    43: new             Ljava/util/ArrayList;
        //    46: dup            
        //    47: invokespecial   java/util/ArrayList.<init>:()V
        //    50: checkcast       Ljava/util/Collection;
        //    53: astore          destination$iv$iv
        //    55: aload           $receiver$iv$iv
        //    57: astore          $receiver$iv$iv$iv
        //    59: aload           $receiver$iv$iv$iv
        //    61: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    66: astore          8
        //    68: aload           8
        //    70: invokeinterface java/util/Iterator.hasNext:()Z
        //    75: ifeq            179
        //    78: aload           8
        //    80: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    85: astore          element$iv$iv$iv
        //    87: aload           element$iv$iv$iv
        //    89: astore          element$iv$iv
        //    91: aload           element$iv$iv
        //    93: checkcast       Ljava/lang/String;
        //    96: astore          it
        //    98: aload           it
        //   100: astore          12
        //   102: aload           12
        //   104: dup            
        //   105: ifnonnull       118
        //   108: new             Lkotlin/TypeCastException;
        //   111: dup            
        //   112: ldc             "null cannot be cast to non-null type kotlin.CharSequence"
        //   114: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   117: athrow         
        //   118: checkcast       Ljava/lang/CharSequence;
        //   121: invokestatic    kotlin/text/StringsKt.trim:(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
        //   124: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   127: astore          12
        //   129: aload           12
        //   131: astore          it
        //   133: aload           it
        //   135: checkcast       Ljava/lang/CharSequence;
        //   138: invokestatic    kotlin/text/StringsKt.isBlank:(Ljava/lang/CharSequence;)Z
        //   141: ifeq            148
        //   144: aconst_null    
        //   145: goto            150
        //   148: aload           it
        //   150: nop            
        //   151: dup            
        //   152: ifnull          174
        //   155: astore          16
        //   157: aload           16
        //   159: astore          it$iv$iv
        //   161: aload           destination$iv$iv
        //   163: aload           it$iv$iv
        //   165: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   170: pop            
        //   171: goto            175
        //   174: pop            
        //   175: nop            
        //   176: goto            68
        //   179: nop            
        //   180: aload           destination$iv$iv
        //   182: checkcast       Ljava/util/List;
        //   185: checkcast       Ljava/util/Collection;
        //   188: astore          4
        //   190: nop            
        //   191: aload           $receiver$iv
        //   193: astore          thisCollection$iv
        //   195: aload           thisCollection$iv
        //   197: iconst_0       
        //   198: anewarray       Ljava/lang/String;
        //   201: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
        //   206: dup            
        //   207: ifnonnull       220
        //   210: new             Lkotlin/TypeCastException;
        //   213: dup            
        //   214: ldc             "null cannot be cast to non-null type kotlin.Array<T>"
        //   216: invokespecial   kotlin/TypeCastException.<init>:(Ljava/lang/String;)V
        //   219: athrow         
        //   220: checkcast       [Ljava/lang/String;
        //   223: astore_3        /* oreNames */
        //   224: aload_3         /* oreNames */
        //   225: astore          4
        //   227: aload           4
        //   229: astore          5
        //   231: aload           5
        //   233: arraylength    
        //   234: ifne            241
        //   237: iconst_1       
        //   238: goto            242
        //   241: iconst_0       
        //   242: ifne            249
        //   245: iconst_1       
        //   246: goto            250
        //   249: iconst_0       
        //   250: ifeq            288
        //   253: getstatic       net/ndrei/teslacorelib/crafting/OreDictIngredientExFactory.Companion:Lnet/ndrei/teslacorelib/crafting/OreDictIngredientExFactory$Companion;
        //   256: aload_3         /* oreNames */
        //   257: dup            
        //   258: arraylength    
        //   259: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   262: checkcast       [Ljava/lang/String;
        //   265: invokevirtual   net/ndrei/teslacorelib/crafting/OreDictIngredientExFactory$Companion.getMatchingStacks:([Ljava/lang/String;)[Lnet/minecraft/item/ItemStack;
        //   268: dup            
        //   269: arraylength    
        //   270: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
        //   273: checkcast       [Lnet/minecraft/item/ItemStack;
        //   276: invokestatic    net/minecraft/item/crafting/Ingredient.func_193369_a:([Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/crafting/Ingredient;
        //   279: dup            
        //   280: ldc             "Ingredient.fromStacks(*g\u2026atchingStacks(*oreNames))"
        //   282: invokestatic    kotlin/jvm/internal/Intrinsics.checkExpressionValueIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
        //   285: goto            301
        //   288: new             Lcom/google/gson/JsonSyntaxException;
        //   291: dup            
        //   292: ldc             "No ore names found."
        //   294: invokespecial   com/google/gson/JsonSyntaxException.<init>:(Ljava/lang/String;)V
        //   297: checkcast       Ljava/lang/Throwable;
        //   300: athrow         
        //   301: areturn        
        //    StackMapTable: 00 0E FF 00 44 00 09 07 00 02 07 00 4C 07 00 4E 00 07 00 3F 07 00 3F 07 00 46 07 00 3F 07 00 50 00 00 FF 00 31 00 0D 07 00 02 07 00 4C 07 00 4E 00 07 00 3F 07 00 3F 07 00 46 07 00 3F 07 00 50 07 00 04 07 00 04 07 00 5A 07 00 5A 00 01 07 00 5A FC 00 1D 07 00 5A 41 07 00 5A 57 07 00 5A 00 FF 00 03 00 09 07 00 02 07 00 4C 07 00 4E 00 07 00 3F 07 00 3F 07 00 46 07 00 3F 07 00 50 00 00 FF 00 28 00 09 07 00 02 07 00 4C 07 00 4E 00 07 00 46 07 00 46 07 00 46 07 00 3F 07 00 50 00 01 07 00 7B FF 00 14 00 09 07 00 02 07 00 4C 07 00 4E 07 00 7D 07 00 7D 07 00 7D 07 00 46 07 00 3F 07 00 50 00 00 40 01 06 40 01 25 4C 07 00 8D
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
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0004\"\u00020\u0007¢\u0006\u0002\u0010\b¨\u0006\t" }, d2 = { "Lnet/ndrei/teslacorelib/crafting/OreDictIngredientExFactory$Companion;", "", "()V", "getMatchingStacks", "", "Lnet/minecraft/item/ItemStack;", "oreNames", "", "([Ljava/lang/String;)[Lnet/minecraft/item/ItemStack;", "tesla-core-lib" })
    public static final class Companion
    {
        @NotNull
        public final ItemStack[] getMatchingStacks(@NotNull final String... oreNames) {
            Intrinsics.checkParameterIsNotNull((Object)oreNames, "oreNames");
            final List ingredients = new ArrayList();
            for (final String it : oreNames) {
                final Object element$iv = it;
                boolean added = false;
                if (StringsKt.contains$default((CharSequence)it, ':', false, 2, (Object)null)) {
                    final List parts = StringsKt.split$default((CharSequence)it, new char[] { ':' }, false, 0, 6, (Object)null);
                    int n;
                    if (parts.size() > 2) {
                        final Integer intOrNull = StringsKt.toIntOrNull((String)parts.get(2));
                        n = ((intOrNull != null) ? intOrNull : 0);
                    }
                    else {
                        n = 0;
                    }
                    final int meta = n;
                    final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation((String)parts.get(0), (String)parts.get(1)));
                    if (item != null) {
                        ingredients.add(new ItemStack(item, 1, meta));
                        added = true;
                    }
                }
                if (!added) {
                    final NonNullList ores = OreDictionary.getOres(it);
                    if (ores != null) {
                        final Iterable $receiver$iv2 = (Iterable)ores;
                        for (final Object element$iv2 : $receiver$iv2) {
                            final ItemStack it2 = (ItemStack)element$iv2;
                            final List list = ingredients;
                            final ItemStack itemStack = it2;
                            Intrinsics.checkExpressionValueIsNotNull((Object)itemStack, "it");
                            list.add(itemStack);
                        }
                    }
                }
            }
            final Collection thisCollection$iv;
            final Collection $receiver$iv3 = thisCollection$iv = ingredients;
            final ItemStack[] array = thisCollection$iv.toArray(new ItemStack[0]);
            if (array == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            return array;
        }
        
        private Companion() {
        }
    }
}
