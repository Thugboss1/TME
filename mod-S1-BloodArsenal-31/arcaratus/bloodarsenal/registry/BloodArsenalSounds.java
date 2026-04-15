// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.registry;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;

public class BloodArsenalSounds
{
    public static SoundEvent SOUND_CRIT;
    
    public static void init() {
        BloodArsenalSounds.SOUND_CRIT = registerSound("crit");
    }
    
    private static SoundEvent registerSound(final String name) {
        final SoundEvent soundEvent = new SoundEvent(new ResourceLocation("bloodarsenal", name));
        soundEvent.setRegistryName(name);
        ForgeRegistries.SOUND_EVENTS.register((IForgeRegistryEntry)soundEvent);
        return soundEvent;
    }
}
