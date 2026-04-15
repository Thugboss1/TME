// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import thaumcraft.common.blocks.IBlockEnabled;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccelerator;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockDeviceTW;

public class BlockPrimordialAccelerator extends BlockDeviceTW<TilePrimordialAccelerator> implements IBlockEnabled, IBlockFacingHorizontal
{
    public BlockPrimordialAccelerator() {
        super(Material.field_151573_f, TilePrimordialAccelerator.class, "primordial_accelerator");
        this.func_149672_a(SoundType.field_185852_e);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        final EnumFacing blockFacing = (EnumFacing)state.func_177229_b((IProperty)IBlockFacingHorizontal.FACING);
        if (blockFacing.func_176734_d() == face) {
            return BlockFaceShape.SOLID;
        }
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K) {
            playerIn.openGui((Object)ThaumicWonders.INSTANCE, 6, worldIn, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
        return true;
    }
}
