// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.ITreeGenome;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.core.proxy.Proxies;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.ITree;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import javax.annotation.Nullable;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import java.util.ArrayList;
import java.util.List;

public abstract class BlockDefaultLeaves extends BlockAbstractLeaves
{
    private static final int VARIANTS_PER_BLOCK = 4;
    protected final int blockNumber;
    
    public static List<BlockDefaultLeaves> create() {
        final List<BlockDefaultLeaves> blocks = new ArrayList<BlockDefaultLeaves>();
        for (int blockCount = PropertyTreeType.getBlockCount(4), blockNumber = 0; blockNumber < blockCount; ++blockNumber) {
            final PropertyTreeType variant = PropertyTreeType.create("variant", blockNumber, 4);
            final BlockDefaultLeaves block = new BlockDefaultLeaves(blockNumber) {
                public PropertyTreeType getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    public BlockDefaultLeaves(final int blockNumber) {
        this.blockNumber = blockNumber;
        final PropertyTreeType variant = this.getVariant();
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)variant, (Comparable)variant.getFirstType()).func_177226_a((IProperty)BlockDefaultLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockDefaultLeaves.field_176237_a, (Comparable)true));
    }
    
    public int getBlockNumber() {
        return this.blockNumber;
    }
    
    protected abstract PropertyTreeType getVariant();
    
    @Nullable
    public TreeDefinition getTreeDefinition(final IBlockState blockState) {
        if (blockState.func_177230_c() == this) {
            return (TreeDefinition)blockState.func_177229_b((IProperty)this.getVariant());
        }
        return null;
    }
    
    public int func_180651_a(final IBlockState state) {
        final TreeDefinition treeDefinition = this.getTreeDefinition(state);
        if (treeDefinition == null) {
            return 0;
        }
        return treeDefinition.getMetadata() - this.blockNumber * 4;
    }
    
    @Override
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)this.getTreeType(meta)).func_177226_a((IProperty)BlockDefaultLeaves.field_176237_a, (Comparable)((meta & 0x4) == 0x0)).func_177226_a((IProperty)BlockDefaultLeaves.field_176236_b, (Comparable)((meta & 0x8) > 0));
    }
    
    @Override
    public int func_176201_c(final IBlockState state) {
        int i = this.func_180651_a(state);
        if (!(boolean)state.func_177229_b((IProperty)BlockDefaultLeaves.field_176237_a)) {
            i |= 0x4;
        }
        if (state.func_177229_b((IProperty)BlockDefaultLeaves.field_176236_b)) {
            i |= 0x8;
        }
        return i;
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant(), (IProperty)BlockDefaultLeaves.field_176236_b, (IProperty)BlockDefaultLeaves.field_176237_a });
    }
    
    public TreeDefinition getTreeType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.blockNumber * 4;
        return TreeDefinition.byMetadata(variantMeta);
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
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final TreeDefinition type = this.getTreeType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)type);
    }
    
    @Override
    protected ITree getTree(final IBlockAccess world, final BlockPos pos) {
        final IBlockState blockState = world.func_180495_p(pos);
        final TreeDefinition treeDefinition = this.getTreeDefinition(blockState);
        if (treeDefinition != null) {
            return treeDefinition.getIndividual();
        }
        return null;
    }
    
    @Override
    public final boolean func_149662_c(final IBlockState state) {
        if (!Proxies.render.fancyGraphicsEnabled()) {
            final TreeDefinition treeDefinition = (TreeDefinition)state.func_177229_b((IProperty)this.getVariant());
            return !TreeDefinition.Willow.equals(treeDefinition);
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IBlockState state : this.field_176227_L.func_177619_a()) {
            final int meta = this.func_176201_c(state);
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation("forestry:leaves.default." + this.blockNumber, "inventory"));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        TreeDefinition treeDefinition = this.getTreeDefinition(state);
        if (treeDefinition == null) {
            treeDefinition = TreeDefinition.Oak;
        }
        final ITreeGenome genome = treeDefinition.getGenome();
        final ILeafSpriteProvider spriteProvider = genome.getPrimary().getLeafSpriteProvider();
        return spriteProvider.getColor(false);
    }
}
