// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.block;

import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.init.Blocks;
import net.minecraftforge.event.terraingen.TerrainGen;
import biomesoplenty.common.world.generator.tree.GeneratorMahoganyTree;
import biomesoplenty.common.world.generator.tree.GeneratorPineTree;
import biomesoplenty.common.world.generator.tree.GeneratorRedwoodTree;
import biomesoplenty.common.world.generator.tree.GeneratorPalmTree;
import biomesoplenty.common.world.generator.tree.GeneratorMangroveTree;
import net.minecraft.block.BlockOldLeaf;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import net.minecraft.world.gen.feature.WorldGenTrees;
import biomesoplenty.common.world.generator.tree.GeneratorTaigaTree;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.world.generator.tree.GeneratorBulbTree;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.world.IBlockAccess;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.SoundType;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.item.ItemBOPSapling;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.util.block.VariantPagingHelper;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.IGrowable;

@ParametersAreNonnullByDefault
public class BlockBOPSapling extends BlockBOPDecoration implements IGrowable, IPlantable
{
    protected static final AxisAlignedBB BOUNDING_BOX;
    public static VariantPagingHelper<BlockBOPSapling, BOPTrees> paging;
    private static IProperty currentVariantProperty;
    public IProperty variantProperty;
    public static final PropertyInteger STAGE;
    
    public static void createAllPages() {
        for (int numPages = BlockBOPSapling.paging.getNumPages(), i = 0; i < numPages; ++i) {
            BlockBOPSapling.currentVariantProperty = (IProperty)BlockBOPSapling.paging.getVariantProperty(i);
            BlockBOPSapling.paging.addBlock(i, new BlockBOPSapling());
        }
    }
    
