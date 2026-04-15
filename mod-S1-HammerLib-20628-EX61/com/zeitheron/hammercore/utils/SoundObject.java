// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import com.zeitheron.hammercore.HammerCore;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.ResourceLocation;

public class SoundObject
{
    public ResourceLocation name;
    public SoundEvent sound;
    
    public SoundObject(final ResourceLocation name) {
        this.name = name;
    }
    
    public SoundObject(final String modid, final String path) {
        this(new ResourceLocation(modid, path));
    }
    
    public void playAt(final WorldLocation location, final float volume, final float pitch, final SoundCategory category) {
        HammerCore.audioProxy.playSoundAt(location.getWorld(), this.name.toString(), location.getPos(), volume, pitch, category);
    }
}
