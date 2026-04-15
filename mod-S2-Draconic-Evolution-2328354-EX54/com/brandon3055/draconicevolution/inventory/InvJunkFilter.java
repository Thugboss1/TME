// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.inventory;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import javax.annotation.Nonnull;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandlerModifiable;

public class InvJunkFilter implements IItemHandlerModifiable
{
    private ItemStack stack;
    private NonNullList<ItemStack> stacks;
    
    public InvJunkFilter(final ItemStack stack, final int filterSize) {
        this.stack = stack;
        this.stacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(filterSize, (Object)ItemStack.field_190927_a);
    }
    
    public int getSlots() {
        return this.stacks.size();
    }
    
    @Nonnull
    public ItemStack getStackInSlot(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    @Nonnull
    public ItemStack insertItem(final int slot, @Nonnull final ItemStack stack, final boolean simulate) {
        return null;
    }
    
    @Nonnull
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return null;
    }
    
    public int getSlotLimit(final int slot) {
        return 0;
    }
    
    public void setStackInSlot(final int slot, @Nonnull final ItemStack stack) {
    }
    
    public void saveItems() {
        if (this.stack == null) {
            LogHelperBC.bigError("TolkienTweaks: Tried to load Dynamic Item Stack inventory from null item!", new Object[0]);
            return;
        }
        final NBTTagCompound compound = ItemNBTHelper.getCompound(this.stack);
        final NBTTagList list = new NBTTagList();
        for (final ItemStack stack : this.stacks) {
            if (stack != null && stack.func_190916_E() > 0) {
                final NBTTagCompound tag = new NBTTagCompound();
                stack.func_77955_b(tag);
                list.func_74742_a((NBTBase)tag);
            }
        }
        compound.func_74782_a("InvItems", (NBTBase)list);
    }
    
    public void loadItems() {
        if (this.stack == null) {
            LogHelperBC.bigError("TolkienTweaks: Tried to save Dynamic Item Stack inventory to null item!", new Object[0]);
            return;
        }
        final NBTTagCompound compound = ItemNBTHelper.getCompound(this.stack);
        final NBTTagList list = compound.func_150295_c("InvItems", 10);
        this.stacks.clear();
        for (int i = 0; i < list.func_74745_c(); ++i) {
            this.stacks.add((Object)new ItemStack(list.func_150305_b(i)));
        }
    }
}
