// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.qnb;

import net.minecraft.world.World;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import java.util.Set;
import appeng.tile.qnb.TileQuantumBridge;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import appeng.helpers.ICustomCollision;
import appeng.block.AEBaseTileBlock;

public abstract class BlockQuantumBase extends AEBaseTileBlock implements ICustomCollision
{
    public static final PropertyBool FORMED;
    public static final QnbFormedStateProperty FORMED_STATE;
    
    public BlockQuantumBase(final Material mat) {
        super(mat);
        final float shave = 0.125f;
        this.boundingBox = new AxisAlignedBB(0.125, 0.125, 0.125, 0.875, 0.875, 0.875);
        this.func_149713_g(0);
        this.setFullSize(this.setOpaque(false));
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockQuantumBase.FORMED, (Comparable)false));
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockQuantumBase.FORMED };
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, this.getAEStates(), new IUnlistedProperty[] { (IUnlistedProperty)BlockQuantumBase.FORMED_STATE });
    }
    
    @Override
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        IExtendedBlockState extState = (IExtendedBlockState)state;
        final TileQuantumBridge bridge = this.getTileEntity(world, pos);
        if (bridge != null) {
            final QnbFormedState formedState = new QnbFormedState(bridge.getAdjacentQuantumBridges(), bridge.isCorner(), bridge.isPowered());
            extState = extState.withProperty((IUnlistedProperty)BlockQuantumBase.FORMED_STATE, (Object)formedState);
        }
        return (IBlockState)extState;
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        final TileQuantumBridge bridge = this.getTileEntity(worldIn, pos);
        if (bridge != null) {
            state = state.func_177226_a((IProperty)BlockQuantumBase.FORMED, (Comparable)bridge.isFormed());
        }
        return state;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileQuantumBridge bridge = this.getTileEntity((IBlockAccess)world, pos);
        if (bridge != null) {
            bridge.neighborUpdate();
        }
    }
    
    @Override
    public void func_180663_b(final World w, final BlockPos pos, final IBlockState state) {
        final TileQuantumBridge bridge = this.getTileEntity((IBlockAccess)w, pos);
        if (bridge != null) {
            bridge.breakCluster();
        }
        super.func_180663_b(w, pos, state);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    static {
        FORMED = PropertyBool.func_177716_a("formed");
        FORMED_STATE = new QnbFormedStateProperty();
    }
}
