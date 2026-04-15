// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.controllers;

import net.minecraft.client.audio.SoundHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.audio.PositionedSoundRecord;

public class MusicController
{
    public static MusicController Instance;
    public PositionedSoundRecord playing;
    public ResourceLocation playingResource;
    public Entity playingEntity;
    
    public MusicController() {
        MusicController.Instance = this;
    }
    
    public void stopMusic() {
        final SoundHandler handler = Minecraft.func_71410_x().func_147118_V();
        if (this.playing != null) {
            handler.func_147683_b((ISound)this.playing);
        }
        handler.func_189520_a("", SoundCategory.MUSIC);
        handler.func_189520_a("", SoundCategory.AMBIENT);
        handler.func_189520_a("", SoundCategory.RECORDS);
        this.playingResource = null;
        this.playingEntity = null;
        this.playing = null;
    }
    
    public void playStreaming(final String music, final Entity entity) {
        if (this.isPlaying(music)) {
            return;
        }
        this.stopMusic();
        this.playingEntity = entity;
        this.playingResource = new ResourceLocation(music);
        final SoundHandler handler = Minecraft.func_71410_x().func_147118_V();
        handler.func_147682_a((ISound)(this.playing = new PositionedSoundRecord(this.playingResource, SoundCategory.RECORDS, 4.0f, 1.0f, false, 0, ISound.AttenuationType.LINEAR, (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v)));
    }
    
    public void playMusic(final String music, final Entity entity) {
        if (this.isPlaying(music)) {
            return;
        }
        this.stopMusic();
        this.playingResource = new ResourceLocation(music);
        this.playingEntity = entity;
        final SoundHandler handler = Minecraft.func_71410_x().func_147118_V();
        handler.func_147682_a((ISound)(this.playing = new PositionedSoundRecord(this.playingResource, SoundCategory.MUSIC, 1.0f, 1.0f, false, 0, ISound.AttenuationType.NONE, 0.0f, 0.0f, 0.0f)));
    }
    
    public boolean isPlaying(final String music) {
        final ResourceLocation resource = new ResourceLocation(music);
        return this.playingResource != null && this.playingResource.equals((Object)resource) && Minecraft.func_71410_x().func_147118_V().func_147692_c((ISound)this.playing);
    }
    
    public void playSound(final SoundCategory cat, final String music, final int x, final int y, final int z, final float volumne, final float pitch) {
        final PositionedSoundRecord rec = new PositionedSoundRecord(new ResourceLocation(music), cat, volumne, pitch, false, 0, ISound.AttenuationType.LINEAR, x + 0.5f, (float)y, z + 0.5f);
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)rec);
    }
}
