// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import com.zuxelus.energycontrol.EnergyControl;
import com.zuxelus.energycontrol.EnergyControlConfig;
import com.zuxelus.energycontrol.utils.TileEntitySound;
import com.zuxelus.zlib.tileentities.ITilePacketHandler;
import net.minecraft.util.ITickable;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class TileEntityHowlerAlarm extends TileEntityFacing implements ITickable, ITilePacketHandler
{
    private static final String DEFAULT_SOUND_NAME = "default";
    private static final String SOUND_PREFIX = "energycontrol:alarm-";
    public int range;
    public boolean powered;
    public String soundName;
    private String prevSoundName;
    protected int updateTicker;
    protected int tickRate;
    private TileEntitySound sound;
    
    public TileEntityHowlerAlarm() {
        this.tickRate = EnergyControlConfig.alarmPause;
        this.updateTicker = 0;
        this.powered = false;
        final String s = "default";
        this.prevSoundName = s;
        this.soundName = s;
        this.range = EnergyControlConfig.howlerAlarmRange;
    }
    
    public int getRange() {
        return this.range;
    }
    
    public void setRange(final int r) {
        if (!this.field_145850_b.field_72995_K && this.range != r) {
            this.notifyBlockUpdate();
        }
        this.range = r;
    }
    
    public String getSoundName() {
        return this.soundName;
    }
    
    public void setSoundName(final String name) {
        this.soundName = name;
        if (!this.field_145850_b.field_72995_K && !this.prevSoundName.equals(this.soundName)) {
            this.notifyBlockUpdate();
        }
        if (this.field_145850_b.field_72995_K && EnergyControl.instance.availableAlarms != null && !EnergyControl.instance.availableAlarms.contains(this.soundName)) {
            EnergyControl.logger.info(String.format("Can't set sound '%s' at %d,%d,%d, using default", this.soundName, this.field_174879_c.func_177958_n(), this.field_174879_c.func_177956_o(), this.field_174879_c.func_177952_p()));
            this.soundName = "default";
        }
        this.prevSoundName = this.soundName;
    }
    
    public boolean getPowered() {
        return this.powered;
    }
    
    public void updatePowered(final boolean isPowered) {
        if (this.field_145850_b.field_72995_K && isPowered != this.powered) {
            this.powered = isPowered;
            this.checkStatus();
        }
    }
    
    public void onServerMessageReceived(final NBTTagCompound tag) {
        if (!tag.func_74764_b("type")) {
            return;
        }
        switch (tag.func_74762_e("type")) {
            case 1: {
                if (tag.func_74764_b("string")) {
                    this.setSoundName(tag.func_74779_i("string"));
                    break;
                }
                break;
            }
            case 2: {
                if (tag.func_74764_b("value")) {
                    this.setRange(tag.func_74762_e("value"));
                    break;
                }
                break;
            }
        }
    }
    
    public void onClientMessageReceived(final NBTTagCompound tag) {
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.field_174879_c, 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        tag.func_74757_a("powered", this.powered = this.field_145850_b.func_175640_z(this.field_174879_c));
        return tag;
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        if (tag.func_74764_b("soundName")) {
            final String func_74779_i = tag.func_74779_i("soundName");
            this.prevSoundName = func_74779_i;
            this.soundName = func_74779_i;
        }
        if (tag.func_74764_b("range")) {
            this.range = tag.func_74762_e("range");
        }
        if (tag.func_74764_b("powered")) {
            this.updatePowered(tag.func_74767_n("powered"));
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74778_a("soundName", this.soundName);
        tag.func_74768_a("range", this.range);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    public void func_145843_s() {
        if (this.field_145850_b.field_72995_K && this.sound != null) {
            this.sound.stopAlarm();
        }
        super.func_145843_s();
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            this.checkStatus();
        }
    }
    
    protected void checkStatus() {
        if (this.sound == null) {
            this.sound = new TileEntitySound();
        }
        if (!this.sound.isPlaying()) {
            --this.updateTicker;
        }
        if (!this.powered && this.sound.isPlaying()) {
            this.sound.stopAlarm();
            this.updateTicker = this.tickRate;
        }
        if (this.powered && !this.sound.isPlaying() && this.updateTicker < 0) {
            this.sound.playAlarm(this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, "energycontrol:alarm-" + this.soundName, (float)this.range);
            this.updateTicker = this.tickRate;
        }
    }
}
