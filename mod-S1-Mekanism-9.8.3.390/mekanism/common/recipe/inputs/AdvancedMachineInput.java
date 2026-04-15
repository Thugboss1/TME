// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import mekanism.api.gas.GasTank;
import mekanism.common.util.StackUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.gas.Gas;
import net.minecraft.item.ItemStack;

public class AdvancedMachineInput extends MachineInput<AdvancedMachineInput> implements IWildInput<AdvancedMachineInput>
{
    public ItemStack itemStack;
    public Gas gasType;
    
    public AdvancedMachineInput(final ItemStack item, final Gas gas) {
        this.itemStack = ItemStack.field_190927_a;
        this.itemStack = item;
        this.gasType = gas;
    }
    
    public AdvancedMachineInput() {
        this.itemStack = ItemStack.field_190927_a;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.itemStack = new ItemStack(nbtTags.func_74775_l("input"));
        this.gasType = Gas.readFromNBT(nbtTags.func_74775_l("gasType"));
    }
    
    @Override
    public AdvancedMachineInput copy() {
        return new AdvancedMachineInput(this.itemStack.func_77946_l(), this.gasType);
    }
    
    @Override
    public boolean isValid() {
        return !this.itemStack.func_190926_b() && this.gasType != null;
    }
    
    public boolean useItem(final NonNullList<ItemStack> inventory, final int index, final boolean deplete) {
        if (MachineInput.inputContains((ItemStack)inventory.get(index), this.itemStack)) {
            if (deplete) {
                inventory.set(index, (Object)StackUtils.subtract((ItemStack)inventory.get(index), this.itemStack));
            }
            return true;
        }
        return false;
    }
    
    public boolean useSecondary(final GasTank gasTank, final int amountToUse, final boolean deplete) {
        if (gasTank.getGasType() == this.gasType && gasTank.getStored() >= amountToUse) {
            gasTank.draw(amountToUse, deplete);
            return true;
        }
        return false;
    }
    
    public boolean matches(final AdvancedMachineInput input) {
        return StackUtils.equalsWildcard(this.itemStack, input.itemStack) && input.itemStack.func_190916_E() >= this.itemStack.func_190916_E();
    }
    
    @Override
    public int hashIngredients() {
        return StackUtils.hashItemStack(this.itemStack) << 8 | this.gasType.getID();
    }
    
    @Override
    public boolean testEquality(final AdvancedMachineInput other) {
        if (!this.isValid()) {
            return !other.isValid();
        }
        return MachineInput.inputItemMatches(this.itemStack, other.itemStack) && this.gasType.getID() == other.gasType.getID();
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof AdvancedMachineInput;
    }
    
    @Override
    public AdvancedMachineInput wildCopy() {
        return new AdvancedMachineInput(new ItemStack(this.itemStack.func_77973_b(), this.itemStack.func_190916_E(), 32767), this.gasType);
    }
}
