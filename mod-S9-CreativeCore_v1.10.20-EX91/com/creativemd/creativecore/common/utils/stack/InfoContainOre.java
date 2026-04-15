// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.stack;

import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;

public class InfoContainOre extends InfoOre
{
    public InfoContainOre(final String name) {
        this(name, 1);
    }
    
    public InfoContainOre(final String name, final int stackSize) {
        super(name.toLowerCase(), stackSize);
    }
    
    public InfoContainOre() {
    }
    
    @Override
    public boolean isInstanceIgnoreSize(final InfoStack info) {
        return this.equalsIgnoreSize(info) || (info instanceof InfoOre && ((InfoOre)info).ore.toLowerCase().contains(this.ore));
    }
    
    @Override
    public InfoStack copy() {
        return new InfoContainOre(this.ore, this.stackSize);
    }
    
    @Override
    public ItemStack getItemStack(final int stacksize) {
        final String[] names = OreDictionary.getOreNames();
        for (int i = 0; i < names.length; ++i) {
            if (names[i].toLowerCase().contains(this.ore)) {
                final List<ItemStack> stacks = (List<ItemStack>)OreDictionary.getOres(names[i]);
                if (stacks.size() > 0) {
                    final ItemStack stack = stacks.get(0).func_77946_l();
                    if (stack.func_77960_j() == 32767) {
                        stack.func_77964_b(0);
                    }
                    stack.func_190920_e(stacksize);
                    return stack;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    protected boolean isStackInstanceIgnoreSize(final ItemStack stack) {
        final int[] ores = OreDictionary.getOreIDs(stack);
        for (int j = 0; j < ores.length; ++j) {
            if (OreDictionary.getOreName(ores[j]).toLowerCase().contains(this.ore)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean equalsIgnoreSize(final Object object) {
        return object instanceof InfoContainOre && ((InfoContainOre)object).ore.equals(this.ore);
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
