// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.server.SPacketCustomSound;
import net.minecraft.util.SoundCategory;
import net.minecraft.world.World;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class AudioProxy_Client extends AudioProxy_Common
{
    @Override
    public void construct() {
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
    
    @Override
    public void playSoundAt(final World world, final String sound, final double x, final double y, final double z, final float volume, final float pitch, final SoundCategory category) {
        if (!world.field_72995_K) {
            super.playSoundAt(world, sound, x, y, z, volume, pitch, category);
        }
        else {
            try {
                final EntityPlayerSP p = Minecraft.func_71410_x().field_71439_g;
                if (p.field_70170_p.field_73011_w.getDimension() != world.field_73011_w.getDimension()) {
                    return;
                }
                p.field_71174_a.func_184329_a(new SPacketCustomSound(sound, category, x, y, z, volume, pitch));
            }
            catch (final Throwable t) {}
        }
    }
    
    @Override
    public void playBlockStateBreak(final World world, final IBlockState type, final double x, final double y, final double z, final float volume, final float pitch, final SoundCategory category) {
        this.playSoundAt((World)Minecraft.func_71410_x().field_71441_e, type.func_177230_c().func_185467_w().func_185845_c().getRegistryName().toString(), x, y, z, volume, pitch, SoundCategory.BLOCKS);
    }
}
