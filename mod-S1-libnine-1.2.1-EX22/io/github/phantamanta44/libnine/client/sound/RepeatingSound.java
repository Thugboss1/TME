// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.sound;

import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.ITickableSound;

public class RepeatingSound extends SingleSound implements ITickableSound
{
    private boolean repeating;
    
    public RepeatingSound(final ResourceLocation resource, final float volume, final float pitch, final SoundCategory category) {
        super(resource, volume, pitch, category);
        this.repeating = true;
    }
    
    @Override
    public boolean func_147657_c() {
        return this.repeating;
    }
    
    public boolean func_147667_k() {
        return !this.repeating;
    }
    
    public void func_73660_a() {
    }
    
    public void kill() {
        this.repeating = false;
    }
}
