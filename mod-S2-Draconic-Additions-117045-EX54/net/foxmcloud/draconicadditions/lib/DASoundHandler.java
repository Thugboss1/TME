// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.lib;

import net.minecraft.init.Bootstrap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import com.brandon3055.draconicevolution.lib.DESoundHandler;

public class DASoundHandler extends DESoundHandler
{
    public static final SoundEvent unplug;
    
    private static SoundEvent getRegisteredSoundEvent(final String id) {
        final SoundEvent soundevent = new SoundEvent(new ResourceLocation(id));
        DASoundHandler.SOUND_EVENTS.put(id, soundevent);
        return soundevent;
    }
    
    static {
        if (!Bootstrap.func_179869_a()) {
            throw new RuntimeException("Accessed Sounds before Bootstrap!");
        }
        unplug = getRegisteredSoundEvent("draconicadditions:unplug");
    }
}
