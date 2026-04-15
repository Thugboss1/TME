// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.helpers;

import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.init.SoundEvents;
import cofh.core.audio.SoundBase;
import net.minecraft.util.SoundCategory;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.SoundHandler;

public class SoundHelper
{
    public static final SoundHandler soundManager;
    
    private SoundHelper() {
    }
    
    public static void playSound(final Object sound) {
        if (sound instanceof ISound) {
            SoundHelper.soundManager.func_147682_a((ISound)sound);
        }
    }
    
    public static void playSound(final ISound sound) {
        SoundHelper.soundManager.func_147682_a(sound);
    }
    
    public static void playSound(final String soundName, final SoundCategory category, final float x, final float y, final float z, final float volume, final float pitch) {
        SoundHelper.soundManager.func_147682_a((ISound)new SoundBase(soundName, category, volume, pitch, x, y, z));
    }
    
    public static void playClickSound(final float pitch) {
        playClickSound(0.3f, pitch);
    }
    
    public static void playClickSound(final float volume, final float pitch) {
        SoundHelper.soundManager.func_147682_a((ISound)new SoundBase(SoundEvents.field_187909_gi, SoundCategory.MASTER, 0.3f, pitch));
    }
    
    static {
        soundManager = FMLClientHandler.instance().getClient().func_147118_V();
    }
}
