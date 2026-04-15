// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.audio;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.ISound;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.audio.PositionedSound;

@SideOnly(Side.CLIENT)
public class SoundBase extends PositionedSound
{
    public SoundBase(final SoundEvent sound, final SoundCategory category) {
        this(sound, category, 0.0f);
    }
    
    public SoundBase(final SoundEvent sound, final SoundCategory category, final float volume) {
        this(sound, category, volume, 0.0f);
    }
    
    public SoundBase(final SoundEvent sound, final SoundCategory category, final float volume, final float pitch) {
        this(sound, category, volume, pitch, false, 0);
    }
    
    public SoundBase(final SoundEvent sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay) {
        this(sound.func_187503_a(), category, volume, pitch, repeat, repeatDelay, 0.0, 0.0, 0.0, ISound.AttenuationType.NONE);
    }
    
    public SoundBase(final SoundEvent sound, final SoundCategory category, final float volume, final float pitch, final double x, final double y, final double z) {
        this(sound, category, volume, pitch, false, 0, x, y, z);
    }
    
    public SoundBase(final SoundEvent sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay, final double x, final double y, final double z) {
        this(sound.func_187503_a(), category, volume, pitch, repeat, repeatDelay, x, y, z, ISound.AttenuationType.LINEAR);
    }
    
    public SoundBase(final String sound, final SoundCategory category) {
        this(sound, category, 0.0f);
    }
    
    public SoundBase(final String sound, final SoundCategory category, final float volume) {
        this(sound, category, volume, 0.0f);
    }
    
    public SoundBase(final String sound, final SoundCategory category, final float volume, final float pitch) {
        this(sound, category, volume, pitch, false, 0);
    }
    
    public SoundBase(final String sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay) {
        this(sound, category, volume, pitch, repeat, repeatDelay, 0.0, 0.0, 0.0, ISound.AttenuationType.NONE);
    }
    
    public SoundBase(final String sound, final SoundCategory category, final float volume, final float pitch, final double x, final double y, final double z) {
        this(sound, category, volume, pitch, false, 0, x, y, z);
    }
    
    public SoundBase(final String sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay, final double x, final double y, final double z) {
        this(sound, category, volume, pitch, repeat, repeatDelay, x, y, z, ISound.AttenuationType.LINEAR);
    }
    
    public SoundBase(final String sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay, final double x, final double y, final double z, final ISound.AttenuationType attenuation) {
        this(new ResourceLocation(sound), category, volume, pitch, repeat, repeatDelay, x, y, z, attenuation);
    }
    
    public SoundBase(final ResourceLocation sound, final SoundCategory category) {
        this(sound, category, 0.0f);
    }
    
    public SoundBase(final ResourceLocation sound, final SoundCategory category, final float volume) {
        this(sound, category, volume, 0.0f);
    }
    
    public SoundBase(final ResourceLocation sound, final SoundCategory category, final float volume, final float pitch) {
        this(sound, category, volume, pitch, false, 0);
    }
    
    public SoundBase(final ResourceLocation sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay) {
        this(sound, category, volume, pitch, repeat, repeatDelay, 0.0, 0.0, 0.0, ISound.AttenuationType.NONE);
    }
    
    public SoundBase(final ResourceLocation sound, final SoundCategory category, final float volume, final float pitch, final double x, final double y, final double z) {
        this(sound, category, volume, pitch, false, 0, x, y, z);
    }
    
    public SoundBase(final ResourceLocation sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay, final double x, final double y, final double z) {
        this(sound, category, volume, pitch, repeat, repeatDelay, x, y, z, ISound.AttenuationType.LINEAR);
    }
    
    public SoundBase(final ResourceLocation sound, final SoundCategory category, final float volume, final float pitch, final boolean repeat, final int repeatDelay, final double x, final double y, final double z, final ISound.AttenuationType attenuation) {
        super(sound, category);
        this.field_147662_b = volume;
        this.field_147663_c = pitch;
        this.field_147659_g = repeat;
        this.field_147665_h = repeatDelay;
        this.field_147660_d = (float)x;
        this.field_147661_e = (float)y;
        this.field_147658_f = (float)z;
        this.field_147666_i = attenuation;
    }
    
    public SoundBase(final SoundBase other) {
        this(other.func_147650_b(), other.field_184368_b, other.field_147662_b, other.field_147663_c, other.field_147659_g, other.field_147665_h, other.field_147660_d, other.field_147661_e, other.field_147658_f, other.field_147666_i);
    }
}
