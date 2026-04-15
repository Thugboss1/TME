// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.ArrayList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class InfoItemStack extends InfoStack
{
    public ItemStack stack;
    public boolean needNBT;
    
    public InfoItemStack(final ItemStack stack, final boolean needNBT, final int stackSize) {
        super(stackSize);
        this.stack = stack;
        this.needNBT = needNBT;
    }
    
    public InfoItemStack(final ItemStack stack, final int stackSize) {
        this(stack, stack.func_77942_o(), stackSize);
    }
    
    public InfoItemStack(final ItemStack stack) {
        this(stack, stack.func_190916_E());
    }
    
    public InfoItemStack() {
    }
    
    @Override
    protected void writeToNBTExtra(final NBTTagCompound nbt) {
        nbt.func_74782_a("stack", (NBTBase)this.stack.func_77955_b(new NBTTagCompound()));
        nbt.func_74757_a("needNBT", this.needNBT);
    }
    
    @Override
    protected void loadFromNBTExtra(final NBTTagCompound nbt) {
        this.stack = new ItemStack(nbt.func_74775_l("stack"));
        this.needNBT = nbt.func_74767_n("needNBT");
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        return info instanceof InfoItemStack && ((InfoItemStack)info).stack.func_77973_b() == this.stack.func_77973_b() && ((InfoItemStack)info).stack.func_77960_j() == this.stack.func_77960_j() && ((!((InfoItemStack)info).needNBT && !this.needNBT) || (((InfoItemStack)info).stack.func_77978_p() == null && this.stack.func_77978_p() == null) || (((InfoItemStack)info).stack.func_77978_p() != null && this.stack.func_77978_p() != null && ((InfoItemStack)info).stack.func_77978_p().equals((Object)this.stack.func_77978_p())));
    }
    
    @Override
    public InfoStack copy() {
        return new InfoItemStack(this.stack.func_77946_l(), this.needNBT, this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        final ItemStack stack = new ItemStack(this.stack.func_77973_b(), stacksize, this.stack.func_77960_j());
        if (this.needNBT && this.stack.func_77942_o()) {
            stack.func_77982_d(this.stack.func_77978_p().func_74737_b());
        }
        return stack;
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        return stack.func_77973_b() == this.stack.func_77973_b() && stack.func_77960_j() == this.stack.func_77960_j() && (!this.needNBT || stack.func_77978_p() == this.stack.func_77978_p() || (stack.func_77978_p() != null && this.stack.func_77978_p() != null && stack.func_77978_p().equals((Object)this.stack.func_77978_p())));
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoItemStack && ((InfoItemStack)object).isInstanceIgnoreSize(this.stack);
    }
    
    @Override
    public ArrayList<ItemStack> getAllPossibleItemStacks() {
        final ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        stacks.add(this.getItemStack(1));
        return stacks;
    }
}
