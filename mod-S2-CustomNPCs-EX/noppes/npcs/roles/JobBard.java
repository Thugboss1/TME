// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import noppes.npcs.CustomNpcs;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.client.controllers.MusicController;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.data.role.IJobBard;

public class JobBard extends JobInterface implements IJobBard
{
    public int minRange;
    public int maxRange;
    public boolean isStreamer;
    public boolean hasOffRange;
    public String song;
    private long ticks;
    
    public JobBard(final EntityNPCInterface npc) {
        super(npc);
        this.minRange = 2;
        this.maxRange = 64;
        this.isStreamer = true;
        this.hasOffRange = true;
        this.song = "";
        this.ticks = 0L;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74778_a("BardSong", this.song);
        nbttagcompound.func_74768_a("BardMinRange", this.minRange);
        nbttagcompound.func_74768_a("BardMaxRange", this.maxRange);
        nbttagcompound.func_74757_a("BardStreamer", this.isStreamer);
        nbttagcompound.func_74757_a("BardHasOff", this.hasOffRange);
        return nbttagcompound;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.song = nbttagcompound.func_74779_i("BardSong");
        this.minRange = nbttagcompound.func_74762_e("BardMinRange");
        this.maxRange = nbttagcompound.func_74762_e("BardMaxRange");
        this.isStreamer = nbttagcompound.func_74767_n("BardStreamer");
        this.hasOffRange = nbttagcompound.func_74767_n("BardHasOff");
    }
    
    public void onLivingUpdate() {
        if (!this.npc.isRemote() || this.song.isEmpty()) {
            return;
        }
        if (!MusicController.Instance.isPlaying(this.song)) {
            final List<EntityPlayer> list = this.npc.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.npc.func_174813_aQ().func_72314_b((double)this.minRange, (double)(this.minRange / 2), (double)this.minRange));
            if (!list.contains(CustomNpcs.proxy.getPlayer())) {
                return;
            }
            if (this.isStreamer) {
                MusicController.Instance.playStreaming(this.song, (Entity)this.npc);
            }
            else {
                MusicController.Instance.playMusic(this.song, (Entity)this.npc);
            }
        }
        else if (MusicController.Instance.playingEntity != this.npc) {
            final EntityPlayer player = CustomNpcs.proxy.getPlayer();
            if (this.npc.func_70068_e((Entity)player) < MusicController.Instance.playingEntity.func_70068_e((Entity)player)) {
                MusicController.Instance.playingEntity = (Entity)this.npc;
            }
        }
        else if (this.hasOffRange) {
            final List<EntityPlayer> list = this.npc.field_70170_p.func_72872_a((Class)EntityPlayer.class, this.npc.func_174813_aQ().func_72314_b((double)this.maxRange, (double)(this.maxRange / 2), (double)this.maxRange));
            if (!list.contains(CustomNpcs.proxy.getPlayer())) {
                MusicController.Instance.stopMusic();
            }
        }
        if (MusicController.Instance.isPlaying(this.song)) {
            Minecraft.func_71410_x().func_181535_r().field_147676_d = 12000;
        }
    }
    
    @Override
    public void killed() {
        this.delete();
    }
    
    @Override
    public void delete() {
        if (this.npc.field_70170_p.field_72995_K && this.hasOffRange && MusicController.Instance.isPlaying(this.song)) {
            MusicController.Instance.stopMusic();
        }
    }
    
    @Override
    public String getSong() {
        return this.song;
    }
    
    @Override
    public void setSong(final String song) {
        this.song = song;
        this.npc.updateClient = true;
    }
}
