// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitFeatherweight extends AbstractArmorTrait
{
    private static final float MODIFIER = 0.1f;
    
    public TraitFeatherweight() {
        super("featherweight", 6750207);
    }
    
    @Override
    public float onDamaged(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, float newDamage, final LivingDamageEvent evt) {
        if (source == DamageSource.field_76379_h) {
            newDamage -= damage * 0.1f;
        }
        return newDamage;
    }
}
