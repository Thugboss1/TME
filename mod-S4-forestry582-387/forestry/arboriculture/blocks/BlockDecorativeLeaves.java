// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import forestry.api.arboriculture.ILeafSpriteProvider;
import forestry.api.arboriculture.IFruitProvider;
import forestry.api.arboriculture.ITreeGenome;
import java.util.Collections;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumFacing;
import forestry.core.proxy.Proxies;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.SoundType;
import forestry.api.core.Tabs;
import net.minecraft.block.material.Material;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.common.IShearable;
import forestry.core.blocks.IColoredBlock;
import forestry.api.core.IItemModelRegister;
import net.minecraft.block.Block;

public abstract class BlockDecorativeLeaves extends Block implements IItemModelRegister, IColoredBlock, IShearable
{
    private static final int VARIANTS_PER_BLOCK = 16;
    private final int blockNumber;
    
    public static List<BlockDecorativeLeaves> create() {
        final List<BlockDecorativeLeaves> blocks = new ArrayList<BlockDecorativeLeaves>();
        for (int blockCount = PropertyTreeType.getBlockCount(16), blockNumber = 0; blockNumber < blockCount; ++blockNumber) {
            final PropertyTreeType variant = PropertyTreeType.create("variant", blockNumber, 16);
            final BlockDecorativeLeaves block = new BlockDecorativeLeaves(blockNumber) {
                @Override
                public PropertyTreeType getVariant() {
                    return variant;
                }
            };
            blocks.add(block);
        }
        return blocks;
    }
    
    public BlockDecorativeLeaves(final int blockNumber) {
        super(Material.field_151584_j);
        this.blockNumber = blockNumber;
        this.func_149647_a(Tabs.tabArboriculture);
        this.func_149711_c(0.2f);
        this.func_149713_g(1);
        this.func_149672_a(SoundType.field_185850_c);
    }
    
    public int getBlockNumber() {
        return this.blockNumber;
    }
    
    public abstract PropertyTreeType getVariant();
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)this.getVariant() });
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        for (final IBlockState state : this.func_176194_O().func_177619_a()) {
            final int meta = this.func_176201_c(state);
            final ItemStack itemStack = new ItemStack((Block)this, 1, meta);
            list.add((Object)itemStack);
        }
    }
    
    @Nullable
    public AxisAlignedBB func_180646_a(final IBlockState blockState, final IBlockAccess worldIn, final BlockPos pos) {
        final TreeDefinition treeDefinition = (TreeDefinition)blockState.func_177229_b((IProperty)this.getVariant());
        if (TreeDefinition.Willow.equals(treeDefinition)) {
            return null;
        }
        return super.func_180646_a(blockState, worldIn, pos);
    }
    
    public void func_180634_a(final World worldIn, final BlockPos pos, final IBlockState state, final Entity entityIn) {
        entityIn.field_70159_w *= 0.4;
        entityIn.field_70179_y *= 0.4;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        if (!Proxies.render.fancyGraphicsEnabled()) {
            final TreeDefinition treeDefinition = (TreeDefinition)state.func_177229_b((IProperty)this.getVariant());
            return !TreeDefinition.Willow.equals(treeDefinition);
        }
        return false;
    }
    
    public boolean func_176214_u(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState blockState, final IBlockAccess blockAccess, final BlockPos pos, final EnumFacing side) {
        return (Proxies.render.fancyGraphicsEnabled() || blockAccess.func_180495_p(pos.func_177972_a(side)).func_177230_c() != this) && super.func_176225_a(blockState, blockAccess, pos, side);
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT_MIPPED;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (final IBlockState state : this.field_176227_L.func_177619_a()) {
            final int meta = this.func_176201_c(state);
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation("forestry:leaves.decorative." + this.blockNumber, "inventory"));
        }
    }
    
    public IBlockState func_176203_a(final int meta) {
        final TreeDefinition type = this.getTreeType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)type);
    }
    
    public TreeDefinition getTreeType(final int meta) {
        final int variantCount = this.getVariant().func_177700_c().size();
        final int variantMeta = meta % variantCount + this.blockNumber * 16;
        return TreeDefinition.byMetadata(variantMeta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return this.func_180651_a(state);
    }
    
    public int func_180651_a(final IBlockState state) {
        return ((TreeDefinition)state.func_177229_b((IProperty)this.getVariant())).getMetadata() - this.blockNumber * 16;
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
    }
    
    public IBlockState getStateForPlacement(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer, final EnumHand hand) {
        final TreeDefinition type = this.getTreeType(meta);
        return this.func_176223_P().func_177226_a((IProperty)this.getVariant(), (Comparable)type);
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return 60;
    }
    
    public boolean isFlammable(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return true;
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        if (face == EnumFacing.DOWN) {
            return 20;
        }
        if (face != EnumFacing.UP) {
            return 10;
        }
        return 5;
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        return true;
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final IBlockState state = world.func_180495_p(pos);
        return Collections.singletonList(new ItemStack((Block)this, 1, this.func_180651_a(state)));
    }
    
    @SideOnly(Side.CLIENT)
    public int colorMultiplier(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        final TreeDefinition treeDefinition = (TreeDefinition)state.func_177229_b((IProperty)this.getVariant());
        final ITreeGenome genome = treeDefinition.getGenome();
        if (tintIndex == 2) {
            final IFruitProvider fruitProvider = genome.getFruitProvider();
            return fruitProvider.getDecorativeColor();
        }
        final ILeafSpriteProvider spriteProvider = genome.getPrimary().getLeafSpriteProvider();
        return spriteProvider.getColor(false);
    }
}
