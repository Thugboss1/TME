// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.init;

import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.SoundEvent;

public class TESounds
{
    public static final TESounds INSTANCE;
    public static SoundEvent machineFurnace;
    public static SoundEvent machinePulverizer;
    public static SoundEvent machineSawmill;
    public static SoundEvent machineSmelter;
    public static SoundEvent machineCrucible;
    public static SoundEvent machineTransposer;
    public static SoundEvent deviceWaterGen;
    
    private TESounds() {
    }
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)TESounds.INSTANCE);
    }
    
    @SubscribeEvent
    public void registerSounds(final RegistryEvent.Register<SoundEvent> event) {
        TESounds.machineFurnace = registerSoundEvent("machine_furnace");
        TESounds.machinePulverizer = registerSoundEvent("machine_pulverizer");
        TESounds.machineSawmill = registerSoundEvent("machine_sawmill");
        TESounds.machineSmelter = registerSoundEvent("machine_smelter");
        TESounds.machineCrucible = registerSoundEvent("machine_crucible");
        TESounds.machineTransposer = registerSoundEvent("machine_transposer");
        TESounds.deviceWaterGen = registerSoundEvent("device_water_gen");
    }
    
    private static SoundEvent registerSoundEvent(final String id) {
        final SoundEvent sound = new SoundEvent(new ResourceLocation("thermalexpansion:" + id));
        sound.setRegistryName(id);
        ForgeRegistries.SOUND_EVENTS.register((IForgeRegistryEntry)sound);
        return sound;
    }
    
    static {
        INSTANCE = new TESounds();
    }
}
