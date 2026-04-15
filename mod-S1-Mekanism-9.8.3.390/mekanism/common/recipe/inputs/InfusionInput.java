// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import mekanism.common.util.StackUtils;
import net.minecraft.util.NonNullList;
import mekanism.api.infuse.InfuseRegistry;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.infuse.InfuseType;
import net.minecraft.item.ItemStack;
import mekanism.common.InfuseStorage;

public class InfusionInput extends MachineInput<InfusionInput> implements IWildInput<InfusionInput>
{
    public InfuseStorage infuse;
    public ItemStack inputStack;
    
    public InfusionInput(final InfuseStorage storage, final ItemStack itemStack) {
        this.inputStack = ItemStack.field_190927_a;
        this.infuse = new InfuseStorage(storage.getType(), storage.getAmount());
        this.inputStack = itemStack;
    }
    
    public InfusionInput(final InfuseType infusionType, final int required, final ItemStack itemStack) {
        this.inputStack = ItemStack.field_190927_a;
        this.infuse = new InfuseStorage(infusionType, required);
        this.inputStack = itemStack;
    }
    
    public InfusionInput() {
        this.inputStack = ItemStack.field_190927_a;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.inputStack = new ItemStack(nbtTags.func_74775_l("input"));
        final InfuseType type = InfuseRegistry.get(nbtTags.func_74779_i("infuseType"));
        final int amount = nbtTags.func_74762_e("infuseAmount");
        this.infuse = new InfuseStorage(type, amount);
    }
    
    @Override
    public InfusionInput copy() {
        return new InfusionInput(this.infuse.getType(), this.infuse.getAmount(), this.inputStack.func_77946_l());
    }
    
    @Override
    public boolean isValid() {
        return this.infuse.getType() != null && !this.inputStack.func_190926_b();
    }
    
    public boolean use(final NonNullList<ItemStack> inventory, final int index, final InfuseStorage infuseStorage, final boolean deplete) {
        final ItemStack stack = (ItemStack)inventory.get(index);
        if (MachineInput.inputContains(stack, this.inputStack) && infuseStorage.contains(this.infuse)) {
            if (deplete) {
                inventory.set(index, (Object)StackUtils.subtract(stack, this.inputStack));
                infuseStorage.subtract(this.infuse);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public int hashIngredients() {
        return this.infuse.getType().unlocalizedName.hashCode() << 8 | StackUtils.hashItemStack(this.inputStack);
    }
    
    @Override
    public boolean testEquality(final InfusionInput other) {
        if (!this.isValid()) {
            return !other.isValid();
        }
        return this.infuse.getType() == other.infuse.getType() && MachineInput.inputItemMatches(this.inputStack, other.inputStack);
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof InfusionInput;
    }
    
    @Override
    public InfusionInput wildCopy() {
        return new InfusionInput(this.infuse, new ItemStack(this.inputStack.func_77973_b(), this.inputStack.func_190916_E(), 32767));
    }
}
