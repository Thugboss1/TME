// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import biomesoplenty.api.sound.BOPSounds;

public class ModSounds
{
    public static void init() {
        BOPSounds.wasp_ambient = registerSound("entity.biomesoplenty.wasp.ambient");
        BOPSounds.wasp_hurt = registerSound("entity.biomesoplenty.wasp.hurt");
        BOPSounds.records_wanderer = registerSound("records.wanderer");
    }
    
    private static SoundEvent registerSound(final String soundName) {
        final ResourceLocation location = new ResourceLocation("biomesoplenty", soundName);
        final SoundEvent event = new SoundEvent(location);
        event.setRegistryName(location);
        ForgeRegistries.SOUND_EVENTS.register((IForgeRegistryEntry)event);
        return event;
    }
}
