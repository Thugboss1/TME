// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.itemhandler;

import java.util.ListIterator;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import com.rwtema.extrautils2.compatibility.StackHelper;
import javax.annotation.Nonnull;
import java.util.LinkedList;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraft.item.ItemStack;

public class StackDump implements Iterable<ItemStack>, INBTSerializable<NBTTagList>
{
    public final LinkedList<ItemStack> stacks;
    
    public StackDump() {
        this.stacks = new LinkedList<ItemStack>();
    }
    
    public void addStack(@Nonnull final ItemStack stack) {
        if (StackHelper.isEmpty(stack)) {
            return;
        }
        final int maxStackSize = stack.func_77976_d();
        if (maxStackSize > 1) {
            for (final ItemStack itemStack : this.stacks) {
                if (ItemHandlerHelper.canItemStacksStack(stack, itemStack)) {
                    final int a = maxStackSize - StackHelper.getStacksize(itemStack);
                    if (a == 0) {
                        continue;
                    }
                    final int min = Math.min(a, StackHelper.getStacksize(stack));
                    StackHelper.increase(itemStack, min);
                    StackHelper.decrease(stack, min);
                    if (StackHelper.isEmpty(stack)) {
                        return;
                    }
                    continue;
                }
            }
        }
        this.stacks.add(stack);
    }
    
    public NBTTagList serializeNBT() {
        final NBTTagList list = new NBTTagList();
        for (final ItemStack itemStack : this.stacks) {
            final NBTTagCompound nbt = new NBTTagCompound();
            itemStack.func_77955_b(nbt);
            list.func_74742_a((NBTBase)nbt);
        }
        return list;
    }
    
    public void deserializeNBT(final NBTTagList nbt) {
        this.stacks.clear();
        for (int i = 0; i < nbt.func_74745_c(); ++i) {
            final ItemStack stack = StackHelper.loadFromNBT(nbt.func_150305_b(i));
            if (StackHelper.isNonNull(stack)) {
                this.stacks.add(stack);
            }
        }
    }
    
    @Override
    public Iterator<ItemStack> iterator() {
        return this.stacks.iterator();
    }
    
    public void attemptDump(final IItemHandler contents) {
        final ListIterator<ItemStack> iterator = this.stacks.listIterator();
        while (iterator.hasNext()) {
            final ItemStack stack = iterator.next();
            final ItemStack insert = InventoryHelper.insert(contents, stack, false);
            if (StackHelper.isNonNull(insert)) {
                iterator.set(insert);
            }
            else {
                iterator.remove();
            }
        }
    }
    
    public boolean hasStacks() {
        return !this.stacks.isEmpty();
    }
}
