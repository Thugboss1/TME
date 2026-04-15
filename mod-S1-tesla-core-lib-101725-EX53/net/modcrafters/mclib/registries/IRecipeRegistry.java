// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.registries;

import kotlin.collections.CollectionsKt;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.registries.IForgeRegistryEntry;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.ingredients.IMachineIngredient;
import java.util.List;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import net.minecraftforge.registries.IForgeRegistryModifiable;
import kotlin.Metadata;
import net.modcrafters.mclib.recipes.IMachineRecipe;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003J%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0010\u001a\u00028\u00002\b\b\u0002\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0002\u0010\u0012J#\u0010\u0013\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0015H\u0016¢\u0006\u0002\u0010\u0016J*\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00018\u00008\u00000\u00182\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J\u000e\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0016J\u0017\u0010\u001b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u00020\u00052\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0015H\u0016J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\fH\u0016J\u0010\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020$H\u0016R\u0012\u0010\u0004\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e¨\u0006'" }, d2 = { "Lnet/modcrafters/mclib/registries/IRecipeRegistry;", "T", "Lnet/modcrafters/mclib/recipes/IMachineRecipe;", "", "isRegistrationCompleted", "", "()Z", "registry", "Lnet/minecraftforge/registries/IForgeRegistryModifiable;", "getRegistry", "()Lnet/minecraftforge/registries/IForgeRegistryModifiable;", "registryName", "Lnet/minecraft/util/ResourceLocation;", "getRegistryName", "()Lnet/minecraft/util/ResourceLocation;", "addRecipe", "recipe", "suffixDuplicates", "(Lnet/modcrafters/mclib/recipes/IMachineRecipe;Z)Lnet/modcrafters/mclib/registries/IRecipeRegistry;", "findRecipe", "filter", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Lnet/modcrafters/mclib/recipes/IMachineRecipe;", "findRecipes", "", "kotlin.jvm.PlatformType", "getAllRecipes", "getRecipe", "name", "(Lnet/minecraft/util/ResourceLocation;)Lnet/modcrafters/mclib/recipes/IMachineRecipe;", "hasRecipe", "removeRecipe", "", "registration", "removeRecipeByOutput", "output", "Lnet/modcrafters/mclib/ingredients/IMachineIngredient;", "removeRecipeByPrimaryOutput", "primaryOutput", "tesla-core-lib" })
public interface IRecipeRegistry<T extends IMachineRecipe<T>>
{
    @Nullable
    IForgeRegistryModifiable<T> getRegistry();
    
    @NotNull
    ResourceLocation getRegistryName();
    
    boolean isRegistrationCompleted();
    
    @NotNull
    IRecipeRegistry<T> addRecipe(@NotNull final T p0, final boolean p1);
    
    boolean hasRecipe(@NotNull final Function1<? super T, Boolean> p0);
    
    @NotNull
    List<T> findRecipes(@NotNull final Function1<? super T, Boolean> p0);
    
    @Nullable
    T findRecipe(@NotNull final Function1<? super T, Boolean> p0);
    
    @Nullable
    T getRecipe(@NotNull final ResourceLocation p0);
    
    @NotNull
    List<T> getAllRecipes();
    
    void removeRecipe(@NotNull final ResourceLocation p0);
    
    void removeRecipeByPrimaryOutput(@NotNull final IMachineIngredient p0);
    
