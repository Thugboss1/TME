// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import mekanism.api.gas.GasTank;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.gas.GasStack;

public class GasInput extends MachineInput<GasInput>
{
    public GasStack ingredient;
    
    public GasInput(final GasStack stack) {
        this.ingredient = stack;
    }
    
    public GasInput() {
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.ingredient = GasStack.readFromNBT(nbtTags.func_74775_l("input"));
    }
    
    @Override
    public GasInput copy() {
        return new GasInput(this.ingredient.copy());
    }
    
    @Override
    public boolean isValid() {
        return this.ingredient != null;
    }
    
    public boolean useGas(final GasTank gasTank, final boolean deplete, final int scale) {
        if (gasTank.getGasType() == this.ingredient.getGas() && gasTank.getStored() >= this.ingredient.amount * scale) {
            gasTank.draw(this.ingredient.amount * scale, deplete);
            return true;
        }
        return false;
    }
    
    @Override
    public int hashIngredients() {
        return this.ingredient.hashCode();
    }
    
    @Override
    public boolean testEquality(final GasInput other) {
        if (!this.isValid()) {
            return !other.isValid();
        }
        return other.ingredient.hashCode() == this.ingredient.hashCode();
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof GasInput;
    }
}
