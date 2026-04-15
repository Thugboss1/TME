// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.util.EnumParticleTypes;
import java.util.Random;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileEverburningUrn;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockEverburningUrn extends BlockDeviceTW<TileEverburningUrn>
{
    public BlockEverburningUrn() {
        super(Material.field_151576_e, TileEverburningUrn.class, "everburning_urn");
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return new AxisAlignedBB(0.125, 0.0, 0.125, 0.875, 1.0, 0.875);
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            final TileEntity tileEntity = worldIn.func_175625_s(pos);
            if (tileEntity != null && tileEntity instanceof TileEverburningUrn) {
                final TileEverburningUrn tile = (TileEverburningUrn)tileEntity;
                if (FluidUtil.interactWithFluidHandler(playerIn, hand, (IFluidHandler)tile.getTank())) {
                    playerIn.field_71069_bz.func_75142_b();
                    tile.func_70296_d();
                    tile.syncTile(false);
                    worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187633_N, SoundCategory.BLOCKS, 0.33f, 1.0f + (2.0f * worldIn.field_73012_v.nextFloat() - 1.0f) * 0.3f);
                }
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        final Block block = stateIn.func_177230_c();
        if (block.hasTileEntity(stateIn)) {
            final TileEntity tileEntity = worldIn.func_175625_s(pos);
            if (tileEntity != null && tileEntity instanceof TileEverburningUrn) {
                final TileEverburningUrn tile = (TileEverburningUrn)tileEntity;
                if (tile.getTank().getFluidAmount() >= tile.getTank().getCapacity()) {
                    final double xp = pos.func_177958_n() + 0.5 + (rand.nextDouble() * 0.2 - 0.1);
                    final double yp = pos.func_177956_o() + 1.1;
                    final double zp = pos.func_177952_p() + 0.5 + (rand.nextDouble() * 0.2 - 0.1);
                    if (rand.nextDouble() < 0.1) {
                        worldIn.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187662_cZ, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    }
                    worldIn.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, xp, yp, zp, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.FLAME, xp, yp, zp, 0.0, 0.0, 0.0, new int[0]);
                }
            }
        }
    }
}
