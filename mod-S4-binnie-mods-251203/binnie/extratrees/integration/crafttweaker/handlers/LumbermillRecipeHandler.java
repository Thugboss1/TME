// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.crafttweaker.handlers;

import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.item.ItemStack;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import binnie.extratrees.machines.lumbermill.recipes.LumbermillRecipe;
import crafttweaker.api.item.IIngredient;
import binnie.extratrees.integration.crafttweaker.CraftTweakerUtil;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("mods.extratrees.Lumbermill")
public class LumbermillRecipeHandler extends GenericRecipeHandler
{
    @ZenMethod
    public static void addRecipe(final IItemStack input, final IItemStack output) {
        final ItemStack inputStack = CraftTweakerUtil.getItemStack((IIngredient)input);
        final ItemStack outputStack = CraftTweakerUtil.getItemStack((IIngredient)output);
        GenericRecipeHandler.addRecipe(new LumbermillRecipe(inputStack, outputStack), ExtraTreesRecipeManager.lumbermillManager);
    }
    
    @ZenMethod
    public static void remove(final IIngredient ingredient) {
        if (ingredient instanceof IItemStack) {
            GenericRecipeHandler.removeRecipe(CraftTweakerUtil.getItemStack(ingredient), ExtraTreesRecipeManager.lumbermillManager);
        }
    }
    
    @ZenMethod
    public static void removeInput(final IIngredient ingredient) {
        if (ingredient instanceof IItemStack) {
            GenericRecipeHandler.removeRecipeInput(CraftTweakerUtil.getItemStack(ingredient), ExtraTreesRecipeManager.lumbermillManager);
        }
    }
}
