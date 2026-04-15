// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.minecraft.CraftTweakerMC;
import ic2.api.recipe.Recipes;
import net.minecraft.nbt.NBTTagCompound;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.BlastFurnace")
@ZenRegister
public final class BlastFurnaceSupport
{
    @ZenMethod
    public static void addRecipe(final IItemStack[] outputs, final IIngredient input, final int fluidCost, final int time) {
        final NBTTagCompound data = new NBTTagCompound();
        data.func_74768_a("fluid", fluidCost);
        data.func_74768_a("duration", time);
        CraftTweakerActions.apply((IAction)new SimpleIC2RecipeAction(Recipes.blastfurnace, IC2RecipeInputs.of(input), data, CraftTweakerMC.getItemStacks(outputs)));
    }
}
