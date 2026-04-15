// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLiving;
import slimeknights.tconstruct.shared.client.ParticleEffect;
import slimeknights.tconstruct.tools.TinkerTools;
import net.minecraft.entity.Entity;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitSpiny extends AbstractArmorTrait
{
    private static final float CHANCE = 0.3f;
    
    public TraitSpiny() {
        super("spiny", TextFormatting.DARK_GREEN);
    }
    
    @Override
    public float onDamaged(final ItemStack armor, final EntityPlayer player, final DamageSource source, final float damage, final float newDamage, final LivingDamageEvent evt) {
        if (source.func_76364_f() instanceof EntityLivingBase && TraitSpiny.random.nextFloat() < 0.3f) {
            this.damageEntityBySpines(armor, player, (EntityLivingBase)source.func_76364_f());
        }
        return super.onDamaged(armor, player, source, damage, newDamage, evt);
    }
    
    private void damageEntityBySpines(final ItemStack armor, final EntityPlayer player, final EntityLivingBase target) {
        final EntityDamageSource damageSource = new EntityDamageSource(DamageSource.field_76367_g.field_76373_n, (Entity)player);
        damageSource.func_76348_h();
        damageSource.func_151518_m();
        damageSource.func_180138_v();
        final int oldHurtResistantTime = target.field_70172_ad;
        int armorDamage = 1;
        final int attackDamage = TraitSpiny.random.nextInt(4) + 1;
        if (attackEntitySecondary((DamageSource)damageSource, (float)attackDamage, (Entity)target, true, false, false)) {
            TinkerTools.proxy.spawnEffectParticle(ParticleEffect.Type.HEART_CACTUS, (Entity)target, 1);
            armorDamage = 3;
        }
        ArmorHelper.damageArmor(armor, (DamageSource)damageSource, armorDamage, player, EntityLiving.func_184640_d(armor).func_188454_b());
        target.field_70172_ad = oldHurtResistantTime;
    }
}
