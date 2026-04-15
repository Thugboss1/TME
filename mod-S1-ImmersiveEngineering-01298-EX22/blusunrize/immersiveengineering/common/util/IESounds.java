// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import java.util.HashSet;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketSoundEffect;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.Entity;
import java.util.Iterator;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import java.util.Set;

public class IESounds
{
    static Set<SoundEvent> registeredEvents;
    public static SoundEvent metalpress_piston;
    public static SoundEvent metalpress_smash;
    public static SoundEvent birthdayParty;
    public static SoundEvent revolverFire;
    public static SoundEvent revolverFireThump;
    public static SoundEvent revolverReload;
    public static SoundEvent spray;
    public static SoundEvent sprayFire;
    public static SoundEvent chargeFast;
    public static SoundEvent chargeSlow;
    public static SoundEvent spark;
    public static SoundEvent railgunFire;
    public static SoundEvent tesla;
    public static SoundEvent crusher;
    public static SoundEvent dieselGenerator;
    public static SoundEvent direSwitch;
    public static SoundEvent chute;
    
    private static SoundEvent registerSound(final String name) {
        final ResourceLocation location = new ResourceLocation("immersiveengineering", name);
        final SoundEvent event = new SoundEvent(location);
        IESounds.registeredEvents.add((SoundEvent)event.setRegistryName(location));
        return event;
    }
    
    public static void init() {
        for (final SoundEvent event : IESounds.registeredEvents) {
            ForgeRegistries.SOUND_EVENTS.register((IForgeRegistryEntry)event);
        }
    }
    
    public static void PlaySoundForPlayer(final Entity player, final SoundEvent sound, final float volume, final float pitch) {
        if (player instanceof EntityPlayerMP) {
            ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketSoundEffect(sound, player.func_184176_by(), player.field_70165_t, player.field_70163_u, player.field_70161_v, volume, pitch));
        }
    }
    
    static {
        IESounds.registeredEvents = new HashSet<SoundEvent>();
        IESounds.metalpress_piston = registerSound("metalPressPiston");
        IESounds.metalpress_smash = registerSound("metalPressSmash");
        IESounds.birthdayParty = registerSound("birthdayParty");
        IESounds.revolverFire = registerSound("revolverFire");
        IESounds.revolverFireThump = registerSound("revolverFireThump");
        IESounds.revolverReload = registerSound("revolverReload");
        IESounds.spray = registerSound("spray");
        IESounds.sprayFire = registerSound("spray_fire");
        IESounds.chargeFast = registerSound("chargeFast");
        IESounds.chargeSlow = registerSound("chargeSlow");
        IESounds.spark = registerSound("spark");
        IESounds.railgunFire = registerSound("railgunFire");
        IESounds.tesla = registerSound("tesla");
        IESounds.crusher = registerSound("crusher");
        IESounds.dieselGenerator = registerSound("dieselGenerator");
        IESounds.direSwitch = registerSound("direSwitch");
        IESounds.chute = registerSound("chute");
    }
}
