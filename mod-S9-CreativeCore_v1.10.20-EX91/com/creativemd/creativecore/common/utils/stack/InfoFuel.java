// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.List;
import java.util.ArrayList;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.nbt.NBTTagCompound;

public class InfoFuel extends InfoStack
{
    public InfoFuel(final int stackSize) {
        super(stackSize);
    }
    
    public InfoFuel() {
        super(1);
    }
    
    @Override
    protected void writeToNBTExtra(final NBTTagCompound nbt) {
    }
    
    @Override
    protected void loadFromNBTExtra(final NBTTagCompound nbt) {
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        return TileEntityFurnace.func_145954_b(info.getItemStack());
    }
    
    @Override
    public InfoStack copy() {
        return new InfoFuel(this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        return new ItemStack(Items.field_151044_h);
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        return TileEntityFurnace.func_145954_b(stack);
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoFuel;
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
