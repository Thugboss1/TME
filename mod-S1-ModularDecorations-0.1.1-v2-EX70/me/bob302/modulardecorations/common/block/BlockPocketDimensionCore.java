// 
// Decompiled by Procyon v0.6.0
// 

package me.bob302.modulardecorations.common.block;

import javax.annotation.Nullable;
import me.bob302.modulardecorations.common.tile.PocketDimensionCoreTileEntity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;

public class BlockPocketDimensionCore extends AnimatedBlockMachineComponent
{
    public BlockPocketDimensionCore(final Material material) {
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
        return (TileEntity)new PocketDimensionCoreTileEntity();
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new PocketDimensionCoreTileEntity();
    }
}
