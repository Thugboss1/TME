// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.sound;

import net.minecraft.client.audio.ISound;
import net.minecraft.util.SoundCategory;
import javax.annotation.Nullable;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.SoundHandler;
import javax.annotation.Nonnull;
import net.minecraft.client.audio.Sound;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.entities.EntitySkylineHook;
import net.minecraft.client.audio.ITickableSound;

public class SkyhookSound implements ITickableSound
{
    private final EntitySkylineHook hook;
    private final ResourceLocation soundLoc;
    private Sound sound;
    private float speed;
    
    public SkyhookSound(final EntitySkylineHook hook, final ResourceLocation soundLoc) {
        this.speed = 0.01f;
        this.hook = hook;
        this.soundLoc = soundLoc;
    }
    
    public boolean func_147667_k() {
        return this.hook.field_70128_L;
    }
    
    @Nonnull
    public ResourceLocation func_147650_b() {
        return this.soundLoc;
    }
    
    @Nullable
    public SoundEventAccessor func_184366_a(@Nonnull final SoundHandler handler) {
        final SoundEventAccessor soundEvent = handler.func_184398_a(this.soundLoc);
        if (soundEvent == null) {
            this.sound = SoundHandler.field_147700_a;
        }
        else {
            this.sound = soundEvent.func_148720_g();
        }
        return soundEvent;
    }
    
    @Nonnull
    public Sound func_184364_b() {
        return this.sound;
    }
    
    @Nonnull
    public SoundCategory func_184365_d() {
        return SoundCategory.NEUTRAL;
    }
    
    public boolean func_147657_c() {
        return true;
    }
    
    public int func_147652_d() {
        return 0;
    }
    
    public float func_147653_e() {
        return Math.min(this.speed, 0.75f);
    }
    
    public float func_147655_f() {
        return Math.min(0.5f * this.speed, 0.75f);
    }
    
    public float func_147649_g() {
        return (float)this.hook.field_70165_t;
    }
    
    public float func_147654_h() {
        return (float)this.hook.field_70163_u;
    }
    
    public float func_147651_i() {
        return (float)this.hook.field_70161_v;
    }
    
    @Nonnull
    public ISound.AttenuationType func_147656_j() {
        return ISound.AttenuationType.LINEAR;
    }
    
    public void func_73660_a() {
        this.speed = (float)this.hook.getSpeed();
        if (this.speed < 0.01) {
            this.speed = 0.01f;
        }
    }
}
