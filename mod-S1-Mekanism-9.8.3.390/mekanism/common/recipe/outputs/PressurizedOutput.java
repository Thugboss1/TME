// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.outputs;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.NonNullList;
import mekanism.api.gas.GasTank;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.gas.GasStack;
import net.minecraft.item.ItemStack;

public class PressurizedOutput extends MachineOutput<PressurizedOutput>
{
    private ItemStack itemOutput;
    private GasStack gasOutput;
    
    public PressurizedOutput(final ItemStack item, final GasStack gas) {
        this.itemOutput = ItemStack.field_190927_a;
        this.itemOutput = item;
        this.gasOutput = gas;
    }
    
    public PressurizedOutput() {
        this.itemOutput = ItemStack.field_190927_a;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.itemOutput = new ItemStack(nbtTags.func_74775_l("itemOutput"));
        this.gasOutput = GasStack.readFromNBT(nbtTags.func_74775_l("gasOutput"));
    }
    
    public boolean canFillTank(final GasTank tank) {
        return tank.canReceive(this.gasOutput.getGas()) && tank.getNeeded() >= this.gasOutput.amount;
    }
    
    public boolean canAddProducts(final NonNullList<ItemStack> inventory, final int index) {
        final ItemStack stack = (ItemStack)inventory.get(index);
        return stack.func_190926_b() || (ItemHandlerHelper.canItemStacksStack(stack, this.itemOutput) && stack.func_190916_E() + this.itemOutput.func_190916_E() <= stack.func_77976_d());
    }
    
    public void fillTank(final GasTank tank) {
        tank.receive(this.gasOutput, true);
    }
    
    public void addProducts(final NonNullList<ItemStack> inventory, final int index) {
        final ItemStack stack = (ItemStack)inventory.get(index);
        if (stack.func_190926_b()) {
            inventory.set(index, (Object)this.itemOutput.func_77946_l());
        }
        else if (ItemHandlerHelper.canItemStacksStack(stack, this.itemOutput)) {
            stack.func_190917_f(this.itemOutput.func_190916_E());
        }
    }
    
    public boolean applyOutputs(final NonNullList<ItemStack> inventory, final int index, final GasTank tank, final boolean doEmit) {
        if (this.canFillTank(tank) && this.canAddProducts(inventory, index)) {
            if (doEmit) {
                this.fillTank(tank);
                this.addProducts(inventory, index);
            }
            return true;
        }
        return false;
    }
    
    public ItemStack getItemOutput() {
        return this.itemOutput;
    }
    
    public GasStack getGasOutput() {
        return this.gasOutput;
    }
    
    @Override
    public PressurizedOutput copy() {
        return new PressurizedOutput(this.itemOutput.func_77946_l(), this.gasOutput.copy());
    }
}
