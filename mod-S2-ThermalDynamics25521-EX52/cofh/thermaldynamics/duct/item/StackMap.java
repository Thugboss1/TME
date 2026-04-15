// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.item;

import gnu.trove.iterator.TObjectIntIterator;
import java.util.Iterator;
import cofh.core.util.nbt.NBTCopyHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import gnu.trove.map.hash.TObjectIntHashMap;

public class StackMap extends TObjectIntHashMap<ItemEntry>
{
    public boolean addItemstack(final ItemStack itemStack, final int side) {
        this.adjustOrPutValue((Object)new ItemEntry(itemStack, side), itemStack.func_190916_E(), itemStack.func_190916_E());
        return true;
    }
    
    public boolean addItemEntry(final ItemEntry entry, final int amount) {
        if (entry == null) {
            return false;
        }
        this.adjustOrPutValue((Object)entry, amount, amount);
        return true;
    }
    
    public IteratorItemstack getItems() {
        return new IteratorItemstack();
    }
    
    public static final class ItemEntry
    {
        public final Item item;
        public final int metadata;
        public final int side;
        private final int hash;
        public NBTTagCompound tag;
        
        public ItemEntry(final ItemStack item, final int side) {
            this(item.func_77973_b(), item.func_77952_i(), item.func_77978_p(), side);
        }
        
        public ItemEntry(final Item item, final int metadata, final NBTTagCompound tag, final int side) {
            this.item = item;
            this.metadata = metadata;
            this.side = side;
            final int item_id = this.getId();
            if (tag == null) {
                this.tag = null;
                this.hash = ((metadata & 0x3FFF) | item_id << 14 | side << 28);
            }
            else {
                final NBTCopyHelper.ResultNBT resultNBT = NBTCopyHelper.copyAndHashNBT(tag);
                this.tag = resultNBT.copy;
                this.hash = (((metadata & 0x3FFF) | item_id << 14 | side << 28) ^ resultNBT.hash);
            }
        }
        
        public ItemStack toItemStack(final int amount) {
            if (this.tag == null) {
                return new ItemStack(this.item, amount, this.metadata);
            }
            final ItemStack itemStack = new ItemStack(this.item, amount, this.metadata);
            itemStack.func_77982_d(this.tag.func_74737_b());
            return itemStack;
        }
        
        protected final int getId() {
            return Item.func_150891_b(this.item);
        }
        
        @Override
        public String toString() {
            return "ItemEntry{item=" + this.item + ", hash=" + this.hash + ", metadata=" + this.metadata + ", tag=" + this.tag + ", side=" + this.side + '}';
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof ItemEntry)) {
                return false;
            }
            final ItemEntry itemEntry = (ItemEntry)o;
            if (this.hash != itemEntry.hash) {
                return false;
            }
            if (this.side != itemEntry.side) {
                return false;
            }
            if (this.metadata != itemEntry.metadata) {
                return false;
            }
            if (!this.item.equals(itemEntry.item)) {
                return false;
            }
            if (this.tag != null) {
                if (itemEntry.tag == null) {
                    return false;
                }
                if (this.tag != itemEntry.tag) {
                    if (!this.tag.equals((Object)itemEntry.tag)) {
                        return false;
                    }
                    this.tag = itemEntry.tag;
                }
            }
            else if (itemEntry.tag != null) {
                return false;
            }
            return true;
        }
        
        @Override
        public int hashCode() {
            return this.hash;
        }
    }
    
    public class IteratorItemstack implements Iterator<ItemStack>, Iterable<ItemStack>
    {
        public final TObjectIntIterator<ItemEntry> iterator;
        
        public IteratorItemstack() {
            this.iterator = (TObjectIntIterator<ItemEntry>)StackMap.this.iterator();
        }
        
        @Override
        public boolean hasNext() {
            return this.iterator.hasNext();
        }
        
        @Override
        public ItemStack next() {
            this.iterator.advance();
            return ((ItemEntry)this.iterator.key()).toItemStack(this.iterator.value());
        }
        
        @Override
        public Iterator<ItemStack> iterator() {
            return this;
        }
        
        @Override
        public void remove() {
            throw new UnsupportedOperationException("remove");
        }
    }
}
