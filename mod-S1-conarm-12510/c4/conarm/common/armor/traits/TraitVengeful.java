// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraft.potion.Potion;
import net.minecraft.entity.Entity;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitVengeful extends AbstractArmorTrait
{
    private static final float MODIFIER = 0.2f;
    
    public TraitVengeful() {
        super("vengeful", 16711680);
    }
    
    @Override
    public float onHurt(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingHurtEvent evt) {
        final Entity entity = source.func_76346_g();
        if (entity instanceof EntityLivingBase && !(entity instanceof FakePlayer) && TraitVengeful.random.nextFloat() < 0.15f) {
            Potion potion = null;
            switch (TraitVengeful.random.nextInt(4)) {
                case 0: {
                    potion = MobEffects.field_76436_u;
                    break;
                }
                case 1: {
                    potion = MobEffects.field_76421_d;
                    break;
                }
                case 2: {
                    potion = MobEffects.field_82731_v;
                    break;
                }
                case 3: {
                    potion = MobEffects.field_76437_t;
                    break;
                }
                default: {
                    potion = MobEffects.field_76436_u;
                    break;
                }
            }
            ((EntityLivingBase)source.func_76346_g()).func_70690_d(new PotionEffect(potion, 100, 0));
            ArmorHelper.damageArmor(armor, source, 3, player, EntityLiving.func_184640_d(armor).func_188454_b());
        }
        return super.onHurt(armor, player, source, damage, newDamage, evt);
    }
}
