// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;

public class InfoOre extends InfoStack
{
    public String ore;
    
    public InfoOre(final String ore, final int stackSize) {
        super(stackSize);
        this.ore = ore;
    }
    
    public InfoOre(final String ore) {
        this(ore, 1);
    }
    
    public InfoOre() {
    }
    
    @Override
    protected void writeToNBTExtra(final NBTTagCompound nbt) {
        nbt.func_74778_a("ore", this.ore);
    }
    
    @Override
    protected void loadFromNBTExtra(final NBTTagCompound nbt) {
        this.ore = nbt.func_74779_i("ore");
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        return info instanceof InfoOre && ((InfoOre)info).ore.equals(this.ore);
    }
    
    @Override
    public InfoStack copy() {
        return new InfoOre(this.ore, this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        final List<ItemStack> stacks = (List<ItemStack>)OreDictionary.getOres(this.ore);
        if (stacks.size() > 0) {
            final ItemStack stack = stacks.get(0).func_77946_l();
            if (stack.func_77960_j() == 32767) {
                stack.func_77964_b(0);
            }
            stack.func_190920_e(stacksize);
            return stack;
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        final int[] ores = OreDictionary.getOreIDs(stack);
        for (int i = 0; i < ores.length; ++i) {
            if (OreDictionary.getOreName(ores[i]).equals(this.ore)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoOre && ((InfoOre)object).ore.equals(this.ore);
    }
    
    @Override
    public ArrayList<ItemStack> getAllPossibleItemStacks() {
        return new ArrayList<ItemStack>((Collection<? extends ItemStack>)OreDictionary.getOres(this.ore));
    }
}
