// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import me.bob302.modulardecorations.common.tile.AssemblyLaserTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public class BlockAssemblyLaser extends AnimatedBlockMachineComponent
{
    public static final AxisAlignedBB AABB;
    
    public BlockAssemblyLaser(final Material material) {
        super(material);
    }
    
    @Override
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return (TileEntity)new AssemblyLaserTileEntity();
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new AssemblyLaserTileEntity();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess access, final BlockPos pos) {
        return BlockAssemblyLaser.AABB;
    }
    
    static {
        AABB = new AxisAlignedBB(0.375, 0.0, 0.475, 0.625, 1.5, 0.625);
    }
}
