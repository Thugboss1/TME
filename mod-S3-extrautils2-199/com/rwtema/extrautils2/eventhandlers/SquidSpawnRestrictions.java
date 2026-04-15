// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;

public class SquidSpawnRestrictions
{
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void denySquidSpawn(final LivingSpawnEvent.CheckSpawn event) {
        if (event.getResult() != Event.Result.DEFAULT) {
            return;
        }
        if (event.getEntity() instanceof EntitySquid) {
            final World world = event.getWorld();
            final BlockPos pos = new BlockPos((double)event.getX(), (double)event.getY(), (double)event.getZ());
            for (final BlockPos.MutableBlockPos blockPos : BlockPos.func_177975_b(pos.func_177982_a(-1, -1, -1), pos.func_177982_a(1, 1, 1))) {
                final TileEntity entity = world.func_175625_s((BlockPos)blockPos);
                if (entity != null) {
                    event.setResult(Event.Result.DENY);
                }
            }
        }
    }
}
