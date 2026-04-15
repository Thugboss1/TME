// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionEternity extends PotionMod
{
    public PotionEternity() {
        super("eternity", false, 14329120, 1);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_188413_j();
    }
    
    @SubscribeEvent
    public void onUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving().func_70644_a(ModPotions.eternity) && event.getEntityLiving().func_70660_b(ModPotions.eternity).func_76459_b() < 115) {
            event.getEntityLiving().field_70181_x = 0.0;
            final EntityLivingBase entityLiving = event.getEntityLiving();
            entityLiving.field_70159_w *= 0.25;
            final EntityLivingBase entityLiving2 = event.getEntityLiving();
            entityLiving2.field_70179_y *= 0.25;
        }
    }
    
    @SubscribeEvent
    public void onDamageTaken(final LivingHurtEvent event) {
        if (!(event.getEntityLiving() instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
        if (player.func_70644_a(ModPotions.eternity)) {
            event.setAmount(0.0f);
        }
    }
}