    protected BlockStateContainer func_180661_e() {
        this.variantProperty = BlockBOPSapling.currentVariantProperty;
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockBOPSapling.STAGE, this.variantProperty });
    }
    
    @Override
    public Class<? extends ItemBlock> getItemClass() {
        return ItemBOPSapling.class;
    }
    
    @Override
    public IProperty[] getPresetProperties() {
        return new IProperty[] { this.variantProperty };
    }
    
    @Override
    public IProperty[] getNonRenderingProperties() {
        return new IProperty[] { (IProperty)BlockBOPSapling.STAGE };
    }
    
    @Override
    public String getStateName(final IBlockState state) {
        return ((BOPTrees)state.func_177229_b(this.variantProperty)).func_176610_l() + "_sapling";
    }
    
    public BlockBOPSapling() {
        this.func_149672_a(SoundType.field_185850_c);
        this.func_180632_j(this.field_176227_L.func_177621_b().func_177226_a((IProperty)BlockBOPSapling.STAGE, (Comparable)0));
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a(this.variantProperty, (Comparable)BlockBOPSapling.paging.getVariant(this, meta & 0x7)).func_177226_a((IProperty)BlockBOPSapling.STAGE, (Comparable)(meta >> 3));
    }
    
    public int func_176201_c(final IBlockState state) {
        final BOPTrees tree = (BOPTrees)state.func_177229_b(this.variantProperty);
        return (int)state.func_177229_b((IProperty)BlockBOPSapling.STAGE) * 8 + BlockBOPSapling.paging.getIndex(tree);
    }
    
    @Override
    public boolean canBlockStay(final World world, final BlockPos pos, final IBlockState state) {
        switch ((BOPTrees)state.func_177229_b(this.variantProperty)) {
            case PALM:
            case MANGROVE: {
                return BlockQueries.fertileOrSand.matches(world, pos.func_177977_b());
            }
            default: {
                return BlockQueries.fertile.matches(world, pos.func_177977_b());
            }
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return BlockBOPSapling.BOUNDING_BOX;
    }
    
    @Override
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!worldIn.field_72995_K) {
            super.func_180650_b(worldIn, pos, state, rand);
            if (worldIn.func_175671_l(pos.func_177984_a()) >= 9 && rand.nextInt(7) == 0) {
                this.func_176474_b(worldIn, rand, pos, state);
            }
        }
    }
    
    @Override
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state) & 0x7;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Block.EnumOffsetType func_176218_Q() {
        return Block.EnumOffsetType.NONE;
    }
    
    protected WorldGenerator getSmallTreeGenerator(final BOPTrees treeType) {
        switch (treeType) {
            case YELLOW_AUTUMN: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BlockPlanks.EnumType.BIRCH)).leaves(BOPTrees.YELLOW_AUTUMN)).minHeight(5)).maxHeight(8)).updateNeighbours(true).create();
            }
            case ORANGE_AUTUMN: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BlockPlanks.EnumType.DARK_OAK)).leaves(BOPTrees.ORANGE_AUTUMN)).minHeight(5)).maxHeight(8)).updateNeighbours(true).create();
            }
            case BAMBOO: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)new GeneratorBulbTree.Builder()).minHeight(6)).maxHeight(18)).log(BOPBlocks.bamboo.func_176223_P())).leaves(BOPTrees.BAMBOO)).updateNeighbours(true).create();
            }
            case MAGIC: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BOPWoods.MAGIC)).leaves(BOPTrees.MAGIC)).updateNeighbours(true).create();
            }
            case UMBRAN: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)new GeneratorTaigaTree.Builder()).log(BOPWoods.UMBRAN)).leaves(BOPTrees.UMBRAN)).maxHeight(20)).updateNeighbours(true).create();
            }
            case DEAD: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BlockPlanks.EnumType.OAK)).leaves(BOPTrees.DEAD)).minHeight(5)).maxHeight(8)).updateNeighbours(true).create();
            }
            case FIR: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)new GeneratorTaigaTree.Builder()).log(BOPWoods.FIR)).leaves(BOPTrees.FIR)).minHeight(5)).maxHeight(28)).updateNeighbours(true).create();
            }
            case ETHEREAL: {
                return (WorldGenerator)new WorldGenTrees(true);
            }
            case ORIGIN: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).minHeight(5)).maxHeight(8)).leaves(BOPTrees.ORIGIN)).updateNeighbours(true).create();
            }
            case PINK_CHERRY: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BOPWoods.CHERRY)).leaves(BOPTrees.PINK_CHERRY)).updateNeighbours(true).create();
            }
            case WHITE_CHERRY: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BOPWoods.CHERRY)).leaves(BOPTrees.WHITE_CHERRY)).updateNeighbours(true).create();
            }
            case MAPLE: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BlockPlanks.EnumType.OAK)).leaves(BOPTrees.MAPLE)).minHeight(5)).maxHeight(10)).updateNeighbours(true).create();
            }
            case HELLBARK: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).minHeight(2)).maxHeight(2)).log(BlockBOPLog.paging.getVariantState(BOPWoods.HELLBARK))).leaves(BlockBOPLeaves.paging.getVariantState(BOPTrees.HELLBARK)).create();
            }
            case FLOWERING: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).altLeaves(BOPTrees.FLOWERING)).updateNeighbours(true).create();
            }
            case JACARANDA: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).minHeight(4)).maxHeight(7)).log(BOPWoods.JACARANDA)).leaves(BOPTrees.JACARANDA)).updateNeighbours(true).create();
            }
            case SACRED_OAK: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).log(BOPWoods.SACRED_OAK)).leaves(BlockBOPLeaves.paging.getVariantState(BOPTrees.SACRED_OAK).func_177226_a((IProperty)BlockOldLeaf.field_176237_a, (Comparable)false))).minHeight(35)).maxHeight(45).trunkWidth(2).foliageDensity(1.25)).updateNeighbours(true).create();
            }
            case MANGROVE: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorMangroveTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorMangroveTree.Builder, G>)new GeneratorMangroveTree.Builder()).log(BOPWoods.MANGROVE)).leaves(BOPTrees.MANGROVE).create();
            }
            case PALM: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorPalmTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPalmTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPalmTree.Builder, G>)new GeneratorPalmTree.Builder()).log(BOPWoods.PALM)).leaves(BlockBOPLeaves.paging.getVariantState(BOPTrees.PALM).func_177226_a((IProperty)BlockOldLeaf.field_176237_a, (Comparable)false))).updateNeighbours(true).create();
            }
            case REDWOOD: {
                return new GeneratorRedwoodTree.Builder().create();
            }
            case WILLOW: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorBasicTree.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorBasicTree.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BOPWoods.WILLOW)).leaves(BlockBOPLeaves.paging.getVariantState(BOPTrees.WILLOW).func_177226_a((IProperty)BlockOldLeaf.field_176236_b, (Comparable)false))).minHeight(8)).maxHeight(12)).maxLeavesRadius(2)).vine(BOPBlocks.willow_vine.func_176223_P())).leavesOffset(0)).updateNeighbours(true).create();
            }
            case PINE: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)new GeneratorPineTree.Builder()).minHeight(6)).maxHeight(18)).log(BOPWoods.PINE)).leaves(BOPTrees.PINE)).updateNeighbours(true).create();
            }
            case MAHOGANY: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorMahoganyTree.Builder, G>)new GeneratorMahoganyTree.Builder()).updateNeighbours(true).create();
            }
            case EBONY: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).log(BOPWoods.EBONY)).leaves(BOPTrees.EBONY)).minHeight(4)).maxHeight(10).foliageHeight(1)).updateNeighbours(true).create();
            }
            case EUCALYPTUS: {
                return ((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)new GeneratorBulbTree.Builder()).minHeight(15)).maxHeight(30)).log(BOPWoods.EUCALYPTUS)).leaves(BOPTrees.EUCALYPTUS)).updateNeighbours(true).create();
            }
            default: {
                return null;
            }
        }
    }
    
    protected WorldGenerator getBigTreeGenerator(final BOPTrees treeType) {
        return null;
    }
    
    protected WorldGenerator getMegaTreeGenerator(final BOPTrees treeType) {
        return null;
    }
    
    public boolean func_176473_a(final World world, final BlockPos pos, final IBlockState state, final boolean isClient) {
        switch ((BOPTrees)state.func_177229_b(this.variantProperty)) {
            case SACRED_OAK: {
                if ("world".equals(world.func_72912_H().func_76065_j())) {
                    return false;
                }
                break;
            }
        }
        return true;
    }
    
    public boolean func_180670_a(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        return worldIn.field_73012_v.nextFloat() < 0.45;
    }
    
    public void func_176474_b(final World worldIn, final Random rand, final BlockPos pos, final IBlockState state) {
        if ((int)state.func_177229_b((IProperty)BlockBOPSapling.STAGE) == 0) {
            worldIn.func_180501_a(pos, state.func_177231_a((IProperty)BlockBOPSapling.STAGE), 4);
        }
        else {
            this.generateTree(worldIn, pos, state, rand);
        }
    }
    
    public boolean thisSaplingHere(final World world, final BlockPos pos) {
        return world.func_180495_p(pos).func_177230_c() == this;
    }
    
    public boolean generateTree(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        if (!TerrainGen.saplingGrowTree(worldIn, rand, pos)) {
            return false;
        }
        final BOPTrees treeType = (BOPTrees)state.func_177229_b(this.variantProperty);
        final WorldGenerator smallTreeGenerator = this.getSmallTreeGenerator(treeType);
        final WorldGenerator bigTreeGenerator = this.getBigTreeGenerator(treeType);
        final WorldGenerator megaTreeGenerator = this.getMegaTreeGenerator(treeType);
        if (megaTreeGenerator != null) {
            for (int i = 0; i >= -1; --i) {
                for (int j = 0; j >= -1; --j) {
                    if (this.thisSaplingHere(worldIn, pos.func_177982_a(i, 0, j)) && this.thisSaplingHere(worldIn, pos.func_177982_a(i + 1, 0, j)) && this.thisSaplingHere(worldIn, pos.func_177982_a(i, 0, j + 1)) && this.thisSaplingHere(worldIn, pos.func_177982_a(i + 1, 0, j + 1)) && this.generateMegaTree(worldIn, pos.func_177982_a(i, 0, j), state, rand, megaTreeGenerator)) {
                        return true;
                    }
                }
            }
        }
        return (bigTreeGenerator != null && rand.nextInt(10) == 0 && this.generateSmallOrBigTree(worldIn, pos, state, rand, bigTreeGenerator)) || (smallTreeGenerator != null && this.generateSmallOrBigTree(worldIn, pos, state, rand, smallTreeGenerator));
    }
    
    public boolean generateSmallOrBigTree(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand, final WorldGenerator generator) {
        worldIn.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 4);
        final boolean success = generator.func_180709_b(worldIn, rand, pos);
        if (!success) {
            worldIn.func_180501_a(pos, state, 4);
        }
        return success;
    }
    
    public boolean generateMegaTree(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand, final WorldGenerator generator) {
        final IBlockState air = Blocks.field_150350_a.func_176223_P();
        worldIn.func_180501_a(pos, air, 4);
        worldIn.func_180501_a(pos.func_177982_a(1, 0, 0), air, 4);
        worldIn.func_180501_a(pos.func_177982_a(0, 0, 1), air, 4);
        worldIn.func_180501_a(pos.func_177982_a(1, 0, 1), air, 4);
        final boolean success = generator.func_180709_b(worldIn, rand, pos);
        if (!success) {
            worldIn.func_180501_a(pos, air, 4);
            worldIn.func_180501_a(pos.func_177982_a(1, 0, 0), state, 4);
            worldIn.func_180501_a(pos.func_177982_a(0, 0, 1), state, 4);
            worldIn.func_180501_a(pos.func_177982_a(1, 0, 1), state, 4);
        }
        return success;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Plains;
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c() != this) {
            return this.func_176223_P();
        }
        return state;
    }
    
    static {
        BOUNDING_BOX = new AxisAlignedBB(0.09999999403953552, 0.0, 0.09999999403953552, 0.8999999761581421, 0.800000011920929, 0.8999999761581421);
        BlockBOPSapling.paging = new VariantPagingHelper<BlockBOPSapling, BOPTrees>(8, BOPTrees.class, BOPTrees.withSaplings);
        STAGE = PropertyInteger.func_177719_a("stage", 0, 1);
    }
}
