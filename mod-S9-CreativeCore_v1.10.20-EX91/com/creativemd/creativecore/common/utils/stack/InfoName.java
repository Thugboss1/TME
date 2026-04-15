// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.List;
import java.util.ArrayList;
import net.minecraft.item.ItemBlock;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class InfoName extends InfoStack
{
    public String name;
    
    public InfoName(final String name, final int stackSize) {
        super(stackSize);
        this.name = name;
    }
    
    public InfoName(final String name) {
        this(name, 1);
    }
    
    public InfoName() {
    }
    
    @Override
    protected void writeToNBTExtra(final NBTTagCompound nbt) {
        nbt.func_74778_a("name", this.name);
    }
    
    @Override
    protected void loadFromNBTExtra(final NBTTagCompound nbt) {
        this.name = nbt.func_74779_i("name");
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        return info instanceof InfoName && ((InfoName)info).name.contains(this.name);
    }
    
    @Override
    public InfoStack copy() {
        return new InfoName(this.name, this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        for (final ResourceLocation location : Block.field_149771_c.func_148742_b()) {
            if (location.toString().contains(this.name)) {
                return new ItemStack((Block)Block.field_149771_c.func_82594_a((Object)location), this.stackSize);
            }
        }
        for (final ResourceLocation location : Item.field_150901_e.func_148742_b()) {
            if (location.toString().contains(this.name)) {
                return new ItemStack((Item)Item.field_150901_e.func_82594_a((Object)location), this.stackSize);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        if (stack.func_77973_b() instanceof ItemBlock) {
            return ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)Block.func_149634_a(stack.func_77973_b()))).toString().contains(this.name);
        }
        final ResourceLocation item = (ResourceLocation)Item.field_150901_e.func_177774_c((Object)stack.func_77973_b());
        return item != null && item.toString().contains(this.name);
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoName && ((InfoName)object).name.equals(this.name);
    }
    
    @Override
    public ArrayList<ItemStack> getAllPossibleItemStacks() {
        final ArrayList<ItemStack> result = new ArrayList<ItemStack>();
        final List<ItemStack> stacks = InfoStack.getAllExistingItems();
        for (int i = 0; i < stacks.size(); ++i) {
            if (this.isInstanceIgnoreSize(stacks.get(i))) {
                result.add(stacks.get(i));
            }
        }
        return result;
    }
}
