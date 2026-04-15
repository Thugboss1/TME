// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import mekanism.common.util.StackUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class ItemStackInput extends MachineInput<ItemStackInput> implements IWildInput<ItemStackInput>
{
    public ItemStack ingredient;
    private ItemStackInput wildVersion;
    private int ingredientHash;
    
    public ItemStackInput(final ItemStack stack) {
        this.ingredient = ItemStack.field_190927_a;
        this.wildVersion = null;
        this.ingredient = stack;
        this.ingredientHash = this.hashIngredients();
    }
    
    public ItemStackInput() {
        this.ingredient = ItemStack.field_190927_a;
        this.wildVersion = null;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.ingredient = new ItemStack(nbtTags.func_74775_l("input"));
        this.ingredientHash = this.hashIngredients();
        this.wildVersion = null;
    }
    
    @Override
    public ItemStackInput copy() {
        return new ItemStackInput(this.ingredient.func_77946_l());
    }
    
    @Override
    public boolean isValid() {
        return !this.ingredient.func_190926_b();
    }
    
    @Override
    public ItemStackInput wildCopy() {
        if (this.wildVersion == null) {
            if (this.ingredient.func_77960_j() != 32767) {
                this.wildVersion = new ItemStackInput(new ItemStack(this.ingredient.func_77973_b(), this.ingredient.func_190916_E(), 32767));
            }
            else {
                this.wildVersion = this;
            }
        }
        return this.wildVersion;
    }
    
    public boolean useItemStackFromInventory(final NonNullList<ItemStack> inventory, final int index, final boolean deplete) {
        if (MachineInput.inputContains((ItemStack)inventory.get(index), this.ingredient)) {
            if (deplete) {
                inventory.set(index, (Object)StackUtils.subtract((ItemStack)inventory.get(index), this.ingredient));
            }
            return true;
        }
        return false;
    }
    
    @Override
    public int hashIngredients() {
        return StackUtils.hashItemStack(this.ingredient);
    }
    
    @Override
    public boolean testEquality(final ItemStackInput other) {
        return MachineInput.inputItemMatches(this.ingredient, other.ingredient);
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof ItemStackInput;
    }
    
    @Override
    public int hashCode() {
        return this.ingredientHash;
    }
}
