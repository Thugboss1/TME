// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.utils;

import net.minecraft.entity.Entity;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.Minecraft;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.audio.PositionedSoundRecord;

public class TileEntitySound
{
    private PositionedSoundRecord sound;
    
    public void playAlarm(final double x, final double y, final double z, final String name, final float range) {
        final Entity person = FMLClientHandler.instance().getClient().func_175606_aa();
        if (person != null) {
            double volume = 1.0 - Math.sqrt(person.func_70092_e(x, y, z) / range / range);
            if (volume > 0.0) {
                if (volume < 0.3) {
                    volume = 0.3;
                }
                this.sound = new PositionedSoundRecord(new SoundEvent(new ResourceLocation(name)), SoundCategory.MASTER, (float)volume, 1.0f, (float)person.field_70165_t, (float)person.field_70163_u, (float)person.field_70161_v);
                Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)this.sound);
                return;
            }
        }
        this.sound = null;
    }
    
    public void stopAlarm() {
        if (this.sound != null) {
            Minecraft.func_71410_x().func_147118_V().func_147683_b((ISound)this.sound);
            this.sound = null;
        }
    }
    
    public boolean isPlaying() {
        return this.sound != null && Minecraft.func_71410_x().func_147118_V().func_147692_c((ISound)this.sound);
    }
}
