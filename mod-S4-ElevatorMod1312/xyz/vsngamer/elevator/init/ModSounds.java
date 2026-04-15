// 
// Decompiled by Procyon v0.6.0
// 

package xyz.vsngamer.elevator.init;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "elevatorid")
public class ModSounds
{
    public static SoundEvent teleport;
    
    @SubscribeEvent
    public static void registerSound(final RegistryEvent.Register<SoundEvent> e) {
        final ResourceLocation loc = new ResourceLocation("elevatorid", "teleport");
        ModSounds.teleport = (SoundEvent)new SoundEvent(loc).setRegistryName(loc);
        e.getRegistry().register((IForgeRegistryEntry)ModSounds.teleport);
    }
}
