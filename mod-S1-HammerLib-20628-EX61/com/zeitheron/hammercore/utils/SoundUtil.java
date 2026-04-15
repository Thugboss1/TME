// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.util.SoundCategory;

public class SoundUtil
{
    public static void playSoundEffect(final WorldLocation world, final String sound, final float volume, final float pitch, final SoundCategory category) {
        HammerCore.audioProxy.playSoundAt(world.getWorld(), sound, world.getPos(), volume, pitch, category);
    }
    
    public static void playSoundEffect(final World world, final String sound, final BlockPos pos, final float volume, final float pitch, final SoundCategory category) {
        HammerCore.audioProxy.playSoundAt(world, sound, pos, volume, pitch, category);
    }
    
    public static void playSoundEffect(final World world, final String sound, final double x, final double y, final double z, final float volume, final float pitch, final SoundCategory category) {
        HammerCore.audioProxy.playSoundAt(world, sound, x, y, z, volume, pitch, category);
    }
    
    public static void playBlockStateBreak(final World world, final IBlockState type, final double x, final double y, final double z, final float volume, final float pitch, final SoundCategory category) {
        HammerCore.audioProxy.playBlockStateBreak(world, type, x, y, z, volume, pitch, category);
    }
}
