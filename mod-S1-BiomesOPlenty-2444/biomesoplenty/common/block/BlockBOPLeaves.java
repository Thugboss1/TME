// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import net.minecraft.block.BlockPlanks;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import net.minecraft.stats.StatList;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.init.Items;
import biomesoplenty.api.item.BOPItems;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.renderer.color.IItemColor;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.color.IBlockColor;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraft.block.BlockLeaves;

public class BlockBOPLeaves extends BlockLeaves implements IBOPBlock
{
    public static VariantPagingHelper<BlockBOPLeaves, BOPTrees> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPLeaves.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPLeaves.currentVariantProperty = (IProperty)BlockBOPLeaves.paging.getVariantProperty(i);
            BlockBOPLeaves.paging.addBlock(i, new BlockBOPLeaves());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPLeaves.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPLeaves.field_176236_b, (IProperty)BlockBOPLeaves.field_176237_a, this.variantProperty });
    }
    
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPBlock.class;
    }
    
    public IProperty[] getPresetProperties() {
        return new IProperty[] { this.variantProperty };
    }
    
    public IProperty[] getNonRenderingProperties() {
        return new IProperty[] { (IProperty)BlockBOPLeaves.field_176236_b, (IProperty)BlockBOPLeaves.field_176237_a };
    }
    
    public String getStateName(final IBlockState state) {
        final BOPTrees tree = (BOPTrees)state.func_177229_b(this.variantProperty);
        switch (tree) {
            case RED_BIG_FLOWER:
            case YELLOW_BIG_FLOWER: {
                return tree.func_176610_l() + "_petal";
            }
            default: {
                return tree.func_176610_l() + "_leaves";
            }
        }
    }
    
    public static ColoringType getColoringType(final BOPTrees tree) {
        switch (tree) {
            case RED_BIG_FLOWER:
            case YELLOW_BIG_FLOWER:
            case BAMBOO:
            case UMBRAN:
            case DEAD:
            case ETHEREAL:
            case FIR:
            case HELLBARK:
            case JACARANDA:
            case MAGIC:
            case MAPLE:
            case ORANGE_AUTUMN:
            case ORIGIN:
            case PINK_CHERRY:
            case REDWOOD:
            case WHITE_CHERRY:
            case YELLOW_AUTUMN: {
                return ColoringType.PLAIN;
            }
            case FLOWERING: {
                return ColoringType.OVERLAY;
            }
            default: {
                return ColoringType.TINTED;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public IBlockColor getBlockColor() {
        return (IBlockColor)new IBlockColor() {
            public int func_186720_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final int tintIndex) {
                final boolean inWorld = world != null && pos != null;
                switch (BlockBOPLeaves.getColoringType((BOPTrees)state.func_177229_b(BlockBOPLeaves.this.variantProperty))) {
                    case TINTED: {
                        return inWorld ? BiomeColorHelper.func_180287_b(world, pos) : ColorizerFoliage.func_77468_c();
                    }
                    case OVERLAY: {
                        if (tintIndex == 0) {
                            return inWorld ? BiomeColorHelper.func_180287_b(world, pos) : ColorizerFoliage.func_77468_c();
                        }
                        break;
                    }
                }
                return 16777215;
            }
        };
    }
    
    @SideOnly(Side.CLIENT)
    public IItemColor getItemColor() {
        return BlockColoring.BLOCK_ITEM_COLORING;
    }
    
    private BlockBOPLeaves() {
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPLeaves.field_176236_b, (Comparable)true).func_177226_a((IProperty)BlockBOPLeaves.field_176237_a, (Comparable)true));
    }
    
    @SideOnly(Side.CLIENT)
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPLeaves.paging.getVariant(this, meta & 0x3)).func_177226_a((IProperty)BlockBOPLeaves.field_176237_a, (Comparable)((meta & 0x4) == 0x0)).func_177226_a((IProperty)BlockBOPLeaves.field_176236_b, (Comparable)((meta & 0x8) > 0));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BOPTrees tree = (BOPTrees)state.func_177229_b(this.variantProperty);
        int meta = BlockBOPLeaves.paging.getIndex(tree);
        if (!(boolean)state.func_177229_b((IProperty)BlockBOPLeaves.field_176237_a)) {
            meta |= 0x4;
        }
        if (state.func_177229_b((IProperty)BlockBOPLeaves.field_176236_b)) {
            meta |= 0x8;
        }
        return meta;
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176203_a(meta).func_177226_a((IProperty)BlockBOPLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockBOPLeaves.field_176237_a, (Comparable)false);
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return new ItemStack((Block)this, 1, this.func_176201_c(this.func_176223_P().func_177226_a(this.variantProperty, state.func_177229_b(this.variantProperty))));
    }
    
    protected ItemStack func_180643_i(final IBlockState state) {
        final IBlockState newState = state.func_177226_a((IProperty)BlockBOPLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockBOPLeaves.field_176237_a, (Comparable)false);
        return super.func_180643_i(newState);
    }
    
    protected int func_176232_d(final IBlockState state) {
        return 20;
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        final BOPTrees treeType = (BOPTrees)state.func_177229_b(this.variantProperty);
        return treeType.hasSapling() ? Item.func_150898_a((Block)BlockBOPSapling.paging.getBlock(treeType)) : null;
    }
    
    public int func_180651_a(final IBlockState state) {
        final BOPTrees treeType = (BOPTrees)state.func_177229_b(this.variantProperty);
        return treeType.hasSapling() ? BlockBOPSapling.paging.getVariantItem(treeType).func_77952_i() : 0;
    }
    
    public MapColor func_180659_g(final IBlockState state, final IBlockAccess worldIn, final BlockPos pos) {
        switch ((BOPTrees)state.func_177229_b(this.variantProperty)) {
            case YELLOW_AUTUMN: {
                return MapColor.field_151673_t;
            }
            case ORANGE_AUTUMN: {
                return MapColor.field_151676_q;
            }
            case MAGIC: {
                return MapColor.field_151674_s;
            }
            case UMBRAN: {
                return MapColor.field_193572_X;
            }
            case DEAD: {
                return MapColor.field_151650_B;
            }
            case PINK_CHERRY: {
                return MapColor.field_151671_v;
            }
            case WHITE_CHERRY: {
                return MapColor.field_193561_M;
            }
            case MAPLE: {
                return MapColor.field_193567_S;
            }
            case RED_BIG_FLOWER: {
                return MapColor.field_151645_D;
            }
            case YELLOW_BIG_FLOWER: {
                return MapColor.field_151673_t;
            }
            case JACARANDA: {
                return MapColor.field_151678_z;
            }
            default: {
                return this.field_181083_K;
            }
        }
    }
    
    public List<ItemStack> getDrops(final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        final BOPTrees treeType = (BOPTrees)state.func_177229_b(this.variantProperty);
        if (treeType.hasSapling()) {
            return super.getDrops(world, pos, state, fortune);
        }
        return Lists.newArrayList();
    }
    
    protected void func_176234_a(final World worldIn, final BlockPos pos, final IBlockState state, final int chance) {
        ItemStack fruit = null;
        final BOPTrees tree = (BOPTrees)state.func_177229_b(this.variantProperty);
        switch (tree) {
            case JACARANDA:
            case FLOWERING:
            case MAHOGANY: {
                if (worldIn.field_73012_v.nextInt(chance) == 0) {
                    fruit = new ItemStack(BOPItems.peach, 1, 0);
                    break;
                }
                break;
            }
            case MANGROVE:
            case WILLOW: {
                if (worldIn.field_73012_v.nextInt(chance) == 0) {
                    fruit = new ItemStack(BOPItems.pear, 1, 0);
                    break;
                }
                break;
            }
            case DEAD:
            case MAPLE:
            case ORANGE_AUTUMN:
            case YELLOW_AUTUMN: {
                if (worldIn.field_73012_v.nextInt(chance) == 0) {
                    fruit = new ItemStack(BOPItems.persimmon, 1, 0);
                    break;
                }
                break;
            }
            case ORIGIN: {
                if (worldIn.field_73012_v.nextInt(chance) == 0) {
                    fruit = new ItemStack(Items.field_151034_e, 1, 0);
                    break;
                }
                break;
            }
        }
        if (fruit != null) {
            func_180635_a(worldIn, pos, fruit);
        }
    }
    
    public void func_180657_a(final World worldIn, final EntityPlayer player, final BlockPos pos, final IBlockState state, @Nullable final TileEntity te, @Nullable final ItemStack stack) {
        if (!worldIn.field_72995_K && stack != null && stack.func_77973_b() == Items.field_151097_aZ) {
            player.func_71029_a(StatList.func_188055_a((Block)this));
        }
        else {
            super.func_180657_a(worldIn, player, pos, state, te, stack);
        }
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() == this) {
            final BOPTrees tree = (BOPTrees)state.func_177229_b(this.variantProperty);
            final int meta = this.func_176201_c(this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)tree));
            ret.add(new ItemStack((Block)this, 1, meta));
        }
        return ret;
    }
    
    public int getFlammability(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPTrees tree = (BOPTrees)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (tree) {
            case HELLBARK: {
                return 0;
            }
            default: {
                return Blocks.field_150362_t.getFlammability(world, pos, face);
            }
        }
    }
    
    public int getFireSpreadSpeed(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        final BOPTrees tree = (BOPTrees)world.func_180495_p(pos).func_177229_b(this.variantProperty);
        switch (tree) {
            case HELLBARK: {
                return 0;
            }
            default: {
                return Blocks.field_150362_t.getFireSpreadSpeed(world, pos, face);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return Blocks.field_150362_t.func_180664_k();
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return Blocks.field_150362_t.func_149662_c(state);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_176225_a(final IBlockState state, final IBlockAccess world, final BlockPos pos, final EnumFacing side) {
        return Blocks.field_150362_t.func_176225_a(state, world, pos, side);
    }
    
    public BlockPlanks.EnumType func_176233_b(final int meta) {
        return null;
    }
    
    static {
        BlockBOPLeaves.paging = new VariantPagingHelper<BlockBOPLeaves, BOPTrees>(4, BOPTrees.class);
    }
    
    public enum ColoringType
    {
        PLAIN, 
        TINTED, 
        OVERLAY;
    }
}
