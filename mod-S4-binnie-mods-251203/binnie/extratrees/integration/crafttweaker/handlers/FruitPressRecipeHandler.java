// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.crafttweaker.handlers;

import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import binnie.extratrees.machines.fruitpress.recipes.FruitPressRecipe;
import crafttweaker.api.item.IIngredient;
import binnie.extratrees.integration.crafttweaker.CraftTweakerUtil;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("mods.extratrees.FruitPress")
public class FruitPressRecipeHandler extends GenericRecipeHandler
{
    @ZenMethod
    public static void addRecipe(final IItemStack input, final ILiquidStack output) {
        final ItemStack inputStack = CraftTweakerUtil.getItemStack((IIngredient)input);
        final FluidStack outputStack = CraftTweakerUtil.getLiquidStack((IIngredient)output);
        GenericRecipeHandler.addRecipe(new FruitPressRecipe(inputStack, outputStack), ExtraTreesRecipeManager.fruitPressManager);
    }
    
    @ZenMethod
    public static void remove(final IIngredient ingredient) {
        if (ingredient instanceof ILiquidStack) {
            GenericRecipeHandler.removeRecipe(CraftTweakerUtil.getLiquidStack(ingredient), ExtraTreesRecipeManager.fruitPressManager);
        }
    }
    
    @ZenMethod
    public static void removeInput(final IIngredient ingredient) {
        if (ingredient instanceof IItemStack) {
            GenericRecipeHandler.removeRecipeInput(CraftTweakerUtil.getItemStack(ingredient), ExtraTreesRecipeManager.fruitPressManager);
        }
    }
}
