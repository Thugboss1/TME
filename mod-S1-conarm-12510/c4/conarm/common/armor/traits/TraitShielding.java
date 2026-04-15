// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitShielding extends AbstractArmorTrait
{
    private static final float MODIFIER = 0.1f;
    
    public TraitShielding() {
        super("shielding", 16777215);
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, float newDamage, final LivingHurtEvent evt) {
        if (source.func_82725_o() || source == DamageSource.field_82727_n) {
            newDamage -= damage * 0.1f;
        }
        return newDamage;
    }
}