    void removeRecipeByOutput(@NotNull final IMachineIngredient p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        @NotNull
        public static <T extends IMachineRecipe<T>> IRecipeRegistry<T> addRecipe(final IRecipeRegistry<T> $this, @NotNull final T recipe, final boolean suffixDuplicates) {
            Intrinsics.checkParameterIsNotNull((Object)recipe, "recipe");
            final IRecipeRegistry it = $this;
            final ResourceLocation name = recipe.getRegistryName();
            if (name != null && $this.getRecipe(name) != null) {
                int index = 0;
                ResourceLocation newName;
                do {
                    ++index;
                    newName = new ResourceLocation(name.func_110624_b(), name.func_110623_a() + '_' + index);
                } while ($this.getRecipe(newName) != null);
                recipe.setRegistryName(newName);
            }
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            if (registry == null) {
                Intrinsics.throwNpe();
            }
            registry.register((IForgeRegistryEntry)recipe);
            return $this;
        }
        
        public static <T extends IMachineRecipe<T>> boolean hasRecipe(final IRecipeRegistry<T> $this, @NotNull final Function1<? super T, Boolean> filter) {
            Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            if (registry != null) {
                final List values = registry.getValues();
                if (values != null) {
                    final Iterable $receiver$iv = values;
                    if ($receiver$iv instanceof Collection && ((Collection)$receiver$iv).isEmpty()) {
                        return false;
                    }
                    for (final Object element$iv : $receiver$iv) {
                        if (filter.invoke(element$iv)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            return false;
        }
        
        @NotNull
        public static <T extends IMachineRecipe<T>> List<T> findRecipes(final IRecipeRegistry<T> $this, @NotNull final Function1<? super T, Boolean> filter) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "filter"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkParameterIsNotNull:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* $this */
            //     7: invokeinterface net/modcrafters/mclib/registries/IRecipeRegistry.getRegistry:()Lnet/minecraftforge/registries/IForgeRegistryModifiable;
            //    12: dup            
            //    13: ifnull          108
            //    16: invokeinterface net/minecraftforge/registries/IForgeRegistryModifiable.getValues:()Ljava/util/List;
            //    21: dup            
            //    22: ifnull          108
            //    25: checkcast       Ljava/lang/Iterable;
            //    28: astore_2        /* $receiver$iv */
            //    29: aload_2         /* $receiver$iv */
            //    30: astore_3       
            //    31: new             Ljava/util/ArrayList;
            //    34: dup            
            //    35: invokespecial   java/util/ArrayList.<init>:()V
            //    38: checkcast       Ljava/util/Collection;
            //    41: astore          destination$iv$iv
            //    43: aload_3         /* $receiver$iv$iv */
            //    44: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
            //    49: astore          5
            //    51: aload           5
            //    53: invokeinterface java/util/Iterator.hasNext:()Z
            //    58: ifeq            100
            //    61: aload           5
            //    63: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
            //    68: astore          element$iv$iv
            //    70: aload_1         /* filter */
            //    71: aload           element$iv$iv
            //    73: invokeinterface kotlin/jvm/functions/Function1.invoke:(Ljava/lang/Object;)Ljava/lang/Object;
            //    78: checkcast       Ljava/lang/Boolean;
            //    81: invokevirtual   java/lang/Boolean.booleanValue:()Z
            //    84: ifeq            51
            //    87: aload           destination$iv$iv
            //    89: aload           element$iv$iv
            //    91: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //    96: pop            
            //    97: goto            51
            //   100: aload           destination$iv$iv
            //   102: checkcast       Ljava/util/List;
            //   105: goto            112
            //   108: pop            
            //   109: invokestatic    kotlin/collections/CollectionsKt.emptyList:()Ljava/util/List;
            //   112: areturn        
            //    Signature:
            //  <T::Lnet/modcrafters/mclib/recipes/IMachineRecipe<TT;>;>(Lnet/modcrafters/mclib/registries/IRecipeRegistry<TT;>;Lkotlin/jvm/functions/Function1<-TT;Ljava/lang/Boolean;>;)Ljava/util/List<TT;>;
            //    StackMapTable: 00 04 FF 00 33 00 06 07 00 14 07 00 93 07 00 7E 07 00 7E 07 00 80 07 00 8A 00 00 30 FF 00 07 00 02 07 00 14 07 00 93 00 01 07 00 04 43 07 00 AD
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
            //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:662)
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
        public static <T extends IMachineRecipe<T>> T findRecipe(final IRecipeRegistry<T> $this, @NotNull final Function1<? super T, Boolean> filter) {
            Intrinsics.checkParameterIsNotNull((Object)filter, "filter");
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            if (registry != null) {
                final List values = registry.getValues();
                if (values != null) {
                    final Iterable $receiver$iv = values;
                    for (final Object element$iv : $receiver$iv) {
                        if (filter.invoke(element$iv)) {
                            final Object o = element$iv;
                            final IMachineRecipe<T> machineRecipe = (T)o;
                            return (T)machineRecipe;
                        }
                    }
                    final Object o = null;
                    return (T)o;
                }
            }
            final IMachineRecipe<T> machineRecipe = null;
            return (T)machineRecipe;
        }
        
        @Nullable
        public static <T extends IMachineRecipe<T>> T getRecipe(final IRecipeRegistry<T> $this, @NotNull final ResourceLocation name) {
            Intrinsics.checkParameterIsNotNull((Object)name, "name");
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            return (T)((registry != null) ? ((IMachineRecipe)registry.getValue(name)) : null);
        }
        
        @NotNull
        public static <T extends IMachineRecipe<T>> List<T> getAllRecipes(final IRecipeRegistry<T> $this) {
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            List list;
            if (registry == null || (list = registry.getValues()) == null) {
                list = CollectionsKt.emptyList();
            }
            return list;
        }
        
        public static <T extends IMachineRecipe<T>> void removeRecipe(final IRecipeRegistry<T> $this, @NotNull final ResourceLocation registration) {
            Intrinsics.checkParameterIsNotNull((Object)registration, "registration");
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            if (registry != null) {
                final IMachineRecipe machineRecipe = (IMachineRecipe)registry.remove(registration);
            }
        }
        
        public static <T extends IMachineRecipe<T>> void removeRecipeByPrimaryOutput(final IRecipeRegistry<T> $this, @NotNull final IMachineIngredient primaryOutput) {
            Intrinsics.checkParameterIsNotNull((Object)primaryOutput, "primaryOutput");
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            if (registry != null) {
                CollectionsKt.removeAll((Iterable)registry, (Function1)new IRecipeRegistry$removeRecipeByPrimaryOutput.IRecipeRegistry$removeRecipeByPrimaryOutput$1(primaryOutput));
            }
        }
        
        public static <T extends IMachineRecipe<T>> void removeRecipeByOutput(final IRecipeRegistry<T> $this, @NotNull final IMachineIngredient output) {
            Intrinsics.checkParameterIsNotNull((Object)output, "output");
            final net.minecraftforge.registries.IForgeRegistryModifiable<T> registry = $this.getRegistry();
            if (registry != null) {
                CollectionsKt.removeAll((Iterable)registry, (Function1)new IRecipeRegistry$removeRecipeByOutput.IRecipeRegistry$removeRecipeByOutput$1(output));
            }
        }
    }
}
