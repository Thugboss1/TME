// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.init;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.SoundEvent;

public class TDSounds
{
    public static final TDSounds INSTANCE;
    public static SoundEvent ductTransportWoosh;
    
    private TDSounds() {
    }
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)TDSounds.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerSounds(final RegistryEvent.Register<SoundEvent> event) {
        TDSounds.ductTransportWoosh = registerSoundEvent("duct_transport_woosh");
    }
    
    private static SoundEvent registerSoundEvent(final String id) {
        final SoundEvent sound = new SoundEvent(new ResourceLocation("thermaldynamics:" + id));
        sound.setRegistryName(id);
        ForgeRegistries.SOUND_EVENTS.register((IForgeRegistryEntry)sound);
        return sound;
    }
    
    static {
        INSTANCE = new TDSounds();
    }
}
