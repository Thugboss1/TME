// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.common.armor.traits;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import c4.conarm.common.armor.utils.ArmorHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.common.MinecraftForge;
import c4.conarm.lib.traits.AbstractArmorTrait;

public class TraitBlessed extends AbstractArmorTrait
{
    private static final float MODIFIER = 0.2f;
    
    public TraitBlessed() {
        super("blessed", 16777215);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @SubscribeEvent
    public void onLivingHurt(final LivingHurtEvent evt) {
        if (evt.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)evt.getEntityLiving();
            if (evt.getSource().func_76364_f() instanceof EntityLivingBase) {
                final EntityLivingBase entity = (EntityLivingBase)evt.getSource().func_76364_f();
                if (entity.func_70662_br()) {
                    final int level = (int)ArmorHelper.getArmorAbilityLevel(player, this.getModifierIdentifier());
                    if (level > 0) {
                        entity.func_70690_d(new PotionEffect(MobEffects.field_76437_t, 100 * level, level - 1));
                    }
                }
            }
        }
    }
}
