// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.annotations;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.jvm.functions.Function3;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.Loader;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.registries.IForgeRegistry;
import kotlin.Metadata;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;

@Deprecated(message = "One should really use JSON resources for recipes.", replaceWith = @ReplaceWith(imports = {}, expression = "A JSON File!"), level = DeprecationLevel.WARNING)
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\bH\u0007¨\u0006\n" }, d2 = { "Lnet/ndrei/teslacorelib/annotations/AutoRegisterRecipesHandler;", "Lnet/ndrei/teslacorelib/annotations/BaseAnnotationHandler;", "", "()V", "registerRecipe", "Lnet/minecraft/util/ResourceLocation;", "registry", "Lnet/minecraftforge/registries/IForgeRegistry;", "Lnet/minecraft/item/crafting/IRecipe;", "recipe", "tesla-core-lib" })
public final class AutoRegisterRecipesHandler extends BaseAnnotationHandler<Object>
{
    public static final AutoRegisterRecipesHandler INSTANCE;
    
    @Deprecated(message = "One should really use JSON resources for recipes.", replaceWith = @ReplaceWith(imports = {}, expression = "A JSON File!"), level = DeprecationLevel.WARNING)
    @NotNull
    @java.lang.Deprecated
    public final ResourceLocation registerRecipe(@NotNull final IForgeRegistry<IRecipe> registry, @NotNull final IRecipe recipe) {
        Intrinsics.checkParameterIsNotNull((Object)registry, "registry");
        Intrinsics.checkParameterIsNotNull((Object)recipe, "recipe");
        if (recipe.getRegistryName() == null) {
            final ItemStack output = recipe.func_77571_b();
            final ModContainer activeModContainer;
            final ModContainer activeContainer = activeModContainer = Loader.instance().activeModContainer();
            final String s = (activeModContainer != null) ? activeModContainer.getModId() : null;
            final ItemStack itemStack = output;
            Intrinsics.checkExpressionValueIsNotNull((Object)itemStack, "output");
            final Item func_77973_b = itemStack.func_77973_b();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_77973_b, "output.item");
            final ResourceLocation registryName = func_77973_b.getRegistryName();
            ResourceLocation recipeLoc;
            final ResourceLocation baseLoc = recipeLoc = new ResourceLocation(s, (registryName != null) ? registryName.func_110623_a() : null);
            ModContainer modContainer;
            for (int index = 0; registry.containsKey(recipeLoc); recipeLoc = new ResourceLocation((modContainer != null) ? modContainer.getModId() : null, baseLoc.func_110623_a() + '_' + ++index)) {
                modContainer = activeContainer;
            }
            recipe.setRegistryName(recipeLoc);
        }
        registry.register((IForgeRegistryEntry)recipe);
        final ResourceLocation registryName2 = recipe.getRegistryName();
        if (registryName2 == null) {
            Intrinsics.throwNpe();
        }
        return registryName2;
    }
    
    private AutoRegisterRecipesHandler() {
        super((Function3)AutoRegisterRecipesHandler$1.INSTANCE, new KClass[] { Reflection.getOrCreateKotlinClass((Class)AutoRegisterItem.class), Reflection.getOrCreateKotlinClass((Class)AutoRegisterBlock.class) });
    }
    
    static {
        INSTANCE = new AutoRegisterRecipesHandler();
    }
}
