// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.world.WorldType;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.common.MinecraftForge;

public class SlimeSpawnHandler
{
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new SlimeSpawnHandler());
    }
    
    @SubscribeEvent
    public void preventSlime(final LivingSpawnEvent.CheckSpawn event) {
        final Entity entity = event.getEntity();
        if (!(entity instanceof EntitySlime)) {
            return;
        }
        final World worldObj = entity.field_70170_p;
        if (worldObj != null && worldObj.func_175624_G() == WorldType.field_77138_c) {
            event.setResult(Event.Result.DENY);
        }
    }
}
