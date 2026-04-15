// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.block;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nullable;
import me.bob302.modulardecorations.common.tile.ConveyorBeltTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;

public class BlockConveyorBelt extends AnimatedBlockMachineComponent
{
    protected static final AxisAlignedBB AABB;
    
    public BlockConveyorBelt(final Material material) {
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
        return (TileEntity)new ConveyorBeltTileEntity();
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new ConveyorBeltTileEntity();
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess access, final BlockPos pos) {
        return BlockConveyorBelt.AABB;
    }
    
    static {
        AABB = new AxisAlignedBB(0.0, 0.0, 0.0, 1.0, 0.2, 1.0);
    }
}
