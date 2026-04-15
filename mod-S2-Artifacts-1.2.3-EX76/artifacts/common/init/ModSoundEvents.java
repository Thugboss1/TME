// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.init;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.SoundEvent;

public class ModSoundEvents
{
    public static final SoundEvent FART;
    public static final SoundEvent MIMIC_HURT;
    public static final SoundEvent MIMIC_DEATH;
    public static final SoundEvent MIMIC_OPEN;
    public static final SoundEvent MIMIC_CLOSE;
    
    public static void registerSoundEvents(final IForgeRegistry<SoundEvent> registry) {
        registry.register((IForgeRegistryEntry)ModSoundEvents.FART);
        registry.register((IForgeRegistryEntry)ModSoundEvents.MIMIC_CLOSE);
        registry.register((IForgeRegistryEntry)ModSoundEvents.MIMIC_OPEN);
        registry.register((IForgeRegistryEntry)ModSoundEvents.MIMIC_HURT);
        registry.register((IForgeRegistryEntry)ModSoundEvents.MIMIC_DEATH);
    }
    
    static {
        FART = (SoundEvent)new SoundEvent(new ResourceLocation("artifacts", "fart")).setRegistryName("fart");
        MIMIC_HURT = (SoundEvent)new SoundEvent(new ResourceLocation("artifacts", "mimic.hurt")).setRegistryName("mimic.hurt");
        MIMIC_DEATH = (SoundEvent)new SoundEvent(new ResourceLocation("artifacts", "mimic.death")).setRegistryName("mimic.death");
        MIMIC_OPEN = (SoundEvent)new SoundEvent(new ResourceLocation("artifacts", "mimic.open")).setRegistryName("mimic.open");
        MIMIC_CLOSE = (SoundEvent)new SoundEvent(new ResourceLocation("artifacts", "mimic.close")).setRegistryName("mimic.close");
    }
}
