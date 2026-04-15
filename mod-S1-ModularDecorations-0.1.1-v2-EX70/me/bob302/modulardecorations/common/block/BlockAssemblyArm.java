// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import me.bob302.modulardecorations.common.tile.AssemblyArmTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public class BlockAssemblyArm extends AnimatedBlockMachineComponent
{
    public static final AxisAlignedBB AABB;
    
    public BlockAssemblyArm(final Material material) {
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
        return (TileEntity)new AssemblyArmTileEntity();
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new AssemblyArmTileEntity();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess access, final BlockPos pos) {
        return BlockAssemblyArm.AABB;
    }
    
    static {
        AABB = new AxisAlignedBB(0.375, 0.0, 0.475, 0.625, 1.5, 0.625);
    }
}
