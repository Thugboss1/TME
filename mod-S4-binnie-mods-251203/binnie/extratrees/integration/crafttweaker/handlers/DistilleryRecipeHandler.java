// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.crafttweaker.handlers;

import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import binnie.extratrees.machines.distillery.recipes.DistilleryRecipe;
import crafttweaker.api.item.IIngredient;
import binnie.extratrees.integration.crafttweaker.CraftTweakerUtil;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("mods.extratrees.Distillery")
public class DistilleryRecipeHandler extends GenericRecipeHandler
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack input, final ILiquidStack output, final int level) {
        final FluidStack inputStack = CraftTweakerUtil.getLiquidStack((IIngredient)input);
        final FluidStack outputStack = CraftTweakerUtil.getLiquidStack((IIngredient)output);
        GenericRecipeHandler.addRecipe(new DistilleryRecipe(inputStack, outputStack, level), ExtraTreesRecipeManager.distilleryManager);
    }
    
    @ZenMethod
    public static void remove(final IIngredient ingredient) {
        GenericRecipeHandler.removeRecipe(CraftTweakerUtil.getLiquidStack(ingredient), ExtraTreesRecipeManager.distilleryManager);
    }
    
    @ZenMethod
    public static void removeInput(final IIngredient ingredient) {
        GenericRecipeHandler.removeRecipeInput(CraftTweakerUtil.getLiquidStack(ingredient), ExtraTreesRecipeManager.distilleryManager);
    }
}
