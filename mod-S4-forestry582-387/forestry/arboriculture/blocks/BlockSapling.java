// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import java.util.Random;
import forestry.core.utils.ItemStackUtil;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import forestry.api.arboriculture.ITree;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import forestry.arboriculture.render.SaplingStateMapper;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.block.properties.IProperty;
import forestry.core.tiles.TileUtil;
import net.minecraft.util.BlockRenderLayer;
import javax.annotation.Nullable;
import forestry.arboriculture.tiles.TileSapling;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.AxisAlignedBB;
import forestry.api.core.IItemModelRegister;
import forestry.api.core.IStateMapperRegister;
import net.minecraft.block.IGrowable;

public class BlockSapling extends BlockTreeContainer implements IGrowable, IStateMapperRegister, IItemModelRegister
{
    protected static final AxisAlignedBB SAPLING_AABB;
    public static final PropertyTree TREE;
    
    public BlockSapling() {
        super(Material.field_151585_k);
        this.func_149672_a(SoundType.field_185850_c);
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockSapling.SAPLING_AABB;
    }
    
    public TileEntity func_149915_a(final World var1, final int meta) {
        return new TileSapling();
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        return null;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean isNormalCube(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return false;
    }
    
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public int func_176201_c(final IBlockState state) {
        return 0;
    }
    
    public IBlockState func_176221_a(IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileSapling sapling = TileUtil.getTile(world, pos, TileSapling.class);
        if (sapling != null && sapling.getTree() != null) {
            state = state.func_177226_a((IProperty)BlockSapling.TREE, (Comparable)sapling.getTree().getGenome().getPrimary());
        }
        else {
            state = state.func_177226_a((IProperty)BlockSapling.TREE, (Comparable)TreeDefinition.Oak.getGenome().getPrimary());
        }
        return state;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockSapling.TREE });
    }
    
    @SideOnly(Side.CLIENT)
    public void registerStateMapper() {
        ModelLoader.setCustomStateMapper((Block)this, (IStateMapper)new SaplingStateMapper());
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        manager.registerItemModel(item, 0, "germlings/sapling.tree_larch");
    }
    
    public static boolean canBlockStay(final IBlockAccess world, final BlockPos pos) {
        final TileSapling tile = TileUtil.getTile(world, pos, TileSapling.class);
        if (tile == null) {
            return false;
        }
        final ITree tree = tile.getTree();
        return tree != null && tree.canStay(world, pos);
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        super.func_189540_a(state, worldIn, pos, blockIn, fromPos);
        if (!worldIn.field_72995_K && !canBlockStay((IBlockAccess)worldIn, pos)) {
            dropAsSapling(worldIn, pos);
            worldIn.func_175698_g(pos);
        }
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final ItemStack drop = getDrop(world, pos);
        if (!drop.func_190926_b()) {
            drops.add((Object)drop);
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileSapling sapling = TileUtil.getTile((IBlockAccess)world, pos, TileSapling.class);
        if (sapling == null || sapling.getTree() == null) {
            return ItemStack.field_190927_a;
        }
        return TreeManager.treeRoot.getMemberStack(sapling.getTree(), EnumGermlingType.SAPLING);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        if (!world.field_72995_K && this.canHarvestBlock((IBlockAccess)world, pos, player) && !player.field_71075_bZ.field_75098_d) {
            dropAsSapling(world, pos);
        }
        return world.func_175698_g(pos);
    }
    
    private static void dropAsSapling(final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return;
        }
        final ItemStack drop = getDrop((IBlockAccess)world, pos);
        if (!drop.func_190926_b()) {
            ItemStackUtil.dropItemStackAsEntity(drop, world, pos);
        }
    }
    
    private static ItemStack getDrop(final IBlockAccess world, final BlockPos pos) {
        final TileSapling sapling = TileUtil.getTile(world, pos, TileSapling.class);
        if (sapling != null) {
            final ITree tree = sapling.getTree();
            if (tree != null) {
                return TreeManager.treeRoot.getMemberStack(tree, EnumGermlingType.SAPLING);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_180670_a(final World world, final Random rand, final BlockPos pos, final IBlockState state) {
        if (world.field_73012_v.nextFloat() >= 0.45f) {
            return false;
        }
        final TileSapling saplingTile = TileUtil.getTile((IBlockAccess)world, pos, TileSapling.class);
        return saplingTile == null || saplingTile.canAcceptBoneMeal(rand);
    }
    
    public boolean func_176473_a(final World world, final BlockPos pos, final IBlockState state, final boolean isClient) {
        return true;
    }
    
    public void func_176474_b(final World world, final Random rand, final BlockPos pos, final IBlockState state) {
        final TileSapling saplingTile = TileUtil.getTile((IBlockAccess)world, pos, TileSapling.class);
        if (saplingTile != null) {
            saplingTile.tryGrow(rand, true);
        }
    }
    
    static {
        SAPLING_AABB = new AxisAlignedBB(0.09999999403953552, 0.0, 0.09999999403953552, 0.8999999761581421, 0.800000011920929, 0.8999999761581421);
        TREE = new PropertyTree("tree");
    }
}
