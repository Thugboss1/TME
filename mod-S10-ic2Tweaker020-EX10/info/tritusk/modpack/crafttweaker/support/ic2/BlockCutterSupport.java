// 
// Decompiled by Procyon v0.6.0
// 

package info.tritusk.modpack.crafttweaker.support.ic2;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.ItemStack;
import ic2.api.recipe.Recipes;
import net.minecraft.nbt.NBTTagCompound;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ModOnly;

@ModOnly("ic2")
@ZenClass("mods.ic2.BlockCutter")
@ZenRegister
public final class BlockCutterSupport
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, @Optional final int minHardness) {
        final NBTTagCompound data = new NBTTagCompound();
        data.func_74768_a("hardness", minHardness);
        CraftTweakerActions.apply((IAction)new SimpleIC2RecipeAction(Recipes.blockcutter, IC2RecipeInputs.of(input), data, new ItemStack[] { CraftTweakerMC.getItemStack(output) }));
    }
}
