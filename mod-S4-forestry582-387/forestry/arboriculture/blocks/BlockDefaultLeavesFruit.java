// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.ILeafSpriteProvider;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.arboriculture.genetics.TreeDefinition;
import forestry.core.proxy.Proxies;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.arboriculture.ITreeGenome;
import java.util.Collection;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.TreeManager;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.arboriculture.ITree;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import forestry.arboriculture.ModuleArboriculture;
import net.minecraft.world.IBlockAccess;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketFXSignal;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import java.util.ArrayList;
import java.util.List;

public abstract class BlockDefaultLeavesFruit extends BlockAbstractLeaves
{
    private static final int VARIANTS_PER_BLOCK = 4;
    protected final int blockNumber;
    
    public static List<BlockDefaultLeavesFruit> create() {
        final List<BlockDefaultLeavesFruit> blocks = new ArrayList<BlockDefaultLeavesFruit>();
        for (int blockCount = PropertyTreeTypeFruit.getBlockCount(4), blockNumber = 0; blockNumber < blockCount; ++blockNumber) {
            final PropertyTreeTypeFruit variant = PropertyTreeTypeFruit.create("variant", blockNumber, 4);
            final BlockDefaultLeavesFruit block = new BlockDefaultLeavesFruit(blockNumber) {
                public PropertyTreeTypeFruit getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    public BlockDefaultLeavesFruit(final int blockNumber) {
        this.blockNumber = blockNumber;
        final PropertyTreeTypeFruit variant = this.getVariant();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)variant, (Comparable)variant.getFirstType()).func_177226_a((IProperty)BlockDefaultLeavesFruit.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockDefaultLeavesFruit.field_176237_a, (Comparable)true));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant(), (IProperty)BlockDefaultLeavesFruit.field_176236_b, (IProperty)BlockDefaultLeavesFruit.field_176237_a });
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack mainHand = player.func_184586_b(EnumHand.MAIN_HAND);
        final ItemStack offHand = player.func_184586_b(EnumHand.OFF_HAND);
        if (!mainHand.func_190926_b() || !offHand.func_190926_b()) {
            return false;
        }
        final PacketFXSignal packet = new PacketFXSignal(PacketFXSignal.VisualFXType.BLOCK_BREAK, PacketFXSignal.SoundFXType.BLOCK_BREAK, pos, state);
        NetworkUtil.sendNetworkPacket(packet, pos, world);
        final ITree tree = this.getTree((IBlockAccess)world, pos);
        if (tree == null) {
            return false;
        }
        final IFruitProvider fruitProvider = tree.getGenome().getFruitProvider();
        final NonNullList<ItemStack> products = tree.produceStacks(world, pos, fruitProvider.getRipeningPeriod());
        world.func_180501_a(pos, ModuleArboriculture.getBlocks().getDefaultLeaves(tree.getIdent()), 2);
        for (final ItemStack fruit : products) {
            ItemHandlerHelper.giveItemToPlayer(player, fruit);
        }
        return true;
    }
    
    @Override
    protected void getLeafDrop(final NonNullList<ItemStack> drops, final World world, @Nullable final GameProfile playerProfile, final BlockPos pos, final float saplingModifier, final int fortune) {
        final ITree tree = this.getTree((IBlockAccess)world, pos);
        if (tree == null) {
            return;
        }
        final List<ITree> saplings = tree.getSaplings(world, playerProfile, pos, saplingModifier);
        for (final ITree sapling : saplings) {
            if (sapling != null) {
                drops.add((Object)TreeManager.treeRoot.getMemberStack(sapling, EnumGermlingType.SAPLING));
            }
        }
        final ITreeGenome genome = tree.getGenome();
        final IFruitProvider fruitProvider = genome.getFruitProvider();
        if (fruitProvider.isFruitLeaf(genome, world, pos)) {
            final NonNullList<ItemStack> produceStacks = tree.produceStacks(world, pos, Integer.MAX_VALUE);
            drops.addAll((Collection)produceStacks);
        }
    }
    
    public int getBlockNumber() {
        return this.blockNumber;
    }
    
    protected abstract PropertyTreeTypeFruit getVariant();
    
    @Nullable
    public PropertyTreeTypeFruit.LeafVariant getLeafVariant(final IBlockState blockState) {
        if (blockState.func_177230_c() == this) {
            return (PropertyTreeTypeFruit.LeafVariant)blockState.func_177229_b((IProperty)this.getVariant());
        }
        return null;
    }
    
    public int func_180651_a(final IBlockState state) {
        final PropertyTreeTypeFruit.LeafVariant treeDefinition = this.getLeafVariant(state);
        if (treeDefinition == null) {
            return 0;
        }
        return treeDefinition.metadata - this.blockNumber * 4;
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)this.getTreeType(meta)).func_177226_a((IProperty)BlockDefaultLeavesFruit.field_176237_a, (Comparable)((meta & 0x4) == 0x0)).func_177226_a((IProperty)BlockDefaultLeavesFruit.field_176236_b, (Comparable)((meta & 0x8) > 0));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        int i = this.func_180651_a(state);
        if (!(boolean)state.func_177229_b((IProperty)BlockDefaultLeavesFruit.field_176237_a)) {
            i |= 0x4;
        }
        if (state.func_177229_b((IProperty)BlockDefaultLeavesFruit.field_176236_b)) {
            i |= 0x8;
        }
        return i;
    }
    
    public PropertyTreeTypeFruit.LeafVariant getTreeType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.blockNumber * 4;
        return PropertyTreeTypeFruit.getVariant(variantMeta);
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final PropertyTreeTypeFruit.LeafVariant type = this.getTreeType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)type);
    }
    
    @Override
    protected ITree getTree(final IBlockAccess world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        final PropertyTreeTypeFruit.LeafVariant treeDefinition = this.getLeafVariant(blockState);
        if (treeDefinition != null) {
            return treeDefinition.definition.getIndividual();
        }
        return null;
    }
    
    @Override
    public final boolean func_149662_c(final IBlockState state) {
        if (!Proxies.render.fancyGraphicsEnabled()) {
            final PropertyTreeTypeFruit.LeafVariant treeDefinition = (PropertyTreeTypeFruit.LeafVariant)state.func_177229_b((IProperty)this.getVariant());
            return !TreeDefinition.Willow.equals(treeDefinition.definition);
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IBlockState state : this.field_176227_L.func_177619_a()) {
            final int meta = this.func_176201_c(state);
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation("forestry:leaves.default.fruit." + this.blockNumber, "inventory"));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        final PropertyTreeTypeFruit.LeafVariant variant = this.getLeafVariant(state);
        TreeDefinition treeDefinition;
        if (variant != null) {
            treeDefinition = variant.definition;
        }
        else {
            treeDefinition = TreeDefinition.Oak;
        }
        final ITreeGenome genome = treeDefinition.getGenome();
        if (tintIndex == 2) {
            final IFruitProvider fruitProvider = genome.getFruitProvider();
            return fruitProvider.getDecorativeColor();
        }
        final ILeafSpriteProvider spriteProvider = genome.getPrimary().getLeafSpriteProvider();
        return spriteProvider.getColor(false);
    }
}
