// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.item;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;

public interface IEnchantableItem
{
    boolean canEnchant(final ItemStack p0, final Enchantment p1);
}
