// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.Minecraft;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.init.SoundEvents;

public class SoundUtil
{
    @SideOnly(Side.CLIENT)
    public static void playButtonClick() {
        playSoundEvent(SoundEvents.field_187909_gi);
    }
    
    @SideOnly(Side.CLIENT)
    public static void playSoundEvent(final SoundEvent soundIn) {
        playSoundEvent(soundIn, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public static void playSoundEvent(final SoundEvent soundIn, final float pitchIn) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final SoundHandler soundHandler = minecraft.func_147118_V();
        final PositionedSoundRecord sound = PositionedSoundRecord.func_184371_a(soundIn, pitchIn);
        soundHandler.func_147682_a((ISound)sound);
    }
}
