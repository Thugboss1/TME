// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import thaumcraft.common.lib.potions.PotionInfectiousVisExhaust;
import com.verdantartifice.thaumicwonders.common.misc.FluxExplosion;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicwonders")
public class WorldEvents
{
    @SubscribeEvent
    public static void onExplosionDetonate(final ExplosionEvent.Detonate event) {
        if (event.getExplosion() instanceof FluxExplosion) {
            final PotionEffect effect = new PotionEffect(PotionInfectiousVisExhaust.instance, 1200, 2);
            for (final Entity entity : event.getAffectedEntities()) {
                if (entity instanceof EntityLivingBase) {
                    final EntityLivingBase elb = (EntityLivingBase)entity;
                    try {
                        elb.func_70690_d(effect);
                    }
                    catch (final Exception ex) {}
                }
            }
        }
    }
}
