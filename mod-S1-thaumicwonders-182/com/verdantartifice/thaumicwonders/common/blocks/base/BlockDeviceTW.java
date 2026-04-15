// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.base;

import java.util.ArrayList;
import net.minecraft.block.state.BlockStateContainer;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import thaumcraft.common.lib.utils.BlockStateUtils;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import thaumcraft.common.blocks.IBlockEnabled;
import thaumcraft.common.blocks.IBlockFacing;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import thaumcraft.common.blocks.IBlockFacingHorizontal;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;

public class BlockDeviceTW<T extends TileEntity> extends BlockTileTW<T>
{
    public BlockDeviceTW(final Material mat, final Class<T> tileClass, final String name) {
        super(mat, tileClass, name);
        final IBlockState blockState = this.field_176227_L.func_177621_b();
        if (this instanceof IBlockFacingHorizontal) {
            blockState.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)EnumFacing.NORTH);
        }
        else if (this instanceof IBlockFacing) {
            blockState.func_177226_a((IProperty)IBlockFacing.FACING, (Comparable)EnumFacing.UP);
        }
        if (this instanceof IBlockEnabled) {
            blockState.func_177226_a((IProperty)IBlockEnabled.ENABLED, (Comparable)true);
        }
        this.func_180632_j(blockState);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        this.updateState(worldIn, pos, state);
        super.func_189540_a(state, worldIn, pos, blockIn, fromPos);
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(worldIn, pos, state);
        this.updateState(worldIn, pos, state);
    }
    
    protected void updateState(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (this instanceof IBlockEnabled) {
            final boolean flag = !worldIn.func_175640_z(pos);
            if (flag != (boolean)state.func_177229_b((IProperty)IBlockEnabled.ENABLED)) {
                worldIn.func_180501_a(pos, state.func_177226_a((IProperty)IBlockEnabled.ENABLED, (Comparable)flag), 3);
            }
        }
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        IBlockState state = this.func_176223_P();
        if (this instanceof IBlockFacingHorizontal) {
            final EnumFacing placerFacing = placer.func_174811_aO();
            state = state.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)(placer.func_70093_af() ? placerFacing : placerFacing.func_176734_d()));
        }
        else if (this instanceof IBlockFacing) {
            final EnumFacing direction = EnumFacing.func_190914_a(pos, placer);
            state = state.func_177226_a((IProperty)IBlockFacing.FACING, (Comparable)(placer.func_70093_af() ? direction.func_176734_d() : direction));
        }
        if (this instanceof IBlockEnabled) {
            state = state.func_177226_a((IProperty)IBlockEnabled.ENABLED, (Comparable)true);
        }
        return state;
    }
    
    public IBlockState func_176203_a(final int meta) {
        IBlockState state = this.func_176223_P();
        try {
            if (this instanceof IBlockFacingHorizontal) {
                EnumFacing facing = BlockStateUtils.getFacing(meta);
                if (facing == EnumFacing.DOWN || facing == EnumFacing.UP) {
                    facing = EnumFacing.NORTH;
                }
                state = state.func_177226_a((IProperty)IBlockFacingHorizontal.FACING, (Comparable)facing);
            }
            else if (this instanceof IBlockFacing) {
                state = state.func_177226_a((IProperty)IBlockFacing.FACING, (Comparable)BlockStateUtils.getFacing(meta));
            }
            if (this instanceof IBlockEnabled) {
                state = state.func_177226_a((IProperty)IBlockEnabled.ENABLED, (Comparable)BlockStateUtils.isEnabled(meta));
            }
        }
        catch (final Exception e) {
            ThaumicWonders.LOGGER.catching((Throwable)e);
        }
        return state;
    }
    
    public int func_176201_c(final IBlockState state) {
        int meta = 0;
        if (this instanceof IBlockFacingHorizontal) {
            meta = ((EnumFacing)state.func_177229_b((IProperty)IBlockFacingHorizontal.FACING)).func_176745_a();
        }
        else if (this instanceof IBlockFacing) {
            meta = ((EnumFacing)state.func_177229_b((IProperty)IBlockFacing.FACING)).func_176745_a();
        }
        if (this instanceof IBlockEnabled && !(boolean)state.func_177229_b((IProperty)IBlockEnabled.ENABLED)) {
            meta |= 0x8;
        }
        return meta;
    }
    
    protected BlockStateContainer func_180661_e() {
        final ArrayList<IProperty<?>> properties = new ArrayList<IProperty<?>>();
        if (this instanceof IBlockFacingHorizontal) {
            properties.add((IProperty<?>)IBlockFacingHorizontal.FACING);
        }
        else if (this instanceof IBlockFacing) {
            properties.add((IProperty<?>)IBlockFacing.FACING);
        }
        if (this instanceof IBlockEnabled) {
            properties.add((IProperty<?>)IBlockEnabled.ENABLED);
        }
        return (properties.size() == 0) ? super.func_180661_e() : new BlockStateContainer((Block)this, (IProperty[])properties.toArray(new IProperty[properties.size()]));
    }
}
