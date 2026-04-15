// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fairies;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.world.World;
import java.util.WeakHashMap;

public class Fairies
{
    static final WeakHashMap<World, List<Fairy>> fairies;
    
    public static void register(final World world, final Fairy fairy) {
        Fairies.fairies.computeIfAbsent(world, world1 -> new LinkedList()).add(fairy);
        fairy.joinedWorld = true;
    }
    
    @SubscribeEvent
    public static void tick(final TickEvent.WorldTickEvent event) {
        final List<Fairy> list = Fairies.fairies.get(event.world);
        if (list != null) {
            final Iterator<Fairy> iterator = list.iterator();
            while (iterator.hasNext()) {
                final Fairy fairy = iterator.next();
                if (fairy.dead) {
                    iterator.remove();
                }
                else {
                    final World world = event.world;
                    if (!(world instanceof WorldServer)) {
                        continue;
                    }
                    ((WorldServer)world).func_175739_a(EnumParticleTypes.REDSTONE, fairy.pos.x, fairy.pos.y, fairy.pos.z, 1, 0.0, 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
    }
    
    static {
        fairies = new WeakHashMap<World, List<Fairy>>();
        MinecraftForge.EVENT_BUS.register((Object)Fairies.class);
    }
}
