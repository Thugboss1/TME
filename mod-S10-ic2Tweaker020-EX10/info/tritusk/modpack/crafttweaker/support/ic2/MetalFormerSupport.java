// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import ic2.api.recipe.Recipes;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.MetalFormer")
@ZenRegister
public final class MetalFormerSupport
{
    @ZenMethod
    public static void addCuttingRecipe(final IItemStack output, final IIngredient input) {
        CraftTweakerActions.apply((IAction)new SimpleIC2RecipeAction(Recipes.metalformerCutting, IC2RecipeInputs.of(input), null, new ItemStack[] { CraftTweakerMC.getItemStack(output) }));
    }
    
    @ZenMethod
    public static void addExtrudingRecipe(final IItemStack output, final IIngredient input) {
        CraftTweakerActions.apply((IAction)new SimpleIC2RecipeAction(Recipes.metalformerExtruding, IC2RecipeInputs.of(input), null, new ItemStack[] { CraftTweakerMC.getItemStack(output) }));
    }
    
    @ZenMethod
    public static void addRollingRecipe(final IItemStack output, final IIngredient input) {
        CraftTweakerActions.apply((IAction)new SimpleIC2RecipeAction(Recipes.metalformerRolling, IC2RecipeInputs.of(input), null, new ItemStack[] { CraftTweakerMC.getItemStack(output) }));
    }
}
