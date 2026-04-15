// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.block;

import net.minecraft.world.World;
import net.minecraft.tileentity.TileEntity;
import hellfirepvp.modularmachinery.common.tiles.base.TileColorableMachineComponent;
import hellfirepvp.modularmachinery.common.data.Config;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockContainer;

public abstract class BlockMachineComponent extends BlockContainer implements BlockDynamicColor
{
    protected BlockMachineComponent(final Material materialIn) {
        super(materialIn);
    }
    
    protected BlockMachineComponent(final Material materialIn, final MapColor color) {
        super(materialIn, color);
    }
    
    public int getColorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (worldIn == null || pos == null) {
            return Config.machineColor;
        }
        final TileEntity te = worldIn.func_175625_s(pos);
        if (te != null && te instanceof TileColorableMachineComponent) {
            return ((TileColorableMachineComponent)te).definedColor;
        }
        return Config.machineColor;
    }
    
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        worldIn.func_175704_b(pos, pos);
        return true;
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public boolean func_149716_u() {
        return true;
    }
    
    @Nullable
    public TileEntity createTileEntity(final World world, final IBlockState state) {
        return new TileColorableMachineComponent();
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TileColorableMachineComponent();
    }
}
