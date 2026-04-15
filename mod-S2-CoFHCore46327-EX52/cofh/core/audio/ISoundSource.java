// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.audio;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.audio.ISound;

public interface ISoundSource
{
    @SideOnly(Side.CLIENT)
    ISound getSound();
    
    @SideOnly(Side.CLIENT)
    boolean shouldPlaySound();
}
