// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.util;

import net.minecraft.inventory.IInventory;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class ItemStackList extends NonNullList<ItemStack>
{
    protected ItemStackList() {
        this(new ArrayList<ItemStack>());
    }
    
    protected ItemStackList(final List<ItemStack> delegate) {
        super((List)delegate, (Object)ItemStack.field_190927_a);
    }
    
    public static ItemStackList create() {
        return new ItemStackList();
    }
    
    public static ItemStackList withSize(final int size) {
        final ItemStack[] aobject = new ItemStack[size];
        Arrays.fill(aobject, ItemStack.field_190927_a);
        return new ItemStackList(Arrays.asList(aobject));
    }
    
    public static ItemStackList of(final ItemStack... element) {
        final ItemStackList itemStackList = create();
        itemStackList.addAll((Collection)Arrays.asList(element));
        return itemStackList;
    }
    
    public static ItemStackList of(final Collection<ItemStack> boringList) {
        final ItemStackList itemStackList = create();
        itemStackList.addAll((Collection)boringList);
        return itemStackList;
    }
    
    public static ItemStackList of(final IInventory inventory) {
        final ItemStackList itemStackList = withSize(inventory.func_70302_i_());
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            itemStackList.add((Object)inventory.func_70301_a(i));
        }
        return itemStackList;
    }
    
    public boolean hasItem(final int index) {
        return index >= 0 && index < this.size() && !((ItemStack)this.get(index)).func_190926_b();
    }
    
    public void setEmpty(final int index) {
        if (index >= 0 && index < this.size()) {
            this.set(index, (Object)ItemStack.field_190927_a);
        }
    }
    
    public ItemStackList copy(final boolean fixed) {
        final ItemStackList copy = fixed ? withSize(this.size()) : create();
        for (int i = 0; i < this.size(); ++i) {
            copy.set(i, this.get(i));
        }
        return copy;
    }
    
    public ItemStackList deepCopy(final boolean fixed) {
        final ItemStackList copy = fixed ? withSize(this.size()) : create();
        for (int i = 0; i < this.size(); ++i) {
            copy.set(i, (Object)((ItemStack)this.get(i)).func_77946_l());
        }
        return copy;
    }
}
