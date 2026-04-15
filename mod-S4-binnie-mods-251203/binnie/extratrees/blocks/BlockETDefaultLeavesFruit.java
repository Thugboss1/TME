// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks;

import forestry.api.arboriculture.ILeafSpriteProvider;
import binnie.extratrees.genetics.ETTreeDefinition;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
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
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.properties.IProperty;
import binnie.extratrees.blocks.property.PropertyETTypeFruit;
import java.util.ArrayList;
import java.util.List;
import forestry.arboriculture.blocks.BlockAbstractLeaves;

public abstract class BlockETDefaultLeavesFruit extends BlockAbstractLeaves
{
    private static final int VARIANTS_PER_BLOCK = 4;
    protected final int blockNumber;
    
    public static List<BlockETDefaultLeavesFruit> create() {
        final List<BlockETDefaultLeavesFruit> blocks = new ArrayList<BlockETDefaultLeavesFruit>();
        for (int blockCount = PropertyETTypeFruit.getBlockCount(4), blockNumber = 0; blockNumber < blockCount; ++blockNumber) {
            final PropertyETTypeFruit variant = PropertyETTypeFruit.create("variant", blockNumber, 4);
            final BlockETDefaultLeavesFruit block = new BlockETDefaultLeavesFruit(blockNumber) {
                @Override
                public PropertyETTypeFruit getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    public BlockETDefaultLeavesFruit(final int blockNumber) {
        this.blockNumber = blockNumber;
        final PropertyETTypeFruit variant = this.getVariant();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)variant, (Comparable)variant.getFirstType()).func_177226_a((IProperty)BlockETDefaultLeavesFruit.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockETDefaultLeavesFruit.field_176237_a, (Comparable)true));
        this.func_149663_c("leaves.default." + blockNumber);
        this.setRegistryName(new ResourceLocation("extratrees", "leaves.default.fruit." + blockNumber));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant(), (IProperty)BlockETDefaultLeavesFruit.field_176236_b, (IProperty)BlockETDefaultLeavesFruit.field_176237_a });
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack mainHand = player.func_184586_b(EnumHand.MAIN_HAND);
        final ItemStack offHand = player.func_184586_b(EnumHand.OFF_HAND);
        if (!mainHand.func_190926_b() || !offHand.func_190926_b()) {
            return false;
        }
        final ITree tree = this.getTree((IBlockAccess)world, pos);
        if (tree == null) {
            return false;
        }
        final IFruitProvider fruitProvider = tree.getGenome().getFruitProvider();
        final NonNullList<ItemStack> products = (NonNullList<ItemStack>)tree.produceStacks(world, pos, fruitProvider.getRipeningPeriod());
        world.func_180501_a(pos, ModuleArboriculture.getBlocks().getDefaultLeaves(tree.getIdent()), 2);
        for (final ItemStack fruit : products) {
            ItemHandlerHelper.giveItemToPlayer(player, fruit);
        }
        return true;
    }
    
    protected void getLeafDrop(final NonNullList<ItemStack> drops, final World world, @Nullable final GameProfile playerProfile, final BlockPos pos, final float saplingModifier, final int fortune) {
        final ITree tree = this.getTree((IBlockAccess)world, pos);
        if (tree == null) {
            return;
        }
        final List<ITree> saplings = tree.getSaplings(world, playerProfile, pos, saplingModifier);
        for (final ITree sapling : saplings) {
            if (sapling != null) {
                drops.add((Object)TreeManager.treeRoot.getMemberStack((IIndividual)sapling, (ISpeciesType)EnumGermlingType.SAPLING));
            }
        }
        final ITreeGenome genome = tree.getGenome();
        final IFruitProvider fruitProvider = genome.getFruitProvider();
        if (fruitProvider.isFruitLeaf(genome, world, pos)) {
            final NonNullList<ItemStack> produceStacks = (NonNullList<ItemStack>)tree.produceStacks(world, pos, Integer.MAX_VALUE);
            drops.addAll((Collection)produceStacks);
        }
    }
    
    public int getBlockNumber() {
        return this.blockNumber;
    }
    
    public abstract PropertyETTypeFruit getVariant();
    
    @Nullable
    public PropertyETTypeFruit.LeafVariant getLeafVariant(final IBlockState blockState) {
        if (blockState.func_177230_c() == this) {
            return (PropertyETTypeFruit.LeafVariant)blockState.func_177229_b((IProperty)this.getVariant());
        }
        return null;
    }
    
    public int func_180651_a(final IBlockState state) {
        final PropertyETTypeFruit.LeafVariant treeDefinition = this.getLeafVariant(state);
        if (treeDefinition == null) {
            return 0;
        }
        return treeDefinition.metadata - this.blockNumber * 4;
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)this.getTreeType(meta)).func_177226_a((IProperty)BlockETDefaultLeavesFruit.field_176237_a, (Comparable)((meta & 0x4) == 0x0)).func_177226_a((IProperty)BlockETDefaultLeavesFruit.field_176236_b, (Comparable)((meta & 0x8) > 0));
    }
    
    public int func_176201_c(final IBlockState state) {
        int i = this.func_180651_a(state);
        if (!(boolean)state.func_177229_b((IProperty)BlockETDefaultLeavesFruit.field_176237_a)) {
            i |= 0x4;
        }
        if (state.func_177229_b((IProperty)BlockETDefaultLeavesFruit.field_176236_b)) {
            i |= 0x8;
        }
        return i;
    }
    
    public PropertyETTypeFruit.LeafVariant getTreeType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.blockNumber * 4;
        return PropertyETTypeFruit.getVariant(variantMeta);
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final PropertyETTypeFruit.LeafVariant type = this.getTreeType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)type);
    }
    
    protected ITree getTree(final IBlockAccess world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        final PropertyETTypeFruit.LeafVariant treeDefinition = this.getLeafVariant(blockState);
        if (treeDefinition != null) {
            return treeDefinition.definition.getIndividual();
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IBlockState state : this.field_176227_L.func_177619_a()) {
            final int meta = this.func_176201_c(state);
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation("extratrees:leaves.default.fruit." + this.blockNumber, "inventory"));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        final PropertyETTypeFruit.LeafVariant variant = this.getLeafVariant(state);
        ETTreeDefinition treeDefinition;
        if (variant != null) {
            treeDefinition = variant.definition;
        }
        else {
            treeDefinition = ETTreeDefinition.OrchardApple;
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
