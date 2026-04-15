// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.outputs;

import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import java.util.Random;

public class ChanceOutput extends MachineOutput<ChanceOutput>
{
    private static Random rand;
    public ItemStack primaryOutput;
    public ItemStack secondaryOutput;
    public double secondaryChance;
    
    public ChanceOutput(final ItemStack primary, final ItemStack secondary, final double chance) {
        this.primaryOutput = ItemStack.field_190927_a;
        this.secondaryOutput = ItemStack.field_190927_a;
        this.primaryOutput = primary;
        this.secondaryOutput = secondary;
        this.secondaryChance = chance;
    }
    
    public ChanceOutput() {
        this.primaryOutput = ItemStack.field_190927_a;
        this.secondaryOutput = ItemStack.field_190927_a;
    }
    
    public ChanceOutput(final ItemStack primary) {
        this.primaryOutput = ItemStack.field_190927_a;
        this.secondaryOutput = ItemStack.field_190927_a;
        this.primaryOutput = primary;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.primaryOutput = new ItemStack(nbtTags.func_74775_l("primaryOutput"));
        this.secondaryOutput = new ItemStack(nbtTags.func_74775_l("secondaryOutput"));
        this.secondaryChance = nbtTags.func_74769_h("secondaryChance");
    }
    
    public boolean checkSecondary() {
        return ChanceOutput.rand.nextDouble() <= this.secondaryChance;
    }
    
    public boolean hasPrimary() {
        return !this.primaryOutput.func_190926_b();
    }
    
    public boolean hasSecondary() {
        return !this.secondaryOutput.func_190926_b();
    }
    
    public boolean applyOutputs(final NonNullList<ItemStack> inventory, final int primaryIndex, final int secondaryIndex, final boolean doEmit) {
        return (!this.hasPrimary() || !this.applyOutputs(inventory, primaryIndex, doEmit, this.primaryOutput)) && (!this.hasSecondary() || (doEmit && !this.checkSecondary()) || !this.applyOutputs(inventory, secondaryIndex, doEmit, this.secondaryOutput));
    }
    
    private boolean applyOutputs(final NonNullList<ItemStack> inventory, final int index, final boolean doEmit, final ItemStack output) {
        final ItemStack stack = (ItemStack)inventory.get(index);
        if (stack.func_190926_b()) {
            if (doEmit) {
                inventory.set(index, (Object)output.func_77946_l());
            }
            return false;
        }
        if (ItemHandlerHelper.canItemStacksStack(stack, output) && stack.func_190916_E() + output.func_190916_E() <= stack.func_77976_d()) {
            if (doEmit) {
                stack.func_190917_f(output.func_190916_E());
            }
            return false;
        }
        return true;
    }
    
    @Override
    public ChanceOutput copy() {
        return new ChanceOutput(this.primaryOutput.func_77946_l(), this.secondaryOutput.func_77946_l(), this.secondaryChance);
    }
    
    static {
        ChanceOutput.rand = new Random();
    }
}
