// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketCustomSound;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;

public class AudioProxy_Common
{
    public void construct() {
    }
    
    public EntityPlayer getClientPlayer() {
        return null;
    }
    
    public void playSoundAt(final World world, final String sound, final BlockPos pos, final float volume, final float pitch, final SoundCategory category) {
        this.playSoundAt(world, sound, pos.func_177958_n() + 0.5, pos.func_177956_o(), pos.func_177952_p() + 0.5, volume, pitch, category);
    }
    
    public void playSoundAt(final World world, final String sound, final double x, final double y, final double z, final float volume, final float pitch, final SoundCategory category) {
        try {
            final List<EntityPlayerMP> ps = world.func_73046_m().func_184103_al().func_181057_v();
            for (final EntityPlayerMP p : ps) {
                if (p.field_70170_p.field_73011_w.getDimension() != world.field_73011_w.getDimension()) {
                    continue;
                }
                p.field_71135_a.func_147359_a((Packet)new SPacketCustomSound(sound, SoundCategory.BLOCKS, x, y, z, volume, pitch));
            }
        }
        catch (final Throwable t) {}
    }
    
    public void playBlockStateBreak(final World world, final IBlockState type, final double x, final double y, final double z, final float volume, final float pitch, final SoundCategory category) {
        this.playSoundAt(world, type.func_177230_c().func_185467_w().func_185845_c().field_187506_b.toString(), x, y, z, volume, pitch, SoundCategory.BLOCKS);
    }
}
