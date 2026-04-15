// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraft.tileentity.TileEntity;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockEnabled;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileVoidBeacon;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockVoidBeacon extends BlockDeviceTW<TileVoidBeacon> implements IBlockEnabled
{
    public BlockVoidBeacon() {
        super(Material.field_151592_s, TileVoidBeacon.class, "void_beacon");
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te != null && te instanceof TileVoidBeacon) {
            final TileVoidBeacon tileEntity = (TileVoidBeacon)te;
            if (playerIn.func_70093_af() && playerIn.func_184586_b(hand).func_190926_b()) {
                if (!worldIn.field_72995_K) {
                    worldIn.func_184133_a((EntityPlayer)null, pos, SoundsTC.jar, SoundCategory.BLOCKS, 0.4f, 1.0f);
                    worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187615_H, SoundCategory.BLOCKS, 0.5f, 1.0f + (2.0f * worldIn.field_73012_v.nextFloat() - 1.0f) * 0.3f);
                    AuraHelper.polluteAura(worldIn, pos, (float)tileEntity.getEssentiaAmount(), true);
                }
                tileEntity.clearEssentia();
            }
        }
        return true;
    }
}
