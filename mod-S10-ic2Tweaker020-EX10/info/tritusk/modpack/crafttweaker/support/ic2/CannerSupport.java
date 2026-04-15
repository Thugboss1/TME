// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import net.minecraft.nbt.NBTTagCompound;
import ic2.api.recipe.ICannerEnrichRecipeManager;
import net.minecraftforge.fluids.FluidStack;
import ic2.api.recipe.Recipes;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import ic2.api.recipe.IRecipeInput;
import crafttweaker.api.liquid.ILiquidStack;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.Canner")
@ZenRegister
public final class CannerSupport
{
    @ZenMethod
    public static void addBottleRecipe(final IItemStack output, final IIngredient container, final IIngredient filler) {
        CraftTweakerActions.apply((IAction)new BottleAction(container, filler, output));
    }
    
    @ZenMethod
    public static void addEnrichRecipe(final ILiquidStack output, final ILiquidStack input, final IIngredient additive) {
        CraftTweakerActions.apply((IAction)new EnrichAction(input, additive, output));
    }
    
    private static final class BottleAction implements IAction
    {
        private final IRecipeInput container;
        private final IRecipeInput filler;
        private final ItemStack output;
        
        BottleAction(final IIngredient container, final IIngredient filler, final IItemStack output) {
            this.container = IC2RecipeInputs.of(container);
            this.filler = IC2RecipeInputs.of(filler);
            this.output = CraftTweakerMC.getItemStack(output);
        }
        
        public void apply() {
            Recipes.cannerBottle.addRecipe(this.container, this.filler, this.output, false);
        }
        
        public String describe() {
            return null;
        }
    }
    
    private static final class EnrichAction implements IAction
    {
        private final FluidStack input;
        private final FluidStack output;
        private final IRecipeInput additive;
        
        EnrichAction(final ILiquidStack input, final IIngredient additive, final ILiquidStack output) {
            this.input = CraftTweakerMC.getLiquidStack(input);
            this.additive = IC2RecipeInputs.of(additive);
            this.output = CraftTweakerMC.getLiquidStack(output);
        }
        
        public void apply() {
            Recipes.cannerEnrich.addRecipe((Object)new ICannerEnrichRecipeManager.Input(this.input, this.additive), (Object)this.output, (NBTTagCompound)null, false);
        }
        
        public String describe() {
            return null;
        }
    }
}
