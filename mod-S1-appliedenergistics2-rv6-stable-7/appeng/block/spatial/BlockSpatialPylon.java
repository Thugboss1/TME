// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.spatial;

import net.minecraft.util.BlockRenderLayer;
import appeng.tile.spatial.TileSpatialPylon;
import net.minecraft.world.World;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.material.Material;
import appeng.helpers.AEGlassMaterial;
import appeng.client.render.spatial.SpatialPylonStateProperty;
import appeng.block.AEBaseTileBlock;

public class BlockSpatialPylon extends AEBaseTileBlock
{
    public static final SpatialPylonStateProperty STATE;
    
    public BlockSpatialPylon() {
        super(AEGlassMaterial.INSTANCE);
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, this.getAEStates(), new IUnlistedProperty[] { (IUnlistedProperty)BlockSpatialPylon.STATE });
    }
    
    @Override
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IExtendedBlockState extState = (IExtendedBlockState)state;
        return (IBlockState)extState.withProperty((IUnlistedProperty)BlockSpatialPylon.STATE, (Object)this.getDisplayState(world, pos));
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileSpatialPylon tsp = this.getTileEntity((IBlockAccess)world, pos);
        if (tsp != null) {
            tsp.neighborChanged();
        }
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess w, final BlockPos pos) {
        final TileSpatialPylon tsp = this.getTileEntity(w, pos);
        if (tsp != null) {
            return tsp.getLightValue();
        }
        return super.getLightValue(state, w, pos);
    }
    
    private int getDisplayState(final IBlockAccess world, final BlockPos pos) {
        final TileSpatialPylon te = this.getTileEntity(world, pos);
        if (te == null) {
            return 0;
        }
        return te.getDisplayBits();
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    static {
        STATE = new SpatialPylonStateProperty();
    }
}
