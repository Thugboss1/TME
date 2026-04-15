// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.blocks.base;

import java.util.ArrayList;
import net.minecraft.block.state.BlockStateContainer;
import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntity;

public class BlockDeviceHC<T extends TileEntity> extends BlockTileHC<T>
{
    protected boolean reactsToRedstone;
    
    public BlockDeviceHC(final Material mat, final Class<T> tc, final String name) {
        super(mat, tc, name);
        final IBlockState bs = this.field_176227_L.func_177621_b();
        if (this instanceof IBlockHorizontal) {
            bs.func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)EnumFacing.NORTH);
        }
        else if (this instanceof IBlockOrientable) {
            bs.func_177226_a((IProperty)IBlockOrientable.FACING, (Comparable)EnumFacing.UP);
        }
        if (this instanceof IBlockEnableable) {
            bs.func_177226_a((IProperty)IBlockEnableable.ENABLED, (Comparable)((IBlockEnableable)this).enableableDefault());
        }
        this.func_180632_j(bs);
    }
    
    public static void updateStateKeepTile(final World world, final BlockPos pos, final IBlockState newState) {
        final TileEntity tile = world.func_175625_s(pos);
        world.func_175713_t(pos);
        world.func_180501_a(pos, newState, 3);
        tile.func_145829_t();
        world.func_175690_a(pos, tile);
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(worldIn, pos, state);
        this.updateState(worldIn, pos, state);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos frompos) {
        this.updateState(worldIn, pos, state);
        super.func_189540_a(state, worldIn, pos, blockIn, frompos);
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        IBlockState bs = this.func_176223_P();
        if (this instanceof IBlockHorizontal) {
            bs = bs.func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)(placer.func_70093_af() ? placer.func_174811_aO() : placer.func_174811_aO().func_176734_d()));
        }
        if (this instanceof IBlockOrientable) {
            bs = bs.func_177226_a((IProperty)IBlockOrientable.FACING, (Comparable)(placer.func_70093_af() ? EnumFacing.func_190914_a(pos, placer).func_176734_d() : EnumFacing.func_190914_a(pos, placer)));
        }
        if (this instanceof IBlockEnableable) {
            bs = bs.func_177226_a((IProperty)IBlockEnableable.ENABLED, (Comparable)((IBlockEnableable)this).enableableDefault());
        }
        return bs;
    }
    
    protected void updateState(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (this.reactsToRedstone && this instanceof IBlockEnableable) {
            final boolean bl;
            final boolean flag = bl = !worldIn.func_175640_z(pos);
            if (flag != (boolean)state.func_177229_b((IProperty)IBlockEnableable.ENABLED)) {
                updateStateKeepTile(worldIn, pos, state.func_177226_a((IProperty)IBlockEnableable.ENABLED, (Comparable)flag));
            }
        }
    }
    
    public void updateFacing(final World world, final BlockPos pos, final EnumFacing face) {
        if (this instanceof IBlockOrientable || this instanceof IBlockHorizontal) {
            if (face == WorldUtil.getFacing(world.func_180495_p(pos))) {
                return;
            }
            if (this instanceof IBlockHorizontal && face.func_176736_b() >= 0) {
                updateStateKeepTile(world, pos, world.func_180495_p(pos).func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)face));
            }
            if (this instanceof IBlockOrientable) {
                updateStateKeepTile(world, pos, world.func_180495_p(pos).func_177226_a((IProperty)IBlockOrientable.FACING, (Comparable)face));
            }
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        IBlockState bs = this.func_176223_P();
        try {
            if (this instanceof IBlockHorizontal) {
                bs = bs.func_177226_a((IProperty)IBlockHorizontal.FACING, (Comparable)WorldUtil.getFacing(meta));
            }
            if (this instanceof IBlockOrientable) {
                bs = bs.func_177226_a((IProperty)IBlockOrientable.FACING, (Comparable)WorldUtil.getFacing(meta));
            }
            if (this instanceof IBlockEnableable) {
                bs = bs.func_177226_a((IProperty)IBlockEnableable.ENABLED, (Comparable)WorldUtil.isEnabled(meta));
            }
        }
        catch (final Exception ex) {}
        return bs;
    }
    
    public int func_176201_c(final IBlockState state) {
        final byte b0 = 0;
        int i = (this instanceof IBlockHorizontal) ? (b0 | ((EnumFacing)state.func_177229_b((IProperty)IBlockHorizontal.FACING)).func_176745_a()) : ((this instanceof IBlockOrientable) ? (b0 | ((EnumFacing)state.func_177229_b((IProperty)IBlockOrientable.FACING)).func_176745_a()) : b0);
        if (this instanceof IBlockEnableable && !(boolean)state.func_177229_b((IProperty)IBlockEnableable.ENABLED)) {
            i |= 0x8;
        }
        return i;
    }
    
    protected BlockStateContainer func_180661_e() {
        final ArrayList<IProperty> ip = new ArrayList<IProperty>();
        if (this instanceof IBlockHorizontal) {
            ip.add((IProperty)IBlockHorizontal.FACING);
        }
        if (this instanceof IBlockOrientable) {
            ip.add((IProperty)IBlockOrientable.FACING);
        }
        if (this instanceof IBlockEnableable) {
            ip.add((IProperty)IBlockEnableable.ENABLED);
        }
        return (ip.size() == 0) ? super.func_180661_e() : new BlockStateContainer((Block)this, (IProperty[])ip.toArray(new IProperty[ip.size()]));
    }
}
