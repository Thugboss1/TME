// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.block;

import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.item.ItemBlock;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.tile.routing.TileMasterRoutingNode;
import WayofTime.bloodmagic.tile.routing.TileRoutingNode;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import WayofTime.bloodmagic.BloodMagic;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.PropertyBool;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.block.Block;

public class BlockRoutingNode extends Block implements IBMBlock, IVariantProvider
{
    public static final PropertyBool UP;
    public static final PropertyBool DOWN;
    public static final PropertyBool NORTH;
    public static final PropertyBool EAST;
    public static final PropertyBool SOUTH;
    public static final PropertyBool WEST;
    protected static final AxisAlignedBB AABB;
    
    public BlockRoutingNode() {
        super(Material.field_151576_e);
        this.func_149647_a(BloodMagic.TAB_BM);
        this.func_149711_c(2.0f);
        this.func_149752_b(5.0f);
        this.setHarvestLevel("pickaxe", 2);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockRoutingNode.DOWN, (Comparable)false).func_177226_a((IProperty)BlockRoutingNode.UP, (Comparable)false).func_177226_a((IProperty)BlockRoutingNode.NORTH, (Comparable)false).func_177226_a((IProperty)BlockRoutingNode.EAST, (Comparable)false).func_177226_a((IProperty)BlockRoutingNode.SOUTH, (Comparable)false).func_177226_a((IProperty)BlockRoutingNode.WEST, (Comparable)false));
    }
    
    public boolean canConnectRedstone(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return true;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockRoutingNode.AABB;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean canRenderInLayer(final IBlockState state, final BlockRenderLayer layer) {
        return layer == BlockRenderLayer.CUTOUT_MIPPED || layer == BlockRenderLayer.TRANSLUCENT;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P();
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public IBlockState func_176221_a(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        return state.func_177226_a((IProperty)BlockRoutingNode.UP, (Comparable)this.shouldConnect(state, worldIn, pos.func_177984_a(), EnumFacing.DOWN)).func_177226_a((IProperty)BlockRoutingNode.DOWN, (Comparable)this.shouldConnect(state, worldIn, pos.func_177977_b(), EnumFacing.UP)).func_177226_a((IProperty)BlockRoutingNode.NORTH, (Comparable)this.shouldConnect(state, worldIn, pos.func_177978_c(), EnumFacing.SOUTH)).func_177226_a((IProperty)BlockRoutingNode.EAST, (Comparable)this.shouldConnect(state, worldIn, pos.func_177974_f(), EnumFacing.WEST)).func_177226_a((IProperty)BlockRoutingNode.SOUTH, (Comparable)this.shouldConnect(state, worldIn, pos.func_177968_d(), EnumFacing.NORTH)).func_177226_a((IProperty)BlockRoutingNode.WEST, (Comparable)this.shouldConnect(state, worldIn, pos.func_177976_e(), EnumFacing.EAST));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockRoutingNode.UP, (IProperty)BlockRoutingNode.DOWN, (IProperty)BlockRoutingNode.NORTH, (IProperty)BlockRoutingNode.EAST, (IProperty)BlockRoutingNode.WEST, (IProperty)BlockRoutingNode.SOUTH });
    }
    
    public boolean shouldConnect(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing attachedSide) {
        final IBlockState blockState = world.func_180495_p(pos);
        final Block block = blockState.func_177230_c();
        return block.func_149688_o(blockState).func_76218_k() && blockState.func_185917_h();
    }
    
    public void func_180663_b(final World world, final BlockPos pos, final IBlockState blockState) {
        if (!world.field_72995_K) {
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof TileRoutingNode) {
                ((TileRoutingNode)tile).removeAllConnections();
            }
            else if (tile instanceof TileMasterRoutingNode) {
                ((TileMasterRoutingNode)tile).removeAllConnections();
            }
        }
        super.func_180663_b(world, pos, blockState);
    }
    
    public ItemBlock getItem() {
        return new ItemBlock((Block)this);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"inventory");
    }
    
    static {
        UP = PropertyBool.func_177716_a("up");
        DOWN = PropertyBool.func_177716_a("down");
        NORTH = PropertyBool.func_177716_a("north");
        EAST = PropertyBool.func_177716_a("east");
        SOUTH = PropertyBool.func_177716_a("south");
        WEST = PropertyBool.func_177716_a("west");
        AABB = new AxisAlignedBB(0.3779999911785126, 0.3779999911785126, 0.3779999911785126, 0.625, 0.625, 0.625);
    }
}
