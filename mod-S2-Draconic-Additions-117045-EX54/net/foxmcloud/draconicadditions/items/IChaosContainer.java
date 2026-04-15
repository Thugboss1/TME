// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.items;

import net.minecraft.client.resources.I18n;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import net.minecraft.item.ItemStack;

public interface IChaosContainer
{
    default int addChaos(final ItemStack stack, final int chaos) {
        final int chaosToAdd = Math.min(this.getMaxChaos(stack) - this.getChaos(stack), chaos);
        ItemNBTHelper.setInteger(stack, "chaos", ItemNBTHelper.getInteger(stack, "chaos", 0) + chaosToAdd);
        return chaos - chaosToAdd;
    }
    
    default int removeChaos(final ItemStack stack, final int chaos) {
        final int chaosToRemove = Math.min(this.getChaos(stack), chaos);
        ItemNBTHelper.setInteger(stack, "chaos", ItemNBTHelper.getInteger(stack, "chaos", 0) - chaosToRemove);
        return chaosToRemove;
    }
    
    default int getChaos(final ItemStack stack) {
        return ItemNBTHelper.getInteger(stack, "chaos", 0);
    }
    
    default int getMaxChaos(final ItemStack stack) {
        return 1000;
    }
    
    default String getChaosInfo(final ItemStack stack) {
        return I18n.func_135052_a("info.da.storedchaos.txt", new Object[0]) + ": " + this.getChaos(stack) + " / " + this.getMaxChaos(stack) + " B";
    }
}
