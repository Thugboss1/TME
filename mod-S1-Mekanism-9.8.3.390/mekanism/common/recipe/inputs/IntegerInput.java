// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import net.minecraft.nbt.NBTTagCompound;

public class IntegerInput extends MachineInput<IntegerInput>
{
    public int ingredient;
    
    public IntegerInput(final int integer) {
        this.ingredient = integer;
    }
    
    public IntegerInput() {
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.ingredient = nbtTags.func_74762_e("input");
    }
    
    @Override
    public IntegerInput copy() {
        return new IntegerInput(this.ingredient);
    }
    
    @Override
    public boolean isValid() {
        return true;
    }
    
    @Override
    public int hashIngredients() {
        return this.ingredient;
    }
    
    @Override
    public boolean testEquality(final IntegerInput other) {
        return this.ingredient == other.ingredient;
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof IntegerInput;
    }
}
