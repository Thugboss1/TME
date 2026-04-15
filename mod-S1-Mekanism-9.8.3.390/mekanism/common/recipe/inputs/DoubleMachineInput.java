// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import mekanism.common.util.StackUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class DoubleMachineInput extends MachineInput<DoubleMachineInput> implements IWildInput<DoubleMachineInput>
{
    public ItemStack itemStack;
    public ItemStack extraStack;
    
    public DoubleMachineInput(final ItemStack item, final ItemStack extra) {
        this.itemStack = ItemStack.field_190927_a;
        this.extraStack = ItemStack.field_190927_a;
        this.itemStack = item;
        this.extraStack = extra;
    }
    
    public DoubleMachineInput() {
        this.itemStack = ItemStack.field_190927_a;
        this.extraStack = ItemStack.field_190927_a;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.itemStack = new ItemStack(nbtTags.func_74775_l("input"));
        this.extraStack = new ItemStack(nbtTags.func_74775_l("extra"));
    }
    
    @Override
    public DoubleMachineInput copy() {
        return new DoubleMachineInput(this.itemStack.func_77946_l(), this.extraStack.func_77946_l());
    }
    
    @Override
    public boolean isValid() {
        return !this.itemStack.func_190926_b() && !this.extraStack.func_190926_b();
    }
    
    protected boolean useItemInternal(final ItemStack stack, final NonNullList<ItemStack> inventory, final int index, final boolean deplete) {
        if (MachineInput.inputContains((ItemStack)inventory.get(index), stack)) {
            if (deplete) {
                inventory.set(index, (Object)StackUtils.subtract((ItemStack)inventory.get(index), stack));
            }
            return true;
        }
        return false;
    }
    
    public boolean useItem(final NonNullList<ItemStack> inventory, final int index, final boolean deplete) {
        return this.useItemInternal(this.itemStack, inventory, index, deplete);
    }
    
    public boolean useExtra(final NonNullList<ItemStack> inventory, final int index, final boolean deplete) {
        return this.useItemInternal(this.extraStack, inventory, index, deplete);
    }
    
    public boolean matches(final DoubleMachineInput input) {
        return StackUtils.equalsWildcard(this.itemStack, input.itemStack) && input.itemStack.func_190916_E() >= this.itemStack.func_190916_E() && StackUtils.equalsWildcard(this.extraStack, input.extraStack) && input.extraStack.func_190916_E() >= this.extraStack.func_190916_E();
    }
    
    @Override
    public int hashIngredients() {
        return StackUtils.hashItemStack(this.itemStack) ^ Integer.reverse(StackUtils.hashItemStack(this.extraStack));
    }
    
    @Override
    public boolean testEquality(final DoubleMachineInput other) {
        if (!this.isValid()) {
            return !other.isValid();
        }
        return MachineInput.inputItemMatches(this.itemStack, other.itemStack) && MachineInput.inputItemMatches(this.extraStack, other.extraStack);
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof DoubleMachineInput;
    }
    
    @Override
    public DoubleMachineInput wildCopy() {
        return new DoubleMachineInput(new ItemStack(this.itemStack.func_77973_b(), this.itemStack.func_190916_E(), 32767), new ItemStack(this.extraStack.func_77973_b(), this.extraStack.func_190916_E(), 32767));
    }
}
