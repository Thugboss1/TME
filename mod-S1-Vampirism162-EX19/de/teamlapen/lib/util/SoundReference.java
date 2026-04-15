// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.util;

import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class SoundReference implements ISoundReference
{
    private final ISound sound;
    
    public SoundReference(final ISound sound) {
        this.sound = sound;
    }
    
    @Override
    public boolean isPlaying() {
        return Minecraft.func_71410_x().func_147118_V().func_147692_c(this.sound);
    }
    
    @Override
    public void startPlaying() {
        Minecraft.func_71410_x().func_147118_V().func_147682_a(this.sound);
    }
    
    @Override
    public void stopPlaying() {
        Minecraft.func_71410_x().func_147118_V().func_147683_b(this.sound);
    }
}
