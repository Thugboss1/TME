// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.filter;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import cofh.core.util.helpers.ItemHelper;
import java.util.Arrays;
import gnu.trove.set.hash.TIntHashSet;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class ItemFilter implements INBTSerializable<NBTTagCompound>
{
    private ItemStack[] items;
    private TIntHashSet oreIDs;
    private boolean[] flags;
    
    public ItemFilter(final int size) {
        this.flags = new boolean[] { false, false, false, false };
        Arrays.fill(this.items = new ItemStack[size], ItemStack.field_190927_a);
        this.oreIDs = new TIntHashSet();
    }
    
    public void setFlag(final int flag, final boolean value) {
        this.flags[flag] = value;
    }
    
    public boolean getFlag(final int flag) {
        return this.flags[flag];
    }
    
    public void setSlot(final int index, final ItemStack stack) {
        this.items[index] = stack;
        this.updateOreIDs();
    }
    
    public ItemStack getSlot(final int index) {
        return this.items[index];
    }
    
    public ItemStack[] getItems() {
        return this.items;
    }
    
    public int getSize() {
        return this.items.length;
    }
    
    public void clear() {
        Arrays.fill(this.items, ItemStack.field_190927_a);
        this.oreIDs.clear();
    }
    
    public boolean matches(final ItemStack stack) {
        final boolean ret = this.flags[0];
        if (this.flags[1] && !this.oreIDs.isEmpty()) {
            final List<Integer> ids = ItemHelper.oreProxy.getAllOreIDs(stack);
            for (final Integer i : ids) {
                if (this.oreIDs.contains((int)i)) {
                    return ret;
                }
            }
        }
        for (final ItemStack item : this.items) {
            if (item.func_77973_b() == stack.func_77973_b()) {
                if (!this.flags[3] || item.func_77952_i() == stack.func_77952_i()) {
                    if (!this.flags[2] || ItemHelper.doNBTsMatch(item.func_77978_p(), stack.func_77978_p())) {
                        return ret;
                    }
                }
            }
        }
        return !ret;
    }
    
    private void updateOreIDs() {
        this.oreIDs.clear();
        for (final ItemStack item : this.items) {
            if (!item.func_190926_b()) {
                this.oreIDs.addAll((Collection)ItemHelper.oreProxy.getAllOreIDs(item));
            }
        }
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        final NBTTagList list = new NBTTagList();
        for (int i = 0; i < this.items.length; ++i) {
            if (!this.items[i].func_190926_b()) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74768_a("Slot", i);
                this.items[i].func_77955_b(tag);
                list.func_74742_a((NBTBase)tag);
            }
        }
        nbt.func_74782_a("Items", (NBTBase)list);
        nbt.func_74774_a("Flags", (byte)this.getFlagByte());
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        final NBTTagList list = nbt.func_150295_c("Items", 10);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final NBTTagCompound tag = list.func_150305_b(i);
            final int slot = tag.func_74762_e("Slot");
            if (slot >= 0 && slot < this.items.length) {
                this.items[slot] = new ItemStack(tag);
            }
        }
        this.setFlagByte(nbt.func_74771_c("Flags"));
        this.updateOreIDs();
    }
    
    public void setFlagByte(final int value) {
        for (int i = 0; i < this.flags.length; ++i) {
            this.flags[i] = ((value & 1 << i) != 0x0);
        }
    }
    
    public int getFlagByte() {
        int v = 0;
        for (int i = 0; i < this.flags.length; ++i) {
            if (this.flags[i]) {
                v |= 1 << i;
            }
        }
        return v;
    }
}
