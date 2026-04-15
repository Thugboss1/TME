// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.audio.ISound;
import com.rwtema.extrautils2.sounds.SoundMuffler;
import java.util.List;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.audio.ITickableSound;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.sound.PlaySoundEvent;
import com.rwtema.extrautils2.tile.TileSoundMuffler;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.backend.XUBlockFull;

public class BlockSoundMuffler extends XUBlockFull
{
    public BlockSoundMuffler() {
        super(Material.field_151580_n);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Override
    public String getTexture(final IBlockState state, final EnumFacing side) {
        return "sound_muffler";
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return new TileSoundMuffler();
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void supressSound(final PlaySoundEvent event) {
        final WorldClient theWorld = Minecraft.func_71410_x().field_71441_e;
        if (theWorld == null) {
            return;
        }
        final ISound sound = event.getSound();
        if (sound instanceof ITickableSound) {
            return;
        }
        final AxisAlignedBB expand = new AxisAlignedBB((double)sound.func_147649_g(), (double)sound.func_147654_h(), (double)sound.func_147651_i(), (double)sound.func_147649_g(), (double)sound.func_147654_h(), (double)sound.func_147651_i()).func_72314_b(8.0, 8.0, 8.0);
        final List<TileSoundMuffler> tileSoundMufflers = XUTile.searchAABBForTiles((World)theWorld, expand, TileSoundMuffler.class, true, null);
        if (tileSoundMufflers.isEmpty()) {
            return;
        }
        final float volume = 0.05f;
        event.setResultSound((ISound)new SoundMuffler(sound, volume));
    }
}
