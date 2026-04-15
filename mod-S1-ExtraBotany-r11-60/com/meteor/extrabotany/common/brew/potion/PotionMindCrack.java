// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.IMob;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionMindCrack extends PotionMod
{
    public PotionMindCrack() {
        super("mindcrack", true, 9109643, 0);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_188413_j();
    }
    
    @SubscribeEvent
    public void onMobUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (!(event.getEntityLiving() instanceof IMob)) {
            return;
        }
        if (event.getEntityLiving() instanceof EntityLiving) {
            final EntityLiving mob = (EntityLiving)event.getEntityLiving();
            if (mob.getEntityData().func_74762_e("freezeTime") > 0) {
                mob.getEntityData().func_74768_a("freezeTime", mob.getEntityData().func_74762_e("freezeTime") - 1);
                event.setCanceled(true);
            }
        }
    }
}
