// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mods.jei;

import java.util.Collections;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IModRegistry;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIAddonPlugin implements IModPlugin
{
    public static IJeiHelpers jeiHelpers;
    public static IIngredientRegistry itemRegistry;
    public static IRecipeRegistry recipeRegistry;
    public static IIngredientHelper<ItemStack> ingredientHelper;
    public static IModRegistry modRegistry;
    public static IJeiRuntime jeiRuntime;
    
    public void registerItemSubtypes(final ISubtypeRegistry subtypeRegistry) {
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
    }
    
    public void register(final IModRegistry registry) {
        JEIAddonPlugin.jeiHelpers = registry.getJeiHelpers();
        JEIAddonPlugin.itemRegistry = registry.getIngredientRegistry();
        JEIAddonPlugin.ingredientHelper = (IIngredientHelper<ItemStack>)JEIAddonPlugin.itemRegistry.getIngredientHelper(VanillaTypes.ITEM);
        JEIAddonPlugin.modRegistry = registry;
        JEIMod.onRegistered();
    }
    
    public void onRuntimeAvailable(final IJeiRuntime iJeiRuntime) {
        JEIAddonPlugin.recipeRegistry = iJeiRuntime.getRecipeRegistry();
        JEIAddonPlugin.jeiRuntime = iJeiRuntime;
        JEIMod.applyActions();
    }
    
    public static List<ItemStack> getSubTypes(final ItemStack stack) {
        if (JEIAddonPlugin.ingredientHelper == null) {
            return Collections.singletonList(stack);
        }
        return JEIAddonPlugin.ingredientHelper.expandSubtypes((List)Collections.singletonList(stack));
    }
}
