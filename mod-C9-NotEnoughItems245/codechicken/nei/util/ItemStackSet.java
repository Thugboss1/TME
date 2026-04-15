// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei.util;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import codechicken.lib.item.filtering.IItemFilter;
import net.minecraft.item.ItemStack;

public class ItemStackSet extends ItemStackMap<ItemStack> implements IItemFilter
{
    public ItemStackSet() {
        super(ItemStack.field_190927_a);
    }
    
    public ItemStackSet with(final ItemStack... items) {
        for (final ItemStack item : items) {
            this.add(item);
        }
        return this;
    }
    
    public ItemStackSet with(final Item... items) {
        for (final Item item : items) {
            this.add(ItemStackMap.wildcard(item));
        }
        return this;
    }
    
    public ItemStackSet with(final Block... blocks) {
        for (final Block block : blocks) {
            this.add(ItemStackMap.wildcard(Item.func_150898_a(block)));
        }
        return this;
    }
    
    public void add(final ItemStack item) {
        this.put(item, item);
    }
    
    public boolean contains(final ItemStack item) {
        return !this.get(item).func_190926_b();
    }
    
    public boolean containsAll(final Item item) {
        return !this.get(ItemStackMap.wildcard(item)).func_190926_b();
    }
    
    public boolean matches(final ItemStack item) {
        return this.contains(item);
    }
    
    public static ItemStackSet of(final Block... blocks) {
        return new ItemStackSet().with(blocks);
    }
    
    public static ItemStackSet of(final Item... items) {
        return new ItemStackSet().with(items);
    }
    
    public static ItemStackSet of(final ItemStack... items) {
        return new ItemStackSet().with(items);
    }
}
