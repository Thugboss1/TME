// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IManaDiscountArmor
{
    @Deprecated
    default float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player) {
        return 0.0f;
    }
    
    default float getDiscount(final ItemStack stack, final int slot, final EntityPlayer player, @Nullable final ItemStack tool) {
        return this.getDiscount(stack, slot, player);
    }
}
