// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.crafttweaker;

import java.util.Collection;
import java.util.List;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.crafting.MixerPotionHelper;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.CraftTweakerAPI;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.immersiveengineering.Mixer")
public class Mixer
{
    @ZenMethod
    public static void addRecipe(final ILiquidStack output, final ILiquidStack fluidInput, final IIngredient[] itemInputs, final int energy) {
        Object[] adds = null;
        if (itemInputs != null) {
            adds = new Object[itemInputs.length];
            for (int i = 0; i < itemInputs.length; ++i) {
                adds[i] = CraftTweakerHelper.toObject(itemInputs[i]);
            }
        }
        final MixerRecipe r = new MixerRecipe(CraftTweakerHelper.toFluidStack(output), CraftTweakerHelper.toFluidStack(fluidInput), adds, energy);
        CraftTweakerAPI.apply((IAction)new Add(r));
    }
    
    @ZenMethod
    public static void removeRecipe(final ILiquidStack output) {
        if (CraftTweakerHelper.toFluidStack(output) != null) {
            CraftTweakerAPI.apply((IAction)new RemoveFluid(CraftTweakerHelper.toFluidStack(output)));
        }
    }
    
    @ZenMethod
    public static void removeAll() {
        CraftTweakerAPI.apply((IAction)new RemoveAll());
    }
    
    private static class Add implements IAction
    {
        private final MixerRecipe recipe;
        
        public Add(final MixerRecipe recipe) {
            this.recipe = recipe;
        }
        
        public void apply() {
            MixerRecipe.recipeList.add(this.recipe);
        }
        
        public String describe() {
            return "Adding Fermenter Recipe for Fluid " + this.recipe.fluidOutput.getLocalizedName();
        }
    }
    
    private static class RemoveFluid implements IAction
    {
        private final FluidStack output;
        ArrayList<MixerRecipe> removedRecipes;
        
        public RemoveFluid(final FluidStack output) {
            this.removedRecipes = new ArrayList<MixerRecipe>();
            this.output = output;
        }
        
        public void apply() {
            final Iterator<MixerRecipe> it = MixerRecipe.recipeList.iterator();
            while (it.hasNext()) {
                final MixerRecipe r = it.next();
                if (r != null && r.fluidOutput != null && r.fluidOutput.isFluidEqual(this.output)) {
                    this.removedRecipes.add(r);
                    it.remove();
                }
            }
            if (this.output.tag != null && this.output.tag.func_74764_b("Potion")) {
                MixerPotionHelper.BLACKLIST.add(this.output.tag.func_74779_i("Potion"));
            }
        }
        
        public String describe() {
            return "Removing Mixer Recipes for Fluid " + this.output.getLocalizedName();
        }
    }
    
    private static class RemoveAll implements IAction
    {
        List<MixerRecipe> removedRecipes;
        
        public RemoveAll() {
        }
        
        public void apply() {
            this.removedRecipes = new ArrayList<MixerRecipe>(MixerRecipe.recipeList);
            MixerRecipe.recipeList.clear();
        }
        
        public String describe() {
            return "Removing all Mixer Recipes";
        }
    }
}
