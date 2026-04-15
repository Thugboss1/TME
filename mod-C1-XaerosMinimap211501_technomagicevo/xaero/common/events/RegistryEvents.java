// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import xaero.common.effect.Effects;
import net.minecraft.potion.Potion;
import net.minecraftforge.event.RegistryEvent;

public class RegistryEvents
{
    @SubscribeEvent
    public void handleRegisterEffectsEvent(final RegistryEvent.Register<Potion> event) {
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_MINIMAP);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_MINIMAP_HARMFUL);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_MINIMAP_BENEFICIAL);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_RADAR);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_RADAR_HARMFUL);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_RADAR_BENEFICIAL);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_WAYPOINTS);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_WAYPOINTS_HARMFUL);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_WAYPOINTS_BENEFICIAL);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_CAVE_MAPS);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_CAVE_MAPS_HARMFUL);
        event.getRegistry().register((IForgeRegistryEntry)Effects.NO_CAVE_MAPS_BENEFICIAL);
    }
}
