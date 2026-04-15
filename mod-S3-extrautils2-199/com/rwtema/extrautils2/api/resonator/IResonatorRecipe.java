// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.resonator;

import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import java.util.List;

public interface IResonatorRecipe
{
    List<ItemStack> getInputs();
    
    ItemStack getOutput();
    
    int getEnergy();
    
    default ItemStack getOutput(final ItemStack input) {
        return this.getOutput();
    }
    
    default boolean matches(final ItemStack input) {
        for (final ItemStack target : this.getInputs()) {
            if (OreDictionary.itemMatches(target, input, false)) {
                return true;
            }
        }
        return false;
    }
    
    default int getNumberOfInputsToConsume(final ItemStack input) {
        return 1;
    }
    
    default int getEnergy(final ItemStack input) {
        return this.getEnergy();
    }
    
    default boolean shouldAddOwnerTag() {
        return false;
    }
    
    default boolean shouldProgress(final TileEntity resonator, final int frequency, final ItemStack input) {
        return true;
    }
    
    default String getRequirementText() {
        return "";
    }
}
