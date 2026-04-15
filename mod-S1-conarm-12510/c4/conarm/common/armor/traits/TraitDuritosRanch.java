// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitDuritosRanch extends AbstractArmorTrait
{
    public TraitDuritosRanch() {
        super("duritos_ranch", TextFormatting.LIGHT_PURPLE);
    }
    
    @Override
    public int onArmorDamage(final ItemStack armor, final DamageSource source, final int damage, final int newDamage, final EntityPlayer player, final int slot) {
        final float rand = TraitDuritosRanch.random.nextFloat();
        if (rand < 0.1f) {
            return newDamage + damage;
        }
        if (rand < 0.5f) {
            return Math.max(0, newDamage - damage);
        }
        return super.onArmorDamage(armor, source, damage, newDamage, player, slot);
    }
}
