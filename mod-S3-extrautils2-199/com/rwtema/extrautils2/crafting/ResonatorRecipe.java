// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import com.rwtema.extrautils2.compatibility.StackHelper;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.api.resonator.IResonatorRecipe;

public class ResonatorRecipe implements IResonatorRecipe
{
    public ItemStack input;
    public ItemStack output;
    public int energy;
    public boolean addOwnerTag;
    
    public ResonatorRecipe(final ItemStack input, final ItemStack output, final int energy, final boolean addOwnerTag) {
        this.input = input;
        this.output = output;
        this.energy = energy;
        this.addOwnerTag = addOwnerTag;
    }
    
    @Override
    public String toString() {
        return "ResonatorRecipe{input=" + this.input + ", output=" + this.output + ", energy=" + this.energy + '}';
    }
    
    @Override
    public boolean shouldProgress(final TileEntity resonator, final int frequency, final ItemStack input) {
        return true;
    }
    
    @Override
    public List<ItemStack> getInputs() {
        return (List<ItemStack>)ImmutableList.of((Object)this.input);
    }
    
    @Override
    public ItemStack getOutput() {
        return this.output;
    }
    
    @Override
    public int getNumberOfInputsToConsume(final ItemStack inputStack) {
        return StackHelper.getStacksize(this.input);
    }
    
    @Override
    public int getEnergy() {
        return this.energy;
    }
    
    @Override
    public boolean shouldAddOwnerTag() {
        return this.addOwnerTag;
    }
}
