// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import net.minecraftforge.fluids.FluidTank;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;

public class FluidInput extends MachineInput<FluidInput>
{
    public FluidStack ingredient;
    
    public FluidInput(final FluidStack stack) {
        this.ingredient = stack;
    }
    
    public FluidInput() {
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.ingredient = FluidStack.loadFluidStackFromNBT(nbtTags.func_74775_l("input"));
    }
    
    @Override
    public FluidInput copy() {
        return new FluidInput(this.ingredient.copy());
    }
    
    @Override
    public boolean isValid() {
        return this.ingredient != null;
    }
    
    public boolean useFluid(final FluidTank fluidTank, final boolean deplete, final int scale) {
        if (fluidTank.getFluid() != null && fluidTank.getFluid().containsFluid(this.ingredient)) {
            fluidTank.drain(this.ingredient.amount * scale, deplete);
            return true;
        }
        return false;
    }
    
    @Override
    public int hashIngredients() {
        return (this.ingredient.getFluid() != null) ? this.ingredient.getFluid().hashCode() : 0;
    }
    
    @Override
    public boolean testEquality(final FluidInput other) {
        if (!this.isValid()) {
            return !other.isValid();
        }
        return this.ingredient.equals((Object)other.ingredient);
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof FluidInput;
    }
}
