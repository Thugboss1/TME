// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.networking;

import net.minecraft.util.IStringSerializable;
import net.minecraft.world.World;
import net.minecraft.util.BlockRenderLayer;
import appeng.tile.networking.TileController;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyEnum;
import appeng.block.AEBaseTileBlock;

public class BlockController extends AEBaseTileBlock
{
    public static final PropertyEnum<ControllerBlockState> CONTROLLER_STATE;
    public static final PropertyEnum<ControllerRenderType> CONTROLLER_TYPE;
    
    public BlockController() {
        super(Material.field_151573_f);
        this.func_149711_c(6.0f);
        this.func_180632_j(this.func_176223_P().func_177226_a((IProperty)BlockController.CONTROLLER_STATE, (Comparable)ControllerBlockState.offline).func_177226_a((IProperty)BlockController.CONTROLLER_TYPE, (Comparable)ControllerRenderType.block));
    }
    
    @Override
    protected IProperty[] getAEStates() {
        return new IProperty[] { (IProperty)BlockController.CONTROLLER_STATE, (IProperty)BlockController.CONTROLLER_TYPE };
    }
    
    @Override
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, this.getAEStates());
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        ControllerRenderType type = ControllerRenderType.block;
        final int x = pos.func_177958_n();
        final int y = pos.func_177956_o();
        final int z = pos.func_177952_p();
        final boolean xx = this.getTileEntity(world, x - 1, y, z) instanceof TileController && this.getTileEntity(world, x + 1, y, z) instanceof TileController;
        final boolean yy = this.getTileEntity(world, x, y - 1, z) instanceof TileController && this.getTileEntity(world, x, y + 1, z) instanceof TileController;
        final boolean zz = this.getTileEntity(world, x, y, z - 1) instanceof TileController && this.getTileEntity(world, x, y, z + 1) instanceof TileController;
        if (xx && !yy && !zz) {
            type = ControllerRenderType.column_x;
        }
        else if (!xx && yy && !zz) {
            type = ControllerRenderType.column_y;
        }
        else if (!xx && !yy && zz) {
            type = ControllerRenderType.column_z;
        }
        else if (((xx + yy + zz) ? 1 : 0) >= 2) {
            final int v = (Math.abs(x) + Math.abs(y) + Math.abs(z)) % 2;
            if (v == 0) {
                type = ControllerRenderType.inside_a;
            }
            else {
                type = ControllerRenderType.inside_b;
            }
        }
        return state.func_177226_a((IProperty)BlockController.CONTROLLER_TYPE, (Comparable)type);
    }
    
    @Override
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state;
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        return ((ControllerBlockState)state.func_177229_b((IProperty)BlockController.CONTROLLER_STATE)).ordinal();
    }
    
    public IBlockState func_176203_a(final int meta) {
        final ControllerBlockState state = ControllerBlockState.values()[meta];
        return this.func_176223_P().func_177226_a((IProperty)BlockController.CONTROLLER_STATE, (Comparable)state);
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        final TileController tc = this.getTileEntity((IBlockAccess)world, pos);
        if (tc != null) {
            tc.onNeighborChange(false);
        }
    }
    
    static {
        CONTROLLER_STATE = PropertyEnum.func_177709_a("state", (Class)ControllerBlockState.class);
        CONTROLLER_TYPE = PropertyEnum.func_177709_a("type", (Class)ControllerRenderType.class);
    }
    
    public enum ControllerBlockState implements IStringSerializable
    {
        offline, 
        online, 
        conflicted;
        
        public String func_176610_l() {
            return this.name();
        }
    }
    
    public enum ControllerRenderType implements IStringSerializable
    {
        block, 
        column_x, 
        column_y, 
        column_z, 
        inside_a, 
        inside_b;
        
        public String func_176610_l() {
            return this.name();
        }
    }
}
