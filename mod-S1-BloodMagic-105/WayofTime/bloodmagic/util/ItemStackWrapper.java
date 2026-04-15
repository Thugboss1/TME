// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;

@Deprecated
public class ItemStackWrapper
{
    public final Item item;
    public final int stackSize;
    public final int meta;
    public NBTTagCompound nbtTag;
    
    public ItemStackWrapper(final Item item, final int stackSize, final int meta) {
        this.item = item;
        this.stackSize = stackSize;
        this.meta = meta;
    }
    
    public ItemStackWrapper(final Item item, final int stackSize) {
        this(item, stackSize, 0);
    }
    
    public ItemStackWrapper(final Item item) {
        this(item, 1, 0);
    }
    
    public ItemStackWrapper(final Block block, final int stackSize, final int meta) {
        this(Item.func_150898_a(block), stackSize, meta);
    }
    
    public ItemStackWrapper(final Block block, final int stackSize) {
        this(block, stackSize, 0);
    }
    
    public ItemStackWrapper(final Block block) {
        this(block, 1, 0);
    }
    
    public ItemStackWrapper(final BlockStack blockStack) {
        this(blockStack.getBlock(), 1, blockStack.getMeta());
    }
    
    public ItemStack toStack() {
        return new ItemStack(this.item, this.stackSize, this.meta);
    }
    
    public String getDisplayName() {
        return this.toStack().func_82833_r();
    }
    
    @Override
    public String toString() {
        return this.stackSize + "x" + this.item.func_77658_a() + "@" + this.meta;
    }
    
    public ItemStack toStack(final int count) {
        final ItemStack result = new ItemStack(this.item, count, this.meta);
        result.func_77982_d(this.nbtTag);
        return result;
    }
    
    public Item getItem() {
        return this.item;
    }
    
    public int getStackSize() {
        return this.stackSize;
    }
    
    public int getMeta() {
        return this.meta;
    }
    
    public NBTTagCompound getNbtTag() {
        return this.nbtTag;
    }
    
    public void setNbtTag(final NBTTagCompound nbtTag) {
        this.nbtTag = nbtTag;
    }
    
    @Nullable
    public static ItemStackWrapper getHolder(final ItemStack stack) {
        if (stack.func_190926_b()) {
            return null;
        }
        final ItemStackWrapper wrapper = new ItemStackWrapper(stack.func_77973_b(), stack.func_190916_E(), stack.func_77952_i());
        wrapper.setNbtTag(stack.func_77978_p());
        return wrapper;
    }
    
    public static List<ItemStackWrapper> toWrapperList(final List<ItemStack> itemStackList) {
        final List<ItemStackWrapper> wrapperList = new ArrayList<ItemStackWrapper>();
        for (final ItemStack stack : itemStackList) {
            wrapperList.add(getHolder(stack));
        }
        return wrapperList;
    }
    
    public static List<ItemStack> toStackList(final List<ItemStackWrapper> wrapperList) {
        final List<ItemStack> stackList = new ArrayList<ItemStack>();
        for (final ItemStackWrapper wrapper : wrapperList) {
            stackList.add(wrapper.toStack());
        }
        return stackList;
    }
}
