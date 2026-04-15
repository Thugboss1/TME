// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.SoundEvent;

public final class MekanismSounds
{
    public static SoundEvent BEEP;
    public static SoundEvent CLICK;
    public static SoundEvent DING;
    public static SoundEvent ERROR;
    public static SoundEvent GAS_MASK;
    public static SoundEvent HYDRAULIC;
    public static SoundEvent POP;
    public static SoundEvent SUCCESS;
    public static SoundEvent CJ_EASTER_EGG;
    
    public static void register(final IForgeRegistry<SoundEvent> registry) {
        MekanismSounds.BEEP = registerSound(registry, "etc.Beep");
        MekanismSounds.CLICK = registerSound(registry, "etc.Click");
        MekanismSounds.DING = registerSound(registry, "etc.Ding");
        MekanismSounds.ERROR = registerSound(registry, "etc.Error");
        MekanismSounds.GAS_MASK = registerSound(registry, "etc.GasMask");
        MekanismSounds.HYDRAULIC = registerSound(registry, "etc.Hydraulic");
        MekanismSounds.POP = registerSound(registry, "etc.Pop");
        MekanismSounds.SUCCESS = registerSound(registry, "etc.Success");
        MekanismSounds.CJ_EASTER_EGG = registerSound(registry, "etc.cj");
    }
    
    public static SoundEvent registerSound(final IForgeRegistry<SoundEvent> registry, final String soundName) {
        final ResourceLocation soundID = new ResourceLocation("mekanism", soundName);
        final SoundEvent event = (SoundEvent)new SoundEvent(soundID).setRegistryName(soundID);
        registry.register((IForgeRegistryEntry)event);
        return event;
    }
}
