// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar;

import java.util.Iterator;
import ic2.api.recipe.MachineRecipe;
import ic2.core.util.StackUtil;
import net.minecraft.nbt.NBTTagCompound;
import ic2.api.recipe.IRecipeInput;
import ic2.core.init.MainConfig;
import net.minecraft.item.ItemStack;
import ic2.core.recipe.MachineRecipeHelper;

class MolecularTransformerRecipeManager extends MachineRecipeHelper<Input, ItemStack> implements IMolecularTransformerRecipeManager
{
    static void showError(final String message) {
        if (MainConfig.ignoreInvalidRecipes) {
            AdvancedSolarPanels.log.warn(message);
            return;
        }
        throw new RuntimeException(message);
    }
    
    public boolean addRecipe(final IRecipeInput input, final int totalEU, final ItemStack output, final boolean replace) {
        return this.addRecipe(new Input(input, totalEU), output, null, replace);
    }
    
    public boolean addRecipe(final Input input, final ItemStack output, final NBTTagCompound metadata, final boolean replace) {
        if (input == null) {
            showError("Invalid recipe input: null");
            return false;
        }
        if (StackUtil.isEmpty(output)) {
            showError("Invalid recipe output: " + StackUtil.toStringSafe(output));
            return false;
        }
        if (input.input.matches(output) && (metadata == null || !metadata.func_74764_b("ignoreSameInputOutput"))) {
            showError("The output ItemStack " + StackUtil.toStringSafe(output) + " is the same as the recipe input " + input + ".");
            return false;
        }
        for (final ItemStack is : input.input.getInputs()) {
            MachineRecipe<Input, ItemStack> recipe = (MachineRecipe<Input, ItemStack>)this.getRecipe(is);
            if (recipe != null) {
                if (!replace) {
                    return false;
                }
                do {
                    this.recipes.remove(input);
                    this.removeCachedRecipes((Object)input);
                    recipe = (MachineRecipe<Input, ItemStack>)this.getRecipe(is);
                } while (recipe != null);
            }
        }
        final MachineRecipe<Input, ItemStack> recipe2 = (MachineRecipe<Input, ItemStack>)new MachineRecipe((Object)input, (Object)output.func_77946_l(), metadata);
        this.recipes.put(input, recipe2);
        this.addToCache((MachineRecipe)recipe2);
        return true;
    }
    
    protected IRecipeInput getForInput(final Input input) {
        return input.input;
    }
    
    public int getTotalEUNeeded(final ItemStack input) {
        final Input recipe = (Input)this.getRecipe(input).getInput();
        return (recipe == null) ? -1 : recipe.totalEU;
    }
}
