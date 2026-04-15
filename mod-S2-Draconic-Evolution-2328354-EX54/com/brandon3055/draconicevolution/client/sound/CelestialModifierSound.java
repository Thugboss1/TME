// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.sound;

import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.client.audio.ITickableSound;
import net.minecraft.client.audio.PositionedSound;

public class CelestialModifierSound extends PositionedSound implements ITickableSound
{
    private int timer;
    private boolean done;
    
    public CelestialModifierSound(final SoundEvent soundEvent) {
        super(soundEvent, SoundCategory.BLOCKS);
        this.timer = 0;
        this.done = false;
        this.field_147659_g = true;
    }
    
    public void updateSound(final Vec3D pos, final float volume, final float pitch) {
        this.timer = 0;
        this.field_147660_d = (float)pos.x;
        this.field_147661_e = (float)pos.y;
        this.field_147658_f = (float)pos.z;
        this.field_147662_b = volume;
        this.field_147663_c = pitch;
    }
    
    public void kill() {
        this.done = true;
    }
    
    public boolean func_147667_k() {
        return this.done || this.timer > 20;
    }
    
    public void func_73660_a() {
        ++this.timer;
    }
}
