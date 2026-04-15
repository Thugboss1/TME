// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitDramatic extends AbstractArmorTrait
{
    private static final float CHANCE = 0.1f;
    
    public TraitDramatic() {
        super("dramatic", 16711680);
    }
    
    @Override
    public float onDamaged(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingDamageEvent evt) {
        if (player.func_110143_aJ() - newDamage <= 0.0f && TraitDramatic.random.nextFloat() <= 0.1f) {
            player.func_70691_i(2.0f);
            evt.setCanceled(true);
        }
        return newDamage;
    }
}
