// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.sound;

import javax.annotation.Nullable;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.math.Vec3i;
import net.minecraft.client.audio.Sound;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.ISound;

public class SingleSound implements ISound
{
    private final ResourceLocation resource;
    private final float vol;
    private final float pitch;
    private final float x;
    private final float y;
    private final float z;
    private final SoundCategory category;
    private Sound sound;
    
    public SingleSound(final ResourceLocation resource, final float volume, final float pitch, final float x, final float y, final float z, final SoundCategory category) {
        this.resource = resource;
        this.vol = volume;
        this.pitch = pitch;
        this.x = x;
        this.y = y;
        this.z = z;
        this.category = category;
    }
    
    public SingleSound(final ResourceLocation resource, final float volume, final float pitch, final Vec3i pos, final SoundCategory category) {
        this(resource, volume, pitch, (float)pos.func_177958_n(), (float)pos.func_177956_o(), (float)pos.func_177952_p(), category);
    }
    
    public SingleSound(final ResourceLocation resource, final float volume, final float pitch, final SoundCategory category) {
        this(resource, volume, pitch, 0.0f, 0.0f, 0.0f, category);
    }
    
    public SingleSound(final ResourceLocation resource, final float volume, final float pitch) {
        this(resource, volume, pitch, SoundCategory.MASTER);
    }
    
    public SingleSound(final ResourceLocation resource) {
        this(resource, 1.0f, 1.0f);
    }
    
    public ResourceLocation func_147650_b() {
        return this.resource;
    }
    
    @Nullable
    public SoundEventAccessor func_184366_a(final SoundHandler handler) {
        final SoundEventAccessor soundEvent = handler.func_184398_a(this.resource);
        this.sound = ((soundEvent != null) ? soundEvent.func_148720_g() : SoundHandler.field_147700_a);
        return soundEvent;
    }
    
    public Sound func_184364_b() {
        return this.sound;
    }
    
    public SoundCategory func_184365_d() {
        return this.category;
    }
    
    public boolean func_147657_c() {
        return false;
    }
    
    public int func_147652_d() {
        return 0;
    }
    
    public float func_147653_e() {
        return this.vol;
    }
    
    public float func_147655_f() {
        return this.pitch;
    }
    
    public float func_147649_g() {
        return this.x;
    }
    
    public float func_147654_h() {
        return this.y;
    }
    
    public float func_147651_i() {
        return this.z;
    }
    
    public ISound.AttenuationType func_147656_j() {
        return ISound.AttenuationType.NONE;
    }
}
