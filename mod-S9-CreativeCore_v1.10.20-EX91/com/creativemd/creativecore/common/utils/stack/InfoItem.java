// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;

public class InfoItem extends InfoStack
{
    public Item item;
    
    public InfoItem(final Item item, final int stackSize) {
        super(stackSize);
        this.item = item;
    }
    
    public InfoItem(final Item item) {
        this(item, 1);
    }
    
    public InfoItem() {
    }
    
    @Override
    protected void writeToNBTExtra(final NBTTagCompound nbt) {
        final Item item = this.item;
        final ResourceLocation location = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)this.item);
        if (location != null) {
            nbt.func_74778_a("item", location.toString());
        }
        else {
            System.out.println("Invalid InfoBlock entry. Item does not exists");
        }
    }
    
    @Override
    protected void loadFromNBTExtra(final NBTTagCompound nbt) {
        this.item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(nbt.func_74779_i("item")));
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        if (info instanceof InfoItem) {
            return ((InfoItem)info).item == this.item;
        }
        return info instanceof InfoItemStack && this.item == ((InfoItemStack)info).stack.func_77973_b();
    }
    
    @Override
    public InfoStack copy() {
        return new InfoItem(this.item, this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        return new ItemStack(this.item, stacksize);
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        return stack.func_77973_b() == this.item;
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoItem && ((InfoItem)object).item == this.item;
    }
    
    @Override
    public ArrayList<ItemStack> getAllPossibleItemStacks() {
        final ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
        stacks.add(new ItemStack(this.item, 1, 32767));
        return stacks;
    }
}
