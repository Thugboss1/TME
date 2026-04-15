// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitCheap extends AbstractArmorTrait
{
    public TraitCheap() {
        super("cheap", TextFormatting.DARK_GRAY);
    }
    
    @Override
    public int onArmorHeal(final ItemStack armor, final DamageSource source, final int amount, final int newAmount, final EntityPlayer player, final int slot) {
        return newAmount + amount * 5 / 100;
    }
}
