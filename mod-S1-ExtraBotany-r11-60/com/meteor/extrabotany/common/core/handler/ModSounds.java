// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "extrabotany")
public class ModSounds
{
    public static final SoundEvent annoyingflower;
    public static final SoundEvent gaiaMusic3;
    public static final SoundEvent spearsubspace;
    public static final SoundEvent herrscherMusic;
    
    private static SoundEvent makeSoundEvent(final String name) {
        final ResourceLocation loc = new ResourceLocation("extrabotany", name);
        return (SoundEvent)new SoundEvent(loc).setRegistryName(loc);
    }
    
    @SubscribeEvent
    public static void registerSounds(final RegistryEvent.Register<SoundEvent> evt) {
        final IForgeRegistry<SoundEvent> r = (IForgeRegistry<SoundEvent>)evt.getRegistry();
        r.register((IForgeRegistryEntry)ModSounds.annoyingflower);
        r.register((IForgeRegistryEntry)ModSounds.gaiaMusic3);
        r.register((IForgeRegistryEntry)ModSounds.spearsubspace);
        r.register((IForgeRegistryEntry)ModSounds.herrscherMusic);
    }
    
    private ModSounds() {
    }
    
    static {
        annoyingflower = makeSoundEvent("annoyingflower");
        gaiaMusic3 = makeSoundEvent("music.gaia3");
        spearsubspace = makeSoundEvent("spearsubspace");
        herrscherMusic = makeSoundEvent("music.herrscher");
    }
}
