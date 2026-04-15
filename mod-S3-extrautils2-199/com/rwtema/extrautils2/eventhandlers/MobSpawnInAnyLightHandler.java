// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.world.EnumDifficulty;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.common.MinecraftForge;

public class MobSpawnInAnyLightHandler
{
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)MobSpawnInAnyLightHandler.class);
    }
    
    @SubscribeEvent
    public static void check(final LivingSpawnEvent.CheckSpawn spawnEvent) {
        final EntityLivingBase entityLiving = spawnEvent.getEntityLiving();
        if (entityLiving.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL || !(entityLiving instanceof EntityMob)) {
            return;
        }
        final EntityMob mob = (EntityMob)entityLiving;
        final IBlockState iblockstate = mob.field_70170_p.func_180495_p(new BlockPos((Entity)mob).func_177977_b());
        if (!iblockstate.func_189884_a((Entity)mob)) {
            return;
        }
        if (mob.func_70058_J()) {
            spawnEvent.setResult(Event.Result.ALLOW);
        }
    }
}
