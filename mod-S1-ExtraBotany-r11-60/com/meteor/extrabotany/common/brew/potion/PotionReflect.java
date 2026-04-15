// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionReflect extends PotionMod
{
    public PotionReflect() {
        super("reflect", false, 4286945, 2);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_188413_j();
    }
    
    @SubscribeEvent
    public void onLivingAttacked(final LivingAttackEvent event) {
        final EntityLivingBase attacked = event.getEntityLiving();
        final DamageSource source = event.getSource();
        if (attacked.func_70644_a(ModPotions.reflect) && source.func_76364_f() != null) {
            final int level = attacked.func_70660_b(ModPotions.reflect).func_76458_c();
            final float dmg = event.getAmount() / Math.max(1, 6 - level);
            source.func_76364_f().func_70097_a(DamageSource.field_76367_g, dmg);
            if (source.func_76364_f() instanceof EntityLivingBase) {
                ExtraBotanyAPI.dealTrueDamage(attacked, (EntityLivingBase)source.func_76364_f(), (float)(level / 4));
            }
        }
    }
}
