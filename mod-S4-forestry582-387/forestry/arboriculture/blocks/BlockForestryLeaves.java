// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.arboriculture.ModuleArboriculture;
import net.minecraft.client.Minecraft;
import forestry.api.lepidopterology.IButterfly;
import forestry.core.utils.ItemStackUtil;
import forestry.api.lepidopterology.EnumFlutterType;
import forestry.api.lepidopterology.ButterflyManager;
import forestry.api.core.IToolScoop;
import net.minecraftforge.items.ItemHandlerHelper;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import java.util.Iterator;
import java.util.List;
import java.util.Collection;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.TreeManager;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileLeaves;
import forestry.api.arboriculture.ITree;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.ExtendedBlockState;
import forestry.core.blocks.properties.UnlistedBlockAccess;
import forestry.core.blocks.properties.UnlistedBlockPos;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.IGrowable;
import net.minecraft.block.ITileEntityProvider;

public class BlockForestryLeaves extends BlockAbstractLeaves implements ITileEntityProvider, IGrowable
{
    public BlockForestryLeaves() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockForestryLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockForestryLeaves.field_176237_a, (Comparable)true));
    }
    
    protected BlockStateContainer func_180661_e() {
        return (BlockStateContainer)new ExtendedBlockState((Block)this, new IProperty[] { (IProperty)BlockForestryLeaves.field_176237_a, (IProperty)BlockForestryLeaves.field_176236_b }, new IUnlistedProperty[] { (IUnlistedProperty)UnlistedBlockPos.POS, (IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS });
    }
    
    @Override
    protected ITree getTree(final IBlockAccess world, final BlockPos pos) {
        final TileLeaves leaves = TileUtil.getTile(world, pos, TileLeaves.class);
        if (leaves != null) {
            final ITree tree = leaves.getTree();
            if (tree != null) {
                return tree;
            }
        }
        return null;
    }
    
    @Override
    public void func_180650_b(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
        super.func_180650_b(world, pos, state, rand);
        final TileLeaves tileLeaves = TileUtil.getTile((IBlockAccess)world, pos, TileLeaves.class);
        if (tileLeaves != null && !tileLeaves.func_145837_r() && rand.nextFloat() <= 0.1) {
            tileLeaves.onBlockTick(world, pos, state, rand);
        }
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        int i = 0;
        if (!(boolean)state.func_177229_b((IProperty)BlockForestryLeaves.field_176237_a)) {
            i |= 0x4;
        }
        if (state.func_177229_b((IProperty)BlockForestryLeaves.field_176236_b)) {
            i |= 0x8;
        }
        return i;
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockForestryLeaves.field_176237_a, (Comparable)((meta & 0x4) == 0x0)).func_177226_a((IProperty)BlockForestryLeaves.field_176236_b, (Comparable)((meta & 0x8) > 0));
    }
    
    public IBlockState getExtendedState(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return (IBlockState)((IExtendedBlockState)super.getExtendedState(state, world, pos)).withProperty((IUnlistedProperty)UnlistedBlockPos.POS, (Object)pos).withProperty((IUnlistedProperty)UnlistedBlockAccess.BLOCKACCESS, (Object)world);
    }
    
    public TileEntity func_149915_a(final World world, final int meta) {
        return new TileLeaves();
    }
    
    @Override
    protected void getLeafDrop(final NonNullList<ItemStack> drops, final World world, @Nullable final GameProfile playerProfile, final BlockPos pos, final float saplingModifier, final int fortune) {
        final TileLeaves tile = TileUtil.getTile((IBlockAccess)world, pos, TileLeaves.class);
        if (tile == null) {
            return;
        }
        final ITree tree = tile.getTree();
        if (tree == null) {
            return;
        }
        final List<ITree> saplings = tree.getSaplings(world, playerProfile, pos, saplingModifier);
        for (final ITree sapling : saplings) {
            if (sapling != null) {
                drops.add((Object)TreeManager.treeRoot.getMemberStack(sapling, EnumGermlingType.SAPLING));
            }
        }
        if (tile.hasFruit()) {
            drops.addAll((Collection)tree.produceStacks(world, pos, tile.getRipeningTime()));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation("forestry:leaves", "inventory"));
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileLeaves leaves = TileUtil.getTile((IBlockAccess)world, pos, TileLeaves.class);
        if (leaves != null) {
            final IButterfly caterpillar = leaves.getCaterpillar();
            final ItemStack heldItem = player.func_184586_b(hand);
            final ItemStack otherHand = player.func_184586_b((hand == EnumHand.MAIN_HAND) ? EnumHand.OFF_HAND : EnumHand.MAIN_HAND);
            if (heldItem.func_190926_b() && otherHand.func_190926_b()) {
                if (leaves.hasFruit() && leaves.getRipeness() >= 0.9f) {
                    final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, state);
                    NetworkUtil.sendNetworkPacket(packet, pos, world);
                    for (final ItemStack fruit : leaves.pickFruit(ItemStack.field_190927_a)) {
                        ItemHandlerHelper.giveItemToPlayer(player, fruit);
                    }
                    return true;
                }
            }
            else if (heldItem.func_77973_b() instanceof IToolScoop && caterpillar != null) {
                final ItemStack butterfly = ButterflyManager.butterflyRoot.getMemberStack(caterpillar, EnumFlutterType.CATERPILLAR);
                ItemStackUtil.dropItemStackAsEntity(butterfly, world, pos);
                leaves.setCaterpillar(null);
                return true;
            }
        }
        return false;
    }
    
    public boolean func_176473_a(final World world, final BlockPos pos, final IBlockState state, final boolean isClient) {
        final TileLeaves leafTile = TileUtil.getTile((IBlockAccess)world, pos, TileLeaves.class);
        return leafTile != null && leafTile.hasFruit() && leafTile.getRipeness() < 1.0f;
    }
    
    public boolean func_180670_a(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        return true;
    }
    
    public void func_176474_b(final World world, final Random rand, final BlockPos pos, final IBlockState state) {
        final TileLeaves leafTile = TileUtil.getTile((IBlockAccess)world, pos, TileLeaves.class);
        if (leafTile != null) {
            leafTile.addRipeness(0.5f);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        if (worldIn != null && pos != null) {
            final TileLeaves leaves = TileUtil.getTile(worldIn, pos, TileLeaves.class);
            if (leaves != null) {
                if (tintIndex == 2) {
                    return leaves.getFruitColour();
                }
                final EntityPlayer thePlayer = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
                return leaves.getFoliageColour(thePlayer);
            }
        }
        return ModuleArboriculture.proxy.getFoliageColorBasic();
    }
}
