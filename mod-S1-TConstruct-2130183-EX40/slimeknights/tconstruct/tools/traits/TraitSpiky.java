// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.traits;

import slimeknights.tconstruct.shared.client.ParticleEffect;
import slimeknights.tconstruct.tools.TinkerTools;
import slimeknights.tconstruct.library.modifiers.Modifier;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.DamageSource;
import slimeknights.tconstruct.library.utils.ToolHelper;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.text.TextFormatting;
import slimeknights.tconstruct.library.traits.AbstractTrait;

public class TraitSpiky extends AbstractTrait
{
    public TraitSpiky() {
        super("spiky", TextFormatting.DARK_GREEN);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public void onPlayerHurt(final ItemStack tool, final EntityPlayer player, final EntityLivingBase attacker, final LivingHurtEvent event) {
        this.dealSpikyDamage(false, tool, player, (Entity)attacker, event);
    }
    
    @Override
    public void onBlock(final ItemStack tool, final EntityPlayer player, final LivingHurtEvent event) {
        final Entity target = event.getSource().func_76346_g();
        this.dealSpikyDamage(true, tool, player, target, event);
    }
    
    private void dealSpikyDamage(final boolean isBlocking, final ItemStack tool, final EntityPlayer player, final Entity target, final LivingHurtEvent event) {
        if (target instanceof EntityLivingBase && target.func_70089_S() && target != player && !this.isThornsDamage(event.getSource())) {
            float damage = ToolHelper.getActualDamage(tool, (EntityLivingBase)player);
            if (!isBlocking) {
                damage /= 2.0f;
            }
            final EntityDamageSource damageSource = new EntityDamageSource(DamageSource.field_76367_g.field_76373_n, (Entity)player);
            damageSource.func_76348_h();
            damageSource.func_151518_m();
            damageSource.func_180138_v();
            final int oldHurtResistantTime = target.field_70172_ad;
            if (Modifier.attackEntitySecondary((DamageSource)damageSource, damage, target, true, false)) {
                TinkerTools.proxy.spawnEffectParticle(ParticleEffect.Type.HEART_CACTUS, target, 1);
            }
            target.field_70172_ad = oldHurtResistantTime;
        }
    }
    
    private boolean isThornsDamage(final DamageSource damageSource) {
        return damageSource instanceof EntityDamageSource && ((EntityDamageSource)damageSource).func_180139_w();
    }
}
