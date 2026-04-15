// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items;

import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.item.ItemStack;

public interface IChaosItem
{
    default boolean isChaosStable(final ItemStack stack) {
        return ItemNBTHelper.getBoolean(stack, "isStable", false);
    }
    
    default void setChaosStable(final ItemStack stack, final boolean stable) {
        ItemNBTHelper.setBoolean(stack, "isStable", stable);
    }
    
    default String getChaosInfoStable(final ItemStack stack) {
        if (!this.isChaosStable(stack)) {
            return I18n.func_135052_a("item.draconicadditions:chaosItem.lore", new Object[0]);
        }
        return null;
    }
}
