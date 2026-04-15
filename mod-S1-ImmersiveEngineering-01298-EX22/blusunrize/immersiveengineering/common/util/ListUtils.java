// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

public final class ListUtils
{
    public static NonNullList<ItemStack> fromItem(final ItemStack itemStack) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        if (itemStack != null) {
            list.add(0, (Object)itemStack);
        }
        return list;
    }
    
    public static NonNullList<ItemStack> fromItems(final ItemStack... itemStack) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (int i = 0; i < itemStack.length; ++i) {
            list.add(i, (Object)((itemStack[i] != null) ? itemStack[i] : ItemStack.field_190927_a));
        }
        return list;
    }
    
    private ListUtils() {
    }
    
    public static NonNullList<ItemStack> fromItems(final List<ItemStack> stackList) {
        final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (final ItemStack itemStack : stackList) {
            list.add((Object)itemStack);
        }
        return list;
    }
}
