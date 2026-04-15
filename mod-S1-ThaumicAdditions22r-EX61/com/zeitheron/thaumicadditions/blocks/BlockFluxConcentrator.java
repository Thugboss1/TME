// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import com.zeitheron.hammercore.utils.WorldUtil;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.zeitheron.hammercore.internal.blocks.base.IBlockOrientable;
import com.zeitheron.thaumicadditions.tiles.TileFluxConcentrator;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockFluxConcentrator extends BlockDeviceHC<TileFluxConcentrator> implements IBlockOrientable
{
    public BlockFluxConcentrator() {
        super(Material.field_151573_f, (Class)TileFluxConcentrator.class, "flux_concentrator");
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return (WorldUtil.getFacing(state).func_176734_d() == face) ? BlockFaceShape.SOLID : BlockFaceShape.UNDEFINED;
    }
    
    public boolean isSideSolid(final IBlockState base_state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return WorldUtil.getFacing(world.func_180495_p(pos)).func_176734_d() == side;
    }
}
