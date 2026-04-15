// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.sound;

import net.minecraft.client.audio.ISound;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.Vec3d;
import java.util.function.Function;
import net.minecraft.client.audio.MovingSound;

public class MovingSoundRecord extends MovingSound
{
    protected Function<Vec3d, Vec3d> tickFunc;
    protected int fadeIn;
    protected int ticks;
    
    public MovingSoundRecord(final SoundEvent sound, final SoundCategory category, final Function<Vec3d, Vec3d> tick) {
        this(sound, category, tick, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f);
    }
    
    public MovingSoundRecord(final SoundEvent sound, final SoundCategory category, final Function<Vec3d, Vec3d> tick, final float x, final float y, final float z) {
        this(sound, category, tick, x, y, z, 1.0f, 1.0f);
    }
    
    public MovingSoundRecord(final SoundEvent sound, final SoundCategory category, final Function<Vec3d, Vec3d> tick, final float x, final float y, final float z, final float soundVolume, final float soundPitch) {
        this(sound, category, tick, x, y, z, soundVolume, soundPitch, false, 0);
    }
    
    public MovingSoundRecord(final SoundEvent sound, final SoundCategory category, final Function<Vec3d, Vec3d> tick, final float x, final float y, final float z, final float soundVolume, final float soundPitch, final boolean repeatSound, final int repeatDelayTicks) {
        super(sound, category);
        this.tickFunc = tick;
        this.field_147666_i = ISound.AttenuationType.LINEAR;
        this.field_147659_g = repeatSound;
        this.field_147665_h = repeatDelayTicks;
        this.field_147662_b = soundVolume;
        this.field_147663_c = soundPitch;
        this.setPos(x, y, z);
        this.fadeIn = -1;
    }
    
    public void setPos(final float x, final float y, final float z) {
        this.field_147660_d = x;
        this.field_147661_e = y;
        this.field_147658_f = z;
    }
    
    public void setAttenuationType(final ISound.AttenuationType newType) {
        this.field_147666_i = newType;
    }
    
    public void setFadeIn(final int fade) {
        this.fadeIn = fade;
    }
    
    public void stop() {
        this.field_147668_j = true;
    }
    
    public void func_73660_a() {
        final Vec3d pos = this.tickFunc.apply(new Vec3d((double)this.field_147660_d, (double)this.field_147661_e, (double)this.field_147658_f));
        if (pos == null) {
            this.field_147668_j = true;
        }
        else {
            this.setPos((float)pos.field_72450_a, (float)pos.field_72448_b, (float)pos.field_72449_c);
            if (this.ticks <= this.fadeIn) {
                this.field_147662_b = this.ticks / (float)this.fadeIn;
            }
        }
        ++this.ticks;
    }
}
