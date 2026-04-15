// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting;

import java.util.Iterator;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraft.tileentity.TileEntityFurnace;
import com.rwtema.extrautils2.compatibility.StackHelper;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;

public class BurnList
{
    private static List<ItemStack> stacks;
    
    public static List<ItemStack> getStacks(final boolean incLava) {
        if (BurnList.stacks == null) {
            final ArrayList<ItemStack> list = new ArrayList<ItemStack>();
            for (final Item item : Item.field_150901_e) {
                if (!incLava && item == Items.field_151129_at) {
                    continue;
                }
                for (final ItemStack itemStack : ExtraUtils2.proxy.getSubItems(item)) {
                    if (StackHelper.isNonNull(itemStack) && TileEntityFurnace.func_145952_a(itemStack) > 0) {
                        list.add(itemStack.func_77946_l());
                    }
                }
            }
            BurnList.stacks = (List<ItemStack>)ImmutableList.copyOf((Collection)list);
        }
        return BurnList.stacks;
    }
}
