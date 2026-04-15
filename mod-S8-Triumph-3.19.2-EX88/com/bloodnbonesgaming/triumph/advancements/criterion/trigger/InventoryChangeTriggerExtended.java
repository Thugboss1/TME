// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.advancements.criterion.trigger;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import java.util.HashMap;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.ItemPredicate;
import java.util.Map;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;

public class InventoryChangeTriggerExtended extends InventoryChangeTrigger.Instance
{
    private final Map<ItemPredicate, MinMaxBounds> items;
    
    public InventoryChangeTriggerExtended(final MinMaxBounds occupied, final MinMaxBounds full, final MinMaxBounds empty, final Map<ItemPredicate, MinMaxBounds> items) {
        super(occupied, full, empty, (ItemPredicate[])null);
        this.items = items;
    }
    
    public boolean func_192265_a(final InventoryPlayer inventory) {
        int i = 0;
        int j = 0;
        int k = 0;
        final Map<ItemPredicate, Integer> map = new HashMap<ItemPredicate, Integer>();
        for (int l = 0; l < inventory.func_70302_i_(); ++l) {
            final ItemStack itemstack = inventory.func_70301_a(l);
            if (itemstack.func_190926_b()) {
                ++j;
            }
            else {
                ++k;
                if (itemstack.func_190916_E() >= itemstack.func_77976_d()) {
                    ++i;
                }
                for (final Map.Entry<ItemPredicate, MinMaxBounds> entry : this.items.entrySet()) {
                    final ItemPredicate predicate = entry.getKey();
                    if (predicate.func_192493_a(itemstack)) {
                        Integer count = map.get(predicate);
                        if (count == null) {
                            count = 0;
                        }
                        count += itemstack.func_190916_E();
                        map.put(predicate, count);
                    }
                }
            }
        }
        final ItemStack itemstack2 = inventory.func_70445_o();
        if (itemstack2.func_190926_b()) {
            ++j;
        }
        else {
            ++k;
            if (itemstack2.func_190916_E() >= itemstack2.func_77976_d()) {
                ++i;
            }
            for (final Map.Entry<ItemPredicate, MinMaxBounds> entry2 : this.items.entrySet()) {
                final ItemPredicate predicate2 = entry2.getKey();
                if (predicate2.func_192493_a(itemstack2)) {
                    Integer count2 = map.get(predicate2);
                    if (count2 == null) {
                        count2 = 0;
                    }
                    count2 += itemstack2.func_190916_E();
                    map.put(predicate2, count2);
                }
            }
        }
        if (!this.field_192267_b.func_192514_a((float)i)) {
            return false;
        }
        if (!this.field_192268_c.func_192514_a((float)j)) {
            return false;
        }
        if (!this.field_192266_a.func_192514_a((float)k)) {
            return false;
        }
        for (final Map.Entry<ItemPredicate, MinMaxBounds> entry3 : this.items.entrySet()) {
            final Integer count3 = map.get(entry3.getKey());
            if (count3 == null || !entry3.getValue().func_192514_a((float)count3)) {
                return false;
            }
        }
        return true;
    }
}
