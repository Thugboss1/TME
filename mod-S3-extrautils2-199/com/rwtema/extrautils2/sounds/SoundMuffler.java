// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.sounds;

import javax.annotation.Nullable;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import javax.annotation.Nonnull;
import net.minecraft.client.audio.Sound;
import net.minecraft.client.audio.ISound;

public class SoundMuffler implements ISound
{
    final ISound original;
    final float volModifier;
    
    public SoundMuffler(final ISound original, final float volModifier) {
        this.original = original;
        this.volModifier = volModifier;
    }
    
    @Nonnull
    public Sound func_184364_b() {
        return this.original.func_184364_b();
    }
    
    @Nonnull
    public SoundCategory func_184365_d() {
        return this.original.func_184365_d();
    }
    
    @Nonnull
    public ResourceLocation func_147650_b() {
        return this.original.func_147650_b();
    }
    
    @Nullable
    public SoundEventAccessor func_184366_a(@Nonnull final SoundHandler handler) {
        return this.original.func_184366_a(handler);
    }
    
    public boolean func_147657_c() {
        return this.original.func_147657_c();
    }
    
    public int func_147652_d() {
        return this.original.func_147652_d();
    }
    
    public float func_147653_e() {
        return this.original.func_147653_e() * this.volModifier;
    }
    
    public float func_147655_f() {
        return this.original.func_147655_f();
    }
    
    public float func_147649_g() {
        return this.original.func_147649_g();
    }
    
    public float func_147654_h() {
        return this.original.func_147654_h();
    }
    
    public float func_147651_i() {
        return this.original.func_147651_i();
    }
    
    @Nonnull
    public ISound.AttenuationType func_147656_j() {
        return this.original.func_147656_j();
    }
}
