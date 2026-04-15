// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import net.minecraft.init.Bootstrap;
import java.util.HashMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.draconicevolution.network.PacketPlaySound;
import com.brandon3055.draconicevolution.DraconicEvolution;
import codechicken.lib.reflect.ReflectionManager;
import net.minecraft.util.SoundCategory;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.util.ResourceLocation;
import codechicken.lib.reflect.ObfMapping;
import net.minecraft.util.SoundEvent;
import java.util.Map;

public class DESoundHandler
{
    public static final Map<String, SoundEvent> SOUND_EVENTS;
    public static final SoundEvent energyBolt;
    public static final SoundEvent fusionComplete;
    public static final SoundEvent fusionRotation;
    public static final SoundEvent charge;
    public static final SoundEvent discharge;
    public static final SoundEvent boom;
    public static final SoundEvent beam;
    public static final SoundEvent portal;
    public static final SoundEvent shieldUp;
    public static final SoundEvent fusionExplosion;
    public static final SoundEvent chaosChamberAmbient;
    public static final SoundEvent coreSound;
    public static final SoundEvent shieldStrike;
    public static final SoundEvent electricBuzz;
    public static final SoundEvent sunDialEffect;
    public static ObfMapping soundNameMapping;
    
    private static SoundEvent getRegisteredSoundEvent(final String id) {
        final SoundEvent soundevent = new SoundEvent(new ResourceLocation(id));
        if (soundevent == null) {
            throw new IllegalStateException("Invalid Sound requested: " + id);
        }
        DESoundHandler.SOUND_EVENTS.put(id, soundevent);
        return soundevent;
    }
    
    public static SoundEvent getSound(final String id) {
        if (DESoundHandler.SOUND_EVENTS.containsKey(id)) {
            return DESoundHandler.SOUND_EVENTS.get(id);
        }
        if (SoundEvent.field_187505_a.func_148741_d((Object)ResourceHelperDE.getResourceRAW(id))) {
            return (SoundEvent)SoundEvent.field_187505_a.func_82594_a((Object)ResourceHelperDE.getResourceRAW(id));
        }
        return null;
    }
    
    public static void playSoundFromServer(final World world, final Vec3D pos, final SoundEvent soundIn, final SoundCategory category, final float volume, final float pitch, final boolean distanceDelay, final double range) {
        playSoundFromServer(world, pos.x, pos.y, pos.z, soundIn, category, volume, pitch, distanceDelay, range);
    }
    
    public static void playSoundFromServer(final World world, final double x, final double y, final double z, final SoundEvent soundIn, final SoundCategory category, final float volume, final float pitch, final boolean distanceDelay, final double range) {
        final ResourceLocation soundName = (ResourceLocation)ReflectionManager.getField(DESoundHandler.soundNameMapping, (Object)soundIn, (Class)ResourceLocation.class);
        if (soundName != null) {
            final String soundId = soundName.toString();
            final String categoryName = category.func_187948_a();
            DraconicEvolution.network.sendToAllAround((IMessage)new PacketPlaySound(x, y, z, soundId, categoryName, volume, pitch, distanceDelay), new NetworkRegistry.TargetPoint(world.field_73011_w.getDimension(), x, y, z, range));
        }
    }
    
    static {
        SOUND_EVENTS = new HashMap<String, SoundEvent>();
        DESoundHandler.soundNameMapping = new ObfMapping("net/minecraft/util/SoundEvent", "field_187506_b");
        if (!Bootstrap.func_179869_a()) {
            throw new RuntimeException("Accessed Sounds before Bootstrap!");
        }
        energyBolt = getRegisteredSoundEvent("draconicevolution:energy_bolt");
        fusionComplete = getRegisteredSoundEvent("draconicevolution:fusion_complete");
        fusionRotation = getRegisteredSoundEvent("draconicevolution:fusion_rotation");
        charge = getRegisteredSoundEvent("draconicevolution:charge");
        discharge = getRegisteredSoundEvent("draconicevolution:discharge");
        boom = getRegisteredSoundEvent("draconicevolution:boom");
        beam = getRegisteredSoundEvent("draconicevolution:beam");
        portal = getRegisteredSoundEvent("draconicevolution:portal");
        shieldUp = getRegisteredSoundEvent("draconicevolution:shield_up");
        fusionExplosion = getRegisteredSoundEvent("draconicevolution:fusion_explosion");
        chaosChamberAmbient = getRegisteredSoundEvent("draconicevolution:chaos_chamber_ambient");
        coreSound = getRegisteredSoundEvent("draconicevolution:core_sound");
        shieldStrike = getRegisteredSoundEvent("draconicevolution:shield_strike");
        electricBuzz = getRegisteredSoundEvent("draconicevolution:electric_buzz");
        sunDialEffect = getRegisteredSoundEvent("draconicevolution:sun_dial_effect");
    }
}
