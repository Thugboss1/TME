// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.SoundEvent;

public class TFSounds
{
    public static final TFSounds INSTANCE;
    public static SoundEvent blizzAmbient;
    public static SoundEvent blizzAttack;
    public static SoundEvent blitzAmbient;
    public static SoundEvent blitzAttack;
    public static SoundEvent basalzAmbient;
    public static SoundEvent basalzAttack;
    public static SoundEvent magnetUse;
    
    private TFSounds() {
    }
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)TFSounds.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerSounds(final RegistryEvent.Register<SoundEvent> event) {
        TFSounds.blizzAmbient = registerSoundEvent("mob_blizz_ambient");
        TFSounds.blizzAttack = registerSoundEvent("mob_blizz_attack");
        TFSounds.blitzAmbient = registerSoundEvent("mob_blitz_ambient");
        TFSounds.blitzAttack = registerSoundEvent("mob_blitz_attack");
        TFSounds.basalzAmbient = registerSoundEvent("mob_basalz_ambient");
        TFSounds.basalzAttack = registerSoundEvent("mob_basalz_attack");
        TFSounds.magnetUse = registerSoundEvent("player_magnet_use");
    }
    
    private static SoundEvent registerSoundEvent(final String id) {
        final SoundEvent sound = new SoundEvent(new ResourceLocation("thermalfoundation:" + id));
        sound.setRegistryName(id);
        ForgeRegistries.SOUND_EVENTS.register((IForgeRegistryEntry)sound);
        return sound;
    }
    
    static {
        INSTANCE = new TFSounds();
    }
}
