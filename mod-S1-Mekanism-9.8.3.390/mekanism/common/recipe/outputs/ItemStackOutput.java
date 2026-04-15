// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.outputs;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ItemStackOutput extends MachineOutput<ItemStackOutput>
{
    public ItemStack output;
    
    public ItemStackOutput(final ItemStack stack) {
        this.output = ItemStack.field_190927_a;
        this.output = stack;
    }
    
    public ItemStackOutput() {
        this.output = ItemStack.field_190927_a;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.output = new ItemStack(nbtTags.func_74775_l("output"));
    }
    
    public boolean applyOutputs(final NonNullList<ItemStack> inventory, final int index, final boolean doEmit) {
        final ItemStack stack = (ItemStack)inventory.get(index);
        if (stack.func_190926_b()) {
            if (doEmit) {
                inventory.set(index, (Object)this.output.func_77946_l());
            }
            return true;
        }
        if (ItemHandlerHelper.canItemStacksStack(stack, this.output) && stack.func_190916_E() + this.output.func_190916_E() <= stack.func_77976_d()) {
            if (doEmit) {
                stack.func_190917_f(this.output.func_190916_E());
            }
            return true;
        }
        return false;
    }
    
    @Override
    public ItemStackOutput copy() {
        return new ItemStackOutput(this.output.func_77946_l());
    }
}
