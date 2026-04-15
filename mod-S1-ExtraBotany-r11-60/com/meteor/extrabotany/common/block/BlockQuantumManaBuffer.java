// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block;

import com.meteor.extrabotany.common.block.tile.TileQuantumManaBuffer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;

public class BlockQuantumManaBuffer extends BlockMod
{
    public BlockQuantumManaBuffer() {
        super(Material.field_151573_f, "quantummanabuffer");
        this.func_149711_c(3.0f);
        this.func_149752_b(55.0f);
        this.func_149672_a(SoundType.field_185851_d);
    }
    
    @SideOnly(Side.CLIENT)
    @Nonnull
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
    }
    
    @Nonnull
    public BlockFaceShape func_193383_a(final IBlockAccess world, final IBlockState state, final BlockPos pos, final EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public TileEntity createTileEntity(@Nonnull final World world, @Nonnull final IBlockState state) {
        return (TileEntity)new TileQuantumManaBuffer();
    }
}
