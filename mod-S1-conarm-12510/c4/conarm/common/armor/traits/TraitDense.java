// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitDense extends AbstractArmorTrait
{
    public TraitDense() {
        super("dense", 16777215);
    }
    
    @Override
    public int onArmorDamage(final ItemStack armor, final DamageSource source, final int damage, int newDamage, final EntityPlayer player, final int slot) {
        final float durability = (float)ToolHelper.getCurrentDurability(armor);
        final float maxDurability = (float)ToolHelper.getMaxDurability(armor);
        float chance = 0.75f * (1.0f - durability / maxDurability);
        chance = (float)Math.pow(chance, 3.0);
        if (chance > TraitDense.random.nextFloat()) {
            newDamage -= Math.max(damage / 2, 1);
        }
        return super.onArmorDamage(armor, source, damage, newDamage, player, slot);
    }
}
