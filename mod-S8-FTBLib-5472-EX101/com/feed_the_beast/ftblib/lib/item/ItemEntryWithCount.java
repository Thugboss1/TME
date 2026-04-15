// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.item;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;

public class ItemEntryWithCount
{
    public static final ItemEntryWithCount EMPTY;
    public final ItemEntry entry;
    public int count;
    
    public ItemEntryWithCount(final ItemEntry e, final int c) {
        this.entry = e;
        this.count = c;
    }
    
    public ItemEntryWithCount(final NBTBase nbtb) {
        final NBTTagCompound nbt = (nbtb instanceof NBTTagCompound) ? nbtb : null;
        final NBTBase id = (nbt == null) ? null : nbt.func_74781_a("I");
        if (id == null) {
            final ItemStack stack = ItemStackSerializer.read(nbtb);
            this.entry = ItemEntry.get(stack);
            this.count = ((nbt != null && nbt.func_74764_b("RealCount")) ? nbt.func_74762_e("RealCount") : stack.func_190916_E());
            return;
        }
        if (id instanceof NBTTagIntArray) {
            ItemEntry e = ItemEntry.EMPTY;
            final int[] ai = ((NBTTagIntArray)id).func_150302_c();
            if (ai.length > 0) {
                final Item item = (Item)Item.field_150901_e.func_148754_a(ai[0]);
                if (item != null && item != Items.field_190931_a) {
                    this.count = 1;
                    int meta = 0;
                    if (ai.length >= 2) {
                        this.count = ai[1];
                    }
                    if (ai.length >= 3) {
                        meta = ai[2];
                    }
                    final NBTTagCompound tag = (NBTTagCompound)nbt.func_74781_a("N");
                    final NBTTagCompound caps = (NBTTagCompound)nbt.func_74781_a("C");
                    e = new ItemEntry(item, meta, tag, caps);
                }
            }
            this.entry = e;
            return;
        }
        final Item item2 = (id instanceof NBTTagString) ? Item.field_150901_e.func_82594_a((Object)new ResourceLocation(((NBTTagString)id).func_150285_a_())) : ((Item)Item.field_150901_e.func_148754_a(((NBTPrimitive)id).func_150287_d()));
        if (item2 != null && item2 != Items.field_190931_a) {
            final int meta2 = nbt.func_74765_d("M");
            final NBTTagCompound tag2 = (NBTTagCompound)nbt.func_74781_a("N");
            final NBTTagCompound caps2 = (NBTTagCompound)nbt.func_74781_a("C");
            this.entry = new ItemEntry(item2, meta2, tag2, caps2);
            this.count = nbt.func_74762_e("S");
            this.count = ((this.count <= 0) ? 1 : this.count);
        }
        else {
            this.entry = ItemEntry.EMPTY;
            this.count = 0;
        }
    }
    
    public boolean isEmpty() {
        return this.count <= 0 || this.entry.isEmpty();
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (this.isEmpty()) {
            return nbt;
        }
        if (this.count > 1 || this.entry.metadata > 0) {
            final int[] ai = new int[(this.entry.metadata > 0) ? 3 : 2];
            ai[0] = Item.field_150901_e.func_148757_b((Object)this.entry.item);
            ai[1] = this.count;
            if (this.entry.metadata > 0) {
                ai[2] = this.entry.metadata;
            }
            nbt.func_74783_a("I", ai);
        }
        else {
            nbt.func_74768_a("I", Item.field_150901_e.func_148757_b((Object)this.entry.item));
        }
        if (this.entry.nbt != null) {
            nbt.func_74782_a("N", (NBTBase)this.entry.nbt);
        }
        if (this.entry.caps != null) {
            nbt.func_74782_a("C", (NBTBase)this.entry.caps);
        }
        return nbt;
    }
    
    public ItemStack getStack(final boolean copy) {
        return this.entry.getStack(this.count, copy);
    }
    
    @Override
    public String toString() {
        return this.serializeNBT().toString();
    }
    
    static {
        EMPTY = new ItemEntryWithCount(ItemEntry.EMPTY, 0) {
            @Override
            public boolean isEmpty() {
                return true;
            }
        };
    }
}
