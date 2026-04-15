// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.compatibility.StackHelper;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraftforge.common.IShearable;
import net.minecraft.util.Rotation;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.feature.WorldGenTrees;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.block.BlockPlanks;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.init.Blocks;
import com.rwtema.extrautils2.backend.model.Transforms;
import net.minecraft.block.SoundType;
import net.minecraft.creativetab.CreativeTabs;
import org.apache.commons.lang3.Validate;
import net.minecraft.block.material.Material;
import javax.annotation.Nonnull;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.IGrowable;
import net.minecraftforge.common.IPlantable;
import com.rwtema.extrautils2.backend.XUBlockStatic;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Iterator;
import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import com.google.common.collect.ImmutableMap;
import net.minecraft.world.ColorizerFoliage;
import net.minecraft.world.biome.BiomeColorHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.item.crafting.FurnaceRecipes;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemBlock;
import com.rwtema.extrautils2.backend.entries.BlockEntry;
import com.rwtema.extrautils2.backend.XUItemBlock;
import java.util.Locale;
import com.rwtema.extrautils2.backend.model.BoxModel;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import com.rwtema.extrautils2.backend.XUBlock;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.MutableModel;
import com.rwtema.extrautils2.backend.model.XUBlockState;
import com.rwtema.extrautils2.backend.model.PassthruModelItem;
import com.google.common.collect.UnmodifiableIterator;
import java.util.function.Function;
import java.util.stream.Collectors;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.BlockLog;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import java.util.Map;
import javax.annotation.Nullable;
import com.rwtema.extrautils2.backend.entries.Entry;

public abstract class XUTree extends Entry<TreeBlocks>
{
    @Nullable
    private static XUTree curXUTreeIniting;
    private final Map<Map<IProperty<?>, Comparable<?>>, TreeModel> models;
    
    protected XUTree(final String name, final Map<Map<IProperty<?>, Comparable<?>>, TreeModel> models) {
        super(name);
        this.models = models;
    }
    
    public static Map<IProperty<?>, Comparable<?>> getStripKey(final IBlockState state) {
        return state.func_177228_b().entrySet().stream().filter(e -> {
            final IProperty key = e.getKey();
            return key != BlockLog.field_176299_a && key != BlockLeaves.field_176237_a && key != BlockLeaves.field_176236_b && key != BlockSapling.field_176479_b;
        }).collect(Collectors.toMap((Function<? super Object, ? extends IProperty<?>>)Map.Entry::getKey, (Function<? super Object, ? extends Comparable<?>>)Map.Entry::getValue));
    }
    
    @Nullable
    public static IBlockState getEquivalentState(final IBlockState state, IBlockState blockState) {
        for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
            if (blockState.func_177228_b().containsKey((Object)entry.getKey())) {
                blockState = blockState.func_177226_a((IProperty)entry.getKey(), (Comparable)entry.getValue());
            }
        }
        return blockState;
    }
    
    @SideOnly(Side.CLIENT)
    private void addSaplingInvQuads(final PassthruModelItem.ModelLayer layer, final XUBlockState stateFromItemStack) {
        this.getModel((IBlockState)stateFromItemStack).createSaplingInvModel(layer);
    }
    
    protected abstract XUBlockStateCreator.Builder getBuilder(final XUBlock p0);
    
    protected BoxModel createLogModel(final IBlockState state) {
        return this.getModel(state).createLogModel();
    }
    
    protected BoxModel createBlankLogModel(final IBlockState state) {
        return this.getModel(state).createBlankLogModel();
    }
    
    protected TreeModel getModel(final IBlockState state) {
        return this.models.get(getStripKey(state));
    }
    
    private BoxModel getSaplingWorldModel(final IBlockState state) {
        return this.getModel(state).createSaplingWorldModel();
    }
    
    private BoxModel createLeavesModel(final IBlockState state) {
        return this.getModel(state).createLeavesModel();
    }
    
    @Override
    protected TreeBlocks initValue() {
        XUTree.curXUTreeIniting = this;
        final XUTreeLeaves leaves = this.getXuTreeLeaves();
        final XUTreeLog log = this.getXuTreeLog();
        final XUTreeSapling sapling = this.getXuTreeSapling();
        final XUTreePlanks planks = this.getXuTreePlanks();
        XUTree.curXUTreeIniting = null;
        return new TreeBlocks(leaves, log, sapling, planks);
    }
    
    public XUTreePlanks getXuTreePlanks() {
        return new XUTreePlanks();
    }
    
    public XUTreeSapling getXuTreeSapling() {
        return new XUTreeSapling();
    }
    
    public XUTreeLog getXuTreeLog() {
        return new XUTreeLog();
    }
    
    public XUTreeLeaves getXuTreeLeaves() {
        return new XUTreeLeaves();
    }
    
    @Override
    public void preInitRegister() {
        ((TreeBlocks)this.value).getBlocksAndNames().forEach((n, b) -> {
            b.setBlockName("extrautils2:" + this.name.toLowerCase(Locale.ENGLISH) + "_" + n);
            BlockEntry.registerBlockItemCombo(b, XUItemBlock.class, this.name + "_" + n);
        });
    }
    
    @Override
    public void addRecipes() {
        final XUBlockState[] dropmeta2state;
        final XUBlockState[] logDropStates = dropmeta2state = ((TreeBlocks)this.value).log.xuBlockState.dropmeta2state;
        for (final XUBlockState logDropState : dropmeta2state) {
            final StringBuilder suffix = new StringBuilder();
            IBlockState state = ((TreeBlocks)this.value).leaves.func_176223_P();
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : logDropState.func_177228_b().entrySet()) {
                if (state.func_177228_b().containsKey((Object)entry.getKey())) {
                    final IProperty key = entry.getKey();
                    final Comparable value = entry.getValue();
                    state = state.func_177226_a(key, value);
                    suffix.append("_").append(key.func_177702_a(value).toLowerCase(Locale.ENGLISH));
                }
            }
            CraftingHelper.addShapeless(this.name.toLowerCase(Locale.ENGLISH) + "_log_to_planks" + (Object)suffix, new ItemStack((Block)((TreeBlocks)this.value).planks, 4, ((TreeBlocks)this.value).leaves.xuBlockState.getDropMetaFromState(state)), new ItemStack((Block)((TreeBlocks)this.value).log, 1, ((TreeBlocks)this.value).log.xuBlockState.getDropMetaFromState((IBlockState)logDropState)));
        }
        FurnaceRecipes.func_77602_a().func_151396_a((Item)((TreeBlocks)this.value).log.itemBlock, new ItemStack(Items.field_151044_h, 1, 1), 0.0f);
    }
    
    @Override
    public void registerOres() {
        OreDictionary.registerOre("treeSapling", new ItemStack((Block)((TreeBlocks)this.value).sapling, 1, 32767));
        OreDictionary.registerOre("treeLeaves", new ItemStack((Block)((TreeBlocks)this.value).leaves, 1, 32767));
        OreDictionary.registerOre("logWood", new ItemStack((Block)((TreeBlocks)this.value).log, 1, 32767));
        OreDictionary.registerOre("plankWood", new ItemStack((Block)((TreeBlocks)this.value).planks, 1, 32767));
    }
    
    public abstract int getHeight(final World p0, final Random p1, final IBlockState p2, final BlockPos p3);
    
    protected int getLeavesColour(final IBlockState state, @Nullable final IBlockAccess worldIn, @Nullable final BlockPos pos, final int tintIndex) {
        return (worldIn != null && pos != null) ? BiomeColorHelper.func_180287_b(worldIn, pos) : ColorizerFoliage.func_77468_c();
    }
    
    protected int getLeavesStackColour(final ItemStack stack, final int tintIndex) {
        return this.getLeavesColour((IBlockState)((TreeBlocks)this.value).leaves.xuBlockState.getStateFromItemStack(stack), null, null, tintIndex);
    }
    
    static {
        XUTree.curXUTreeIniting = null;
    }
    
    public static class TreeBlocks
    {
        public XUTreeLeaves leaves;
        public XUTreeLog log;
        public XUTreeSapling sapling;
        public XUTreePlanks planks;
        
        public TreeBlocks(final XUTreeLeaves leaves, final XUTreeLog log, final XUTreeSapling sapling, final XUTreePlanks planks) {
            this.leaves = leaves;
            this.log = log;
            this.sapling = sapling;
            this.planks = planks;
        }
        
        public Map<String, XUBlock> getBlocksAndNames() {
            return (Map<String, XUBlock>)ImmutableMap.builder().put((Object)"leaves", (Object)this.leaves).put((Object)"log", (Object)this.log).put((Object)"sapling", (Object)this.sapling).put((Object)"planks", (Object)this.planks).build();
        }
    }
    
    public static class TreeModelTex extends TreeModel
    {
        final String saplingTex;
        final String logSideTex;
        final String logInsideTex;
        final String planksTex;
        final String leavesTex;
        
        public TreeModelTex(final String prefix) {
            this(prefix + "_sapling", prefix + "_log", prefix + "_log_top", prefix + "_planks", prefix + "_leaves");
        }
        
        public TreeModelTex(final String saplingTex, final String logSideTex, final String logInsideTex, final String planksTex, final String leavesTex) {
            this.saplingTex = saplingTex;
            this.logSideTex = logSideTex;
            this.logInsideTex = logInsideTex;
            this.planksTex = planksTex;
            this.leavesTex = leavesTex;
        }
        
        @Override
        public BoxModel createLogModel() {
            return BoxModel.newStandardBlock(this.logSideTex).setTextures(EnumFacing.UP, this.logInsideTex).setTextures(EnumFacing.DOWN, this.logInsideTex);
        }
        
        @Override
        public BoxModel createBlankLogModel() {
            return BoxModel.newStandardBlock(this.logSideTex);
        }
        
        @Override
        public BoxModel createSaplingWorldModel() {
            final BoxModel boxes = BoxModel.crossBoxModel().setLayer(BlockRenderLayer.CUTOUT).setTexture(this.saplingTex);
            for (final Box box : boxes) {
                box.noCollide = true;
            }
            return boxes;
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void createSaplingInvModel(final MutableModel model) {
            model.clear();
            ((PassthruModelItem.ModelLayer)model).addSprite((TextureAtlasSprite)Textures.sprites.get((Object)this.saplingTex));
        }
        
        @Override
        public BoxModel createLeavesModel() {
            final BoxModel model = BoxModel.newStandardBlock(this.leavesTex);
            final Box box = model.get(0);
            model.renderAsNormalBlock = false;
            box.setTint(0);
            box.setLayer(BlockRenderLayer.CUTOUT);
            return model;
        }
        
        @Override
        public BoxModel createPlanksModel() {
            return BoxModel.newStandardBlock(this.planksTex);
        }
    }
    
    public abstract static class TreeModel
    {
        public abstract BoxModel createLogModel();
        
        public abstract BoxModel createBlankLogModel();
        
        public abstract BoxModel createSaplingWorldModel();
        
        @SideOnly(Side.CLIENT)
        public abstract void createSaplingInvModel(final MutableModel p0);
        
        public abstract BoxModel createLeavesModel();
        
        public abstract BoxModel createPlanksModel();
    }
    
    public static class XUTreeSapling extends XUBlockStatic implements IPlantable, IGrowable
    {
        protected static final AxisAlignedBB SAPLING_AABB;
        @Nonnull
        XUTree xuTree;
        
        public XUTreeSapling() {
            super(Material.field_151585_k);
            this.xuTree = (XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting);
            this.func_149675_a(true);
            this.func_149647_a(CreativeTabs.field_78031_c);
            this.func_149672_a(SoundType.field_185850_c);
            this.func_149711_c(0.0f);
        }
        
        @Override
        public AxisAlignedBB getCollisionBoundingBoxBase(final IBlockState state, @Nonnull final IBlockAccess blockAccess, @Nonnull final BlockPos pos) {
            return XUTreeSapling.field_185506_k;
        }
        
        @Override
        public BoxModel getModel(final IBlockState state) {
            return this.xuTree.getSaplingWorldModel(state);
        }
        
        @SideOnly(Side.CLIENT)
        public void addInventoryQuads(final MutableModel result, final ItemStack stack) {
            this.xuTree.addSaplingInvQuads((PassthruModelItem.ModelLayer)result, this.xuBlockState.getStateFromItemStack(stack));
        }
        
        @SideOnly(Side.CLIENT)
        public MutableModel createInventoryMutableModel() {
            return new PassthruModelItem.ModelLayer(Transforms.itemTransforms);
        }
        
        public boolean func_176196_c(final World worldIn, @Nonnull final BlockPos pos) {
            final IBlockState soil = worldIn.func_180495_p(pos.func_177977_b());
            return super.func_176196_c(worldIn, pos) && soil.func_177230_c().canSustainPlant(soil, (IBlockAccess)worldIn, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this);
        }
        
        protected boolean canSustainBush(final IBlockState state) {
            return state.func_177230_c() == Blocks.field_150349_c || state.func_177230_c() == Blocks.field_150346_d || state.func_177230_c() == Blocks.field_150458_ak;
        }
        
        public void neighborChangedBase(final IBlockState state, final World worldIn, final BlockPos pos, final Block neighborBlock) {
            super.neighborChangedBase(state, worldIn, pos, neighborBlock);
            this.checkAndDropBlock(worldIn, pos, state);
        }
        
        protected void checkAndDropBlock(final World worldIn, final BlockPos pos, final IBlockState state) {
            if (!this.canBlockStay(worldIn, pos, state)) {
                this.func_176226_b(worldIn, pos, state, 0);
                worldIn.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 3);
            }
        }
        
        public boolean canBlockStay(final World worldIn, final BlockPos pos, final IBlockState state) {
            if (state.func_177230_c() == this) {
                final IBlockState soil = worldIn.func_180495_p(pos.func_177977_b());
                return soil.func_177230_c().canSustainPlant(soil, (IBlockAccess)worldIn, pos.func_177977_b(), EnumFacing.UP, (IPlantable)this);
            }
            return this.canSustainBush(worldIn.func_180495_p(pos.func_177977_b()));
        }
        
        public boolean func_149662_c(final IBlockState state) {
            return false;
        }
        
        public boolean func_149686_d(final IBlockState state) {
            return false;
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
        
        @Nonnull
        @SideOnly(Side.CLIENT)
        public BlockRenderLayer func_180664_k() {
            return BlockRenderLayer.CUTOUT;
        }
        
        @Nonnull
        public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
            return XUTreeSapling.SAPLING_AABB;
        }
        
        @Nonnull
        public String func_149732_F() {
            return I18n.func_74838_a(this.func_149739_a() + "." + BlockPlanks.EnumType.OAK.func_176840_c() + ".name");
        }
        
        public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
            this.checkAndDropBlock(worldIn, pos, state);
            if (!worldIn.field_72995_K) {
                this.tryGrow(worldIn, pos, state, rand);
            }
        }
        
        protected void tryGrow(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
            if (worldIn.func_175671_l(pos.func_177984_a()) >= 9 && rand.nextInt(7) == 0) {
                this.grow(worldIn, pos, state, rand);
            }
        }
        
        public void grow(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
            if ((int)state.func_177229_b((IProperty)BlockSapling.field_176479_b) == 0) {
                worldIn.func_180501_a(pos, state.func_177231_a((IProperty)BlockSapling.field_176479_b), 4);
            }
            else {
                this.generateTree(worldIn, pos, state, rand);
            }
        }
        
        public void generateTree(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
            if (!TerrainGen.saplingGrowTree(worldIn, rand, pos)) {
                return;
            }
            IBlockState blockState = ((TreeBlocks)this.xuTree.value).leaves.func_176223_P().func_177226_a((IProperty)BlockLeaves.field_176237_a, (Comparable)true);
            IBlockState logState = ((TreeBlocks)this.xuTree.value).log.func_176223_P().func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y);
            blockState = XUTree.getEquivalentState(state, blockState);
            logState = XUTree.getEquivalentState(state, logState);
            final WorldGenerator worldgenerator = (WorldGenerator)new WorldGenTrees(true, this.xuTree.getHeight(worldIn, rand, state, pos), logState, blockState, false);
            worldIn.func_180501_a(pos, Blocks.field_150350_a.func_176223_P(), 4);
            if (!worldgenerator.func_180709_b(worldIn, rand, pos)) {
                worldIn.func_180501_a(pos, state, 4);
            }
        }
        
        public boolean func_176473_a(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final boolean isClient) {
            return true;
        }
        
        public boolean func_180670_a(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
            return worldIn.field_73012_v.nextFloat() < 0.45;
        }
        
        public void func_176474_b(@Nonnull final World worldIn, @Nonnull final Random rand, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
            this.grow(worldIn, pos, state, rand);
        }
        
        @Nonnull
        protected XUBlockStateCreator createBlockState() {
            return ((XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting)).getBuilder(this).addWorldProperties((IProperty)BlockSapling.field_176479_b).build();
        }
        
        static {
            SAPLING_AABB = new AxisAlignedBB(0.09999999403953552, 0.0, 0.09999999403953552, 0.8999999761581421, 0.800000011920929, 0.8999999761581421);
        }
    }
    
    public static class XUTreeLog extends XUBlockStatic
    {
        @Nonnull
        XUTree xuTree;
        
        public XUTreeLog() {
            super(Material.field_151575_d);
            this.xuTree = (XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting);
            this.func_149711_c(2.0f);
            this.func_149672_a(SoundType.field_185848_a);
        }
        
        @Override
        public BoxModel getModel(final IBlockState state) {
            switch ((BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockLog.field_176299_a)) {
                case X: {
                    return this.xuTree.createLogModel(state.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y)).rotateToSide(EnumFacing.WEST);
                }
                case Y: {
                    return this.xuTree.createLogModel(state);
                }
                case Z: {
                    return this.xuTree.createLogModel(state.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Y)).rotateToSide(EnumFacing.NORTH);
                }
                case NONE: {
                    return this.xuTree.createBlankLogModel(state);
                }
                default: {
                    throw new IllegalArgumentException("" + state);
                }
            }
        }
        
        @Nonnull
        @Override
        protected XUBlockStateCreator createBlockState() {
            return ((XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting)).getBuilder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<BlockLog.EnumAxis>)BlockLog.field_176299_a, BlockLog.EnumAxis.Y).build();
        }
        
        @Override
        public void func_180663_b(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
            if (worldIn.func_175707_a(pos.func_177982_a(-5, -5, -5), pos.func_177982_a(5, 5, 5))) {
                for (final BlockPos blockpos : BlockPos.func_177980_a(pos.func_177982_a(-4, -4, -4), pos.func_177982_a(4, 4, 4))) {
                    final IBlockState iblockstate = worldIn.func_180495_p(blockpos);
                    if (iblockstate.func_177230_c().isLeaves(iblockstate, (IBlockAccess)worldIn, blockpos)) {
                        iblockstate.func_177230_c().beginLeavesDecay(iblockstate, worldIn, blockpos);
                    }
                }
            }
        }
        
        @Nonnull
        @Override
        public IBlockState func_185499_a(@Nonnull final IBlockState state, final Rotation rot) {
            switch (rot) {
                case COUNTERCLOCKWISE_90:
                case CLOCKWISE_90: {
                    switch ((BlockLog.EnumAxis)state.func_177229_b((IProperty)BlockLog.field_176299_a)) {
                        case X: {
                            return state.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.Z);
                        }
                        case Z: {
                            return state.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.X);
                        }
                        default: {
                            return state;
                        }
                    }
                    break;
                }
                default: {
                    return state;
                }
            }
        }
        
        public boolean canSustainLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
            return true;
        }
        
        public boolean isWood(final IBlockAccess world, final BlockPos pos) {
            return true;
        }
    }
    
    public static class XUTreeLeaves extends XUBlockStatic implements IShearable
    {
        int[] surroundings;
        @Nonnull
        XUTree xuTree;
        
        public XUTreeLeaves() {
            super(Material.field_151584_j);
            this.xuTree = (XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting);
            this.func_149675_a(true);
            this.func_149647_a(CreativeTabs.field_78031_c);
            this.func_149711_c(0.2f);
            this.func_149713_g(1);
            this.func_149672_a(SoundType.field_185850_c);
        }
        
        @SideOnly(Side.CLIENT)
        public void addItemColors(final ItemColors itemColors, final BlockColors blockColors) {
            blockColors.func_186722_a(this.xuTree::getLeavesColour, new Block[] { this });
            itemColors.func_186731_a(this.xuTree::getLeavesStackColour, new Block[] { this });
        }
        
        public boolean isLeavesFancy() {
            return !Blocks.field_150362_t.func_149662_c(Blocks.field_150362_t.func_176223_P());
        }
        
        @Override
        public BoxModel getModel(final IBlockState state) {
            return this.xuTree.createLeavesModel(state);
        }
        
        @Nonnull
        protected XUBlockStateCreator createBlockState() {
            return ((XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting)).getBuilder(this).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<Boolean>)BlockLeaves.field_176236_b, false).addWorldPropertyWithDefault((net.minecraft.block.properties.IProperty<Boolean>)BlockLeaves.field_176237_a, false).build();
        }
        
        public void func_180663_b(@Nonnull final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
            final int k = pos.func_177958_n();
            final int l = pos.func_177956_o();
            final int i1 = pos.func_177952_p();
            if (worldIn.func_175707_a(new BlockPos(k - 2, l - 2, i1 - 2), new BlockPos(k + 2, l + 2, i1 + 2))) {
                for (int j1 = -1; j1 <= 1; ++j1) {
                    for (int k2 = -1; k2 <= 1; ++k2) {
                        for (int l2 = -1; l2 <= 1; ++l2) {
                            final BlockPos blockpos = pos.func_177982_a(j1, k2, l2);
                            final IBlockState iblockstate = worldIn.func_180495_p(blockpos);
                            if (iblockstate.func_177230_c().isLeaves(iblockstate, (IBlockAccess)worldIn, blockpos)) {
                                iblockstate.func_177230_c().beginLeavesDecay(iblockstate, worldIn, blockpos);
                            }
                        }
                    }
                }
            }
        }
        
        public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
            if (!worldIn.field_72995_K && (boolean)state.func_177229_b((IProperty)BlockLeaves.field_176236_b) && (boolean)state.func_177229_b((IProperty)BlockLeaves.field_176237_a)) {
                final int x = pos.func_177958_n();
                final int y = pos.func_177956_o();
                final int z = pos.func_177952_p();
                if (this.surroundings == null) {
                    this.surroundings = new int[32768];
                }
                if (worldIn.func_175707_a(new BlockPos(x - 5, y - 5, z - 5), new BlockPos(x + 5, y + 5, z + 5))) {
                    final BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
                    for (int dx = -4; dx <= 4; ++dx) {
                        for (int dy = -4; dy <= 4; ++dy) {
                            for (int dz = -4; dz <= 4; ++dz) {
                                final IBlockState iblockstate = worldIn.func_180495_p((BlockPos)blockpos$mutableblockpos.func_181079_c(x + dx, y + dy, z + dz));
                                final Block block = iblockstate.func_177230_c();
                                if (!block.canSustainLeaves(iblockstate, (IBlockAccess)worldIn, (BlockPos)blockpos$mutableblockpos.func_181079_c(x + dx, y + dy, z + dz))) {
                                    if (block.isLeaves(iblockstate, (IBlockAccess)worldIn, (BlockPos)blockpos$mutableblockpos.func_181079_c(x + dx, y + dy, z + dz))) {
                                        this.surroundings[(dx + 16) * 1024 + (dy + 16) * 32 + dz + 16] = -2;
                                    }
                                    else {
                                        this.surroundings[(dx + 16) * 1024 + (dy + 16) * 32 + dz + 16] = -1;
                                    }
                                }
                                else {
                                    this.surroundings[(dx + 16) * 1024 + (dy + 16) * 32 + dz + 16] = 0;
                                }
                            }
                        }
                    }
                    for (int level = 1; level <= 4; ++level) {
                        for (int dx2 = -4; dx2 <= 4; ++dx2) {
                            for (int dy2 = -4; dy2 <= 4; ++dy2) {
                                for (int dz2 = -4; dz2 <= 4; ++dz2) {
                                    if (this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16) * 32 + dz2 + 16] == level - 1) {
                                        if (this.surroundings[(dx2 + 16 - 1) * 1024 + (dy2 + 16) * 32 + dz2 + 16] == -2) {
                                            this.surroundings[(dx2 + 16 - 1) * 1024 + (dy2 + 16) * 32 + dz2 + 16] = level;
                                        }
                                        if (this.surroundings[(dx2 + 16 + 1) * 1024 + (dy2 + 16) * 32 + dz2 + 16] == -2) {
                                            this.surroundings[(dx2 + 16 + 1) * 1024 + (dy2 + 16) * 32 + dz2 + 16] = level;
                                        }
                                        if (this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16 - 1) * 32 + dz2 + 16] == -2) {
                                            this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16 - 1) * 32 + dz2 + 16] = level;
                                        }
                                        if (this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16 + 1) * 32 + dz2 + 16] == -2) {
                                            this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16 + 1) * 32 + dz2 + 16] = level;
                                        }
                                        if (this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16) * 32 + (dz2 + 16 - 1)] == -2) {
                                            this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16) * 32 + (dz2 + 16 - 1)] = level;
                                        }
                                        if (this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16) * 32 + dz2 + 16 + 1] == -2) {
                                            this.surroundings[(dx2 + 16) * 1024 + (dy2 + 16) * 32 + dz2 + 16 + 1] = level;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                final int l2 = this.surroundings[16912];
                if (l2 >= 0) {
                    worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)Boolean.FALSE), 4);
                }
                else {
                    this.destroy(worldIn, pos);
                }
            }
        }
        
        private void destroy(final World worldIn, final BlockPos pos) {
            this.func_176226_b(worldIn, pos, worldIn.func_180495_p(pos), 0);
            worldIn.func_175698_g(pos);
        }
        
        @SideOnly(Side.CLIENT)
        public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
            if (worldIn.func_175727_C(pos.func_177984_a()) && !worldIn.func_180495_p(pos.func_177977_b()).isSideSolid((IBlockAccess)worldIn, pos, EnumFacing.UP) && rand.nextInt(15) == 1) {
                final double d0 = pos.func_177958_n() + rand.nextFloat();
                final double d2 = pos.func_177956_o() - 0.05;
                final double d3 = pos.func_177952_p() + rand.nextFloat();
                worldIn.func_175688_a(EnumParticleTypes.DRIP_WATER, d0, d2, d3, 0.0, 0.0, 0.0, new int[0]);
            }
        }
        
        public int func_149745_a(final Random random) {
            return (random.nextInt(20) == 0) ? 1 : 0;
        }
        
        public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
            return Item.func_150898_a((Block)((TreeBlocks)this.xuTree.value).sapling);
        }
        
        public int func_180651_a(final IBlockState state) {
            IBlockState dropState = ((TreeBlocks)this.xuTree.value).sapling.func_176223_P();
            for (final Map.Entry<IProperty<?>, Comparable<?>> entry : state.func_177228_b().entrySet()) {
                if (dropState.func_177228_b().containsKey((Object)entry.getKey())) {
                    dropState = dropState.func_177226_a((IProperty)entry.getKey(), (Comparable)entry.getValue());
                }
            }
            return ((TreeBlocks)this.xuTree.value).sapling.xuBlockState.getDropMetaFromState(dropState);
        }
        
        protected int getSaplingDropChance(final IBlockState state) {
            return 20;
        }
        
        public boolean func_149662_c(final IBlockState state) {
            return !this.isLeavesFancy();
        }
        
        @Nonnull
        @SideOnly(Side.CLIENT)
        public BlockRenderLayer func_180664_k() {
            return this.isLeavesFancy() ? BlockRenderLayer.CUTOUT_MIPPED : BlockRenderLayer.SOLID;
        }
        
        public boolean func_176214_u(final IBlockState state) {
            return false;
        }
        
        public boolean isShearable(@Nonnull final ItemStack item, final IBlockAccess world, final BlockPos pos) {
            return true;
        }
        
        public List<ItemStack> onSheared(@Nonnull final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
            final IBlockState blockState = world.func_180495_p(pos);
            return Lists.newArrayList((Object[])new ItemStack[] { new ItemStack((Block)this, 1, this.xuBlockState.getDropMetaFromState(blockState)) });
        }
        
        public boolean isLeaves(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
            return true;
        }
        
        public void beginLeavesDecay(final IBlockState state, final World world, final BlockPos pos) {
            if (!(boolean)state.func_177229_b((IProperty)BlockLeaves.field_176236_b)) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)true), 4);
            }
        }
        
        @Nonnull
        public List<ItemStack> getDrops(@Nonnull final IBlockAccess world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state, final int fortune) {
            final Random rand = (world instanceof World) ? ((World)world).field_73012_v : new Random();
            final List<ItemStack> drops = new ArrayList<ItemStack>();
            int chance = this.getSaplingDropChance(state);
            if (fortune > 0) {
                chance -= 2 << fortune;
                if (chance < 10) {
                    chance = 10;
                }
            }
            if (rand.nextInt(chance) == 0) {
                final ItemStack drop = new ItemStack(this.func_180660_a(state, rand, fortune), 1, this.func_180651_a(state));
                if (!StackHelper.isEmpty(drop)) {
                    drops.add(drop);
                }
            }
            chance = 200;
            if (fortune > 0) {
                chance -= 10 << fortune;
                if (chance < 40) {
                    chance = 40;
                }
            }
            if (rand.nextInt(chance) == 0) {
                final ItemStack stack = this.getAppleDrop(world, pos, state, rand, fortune, chance);
                if (StackHelper.isNonNull(stack)) {
                    drops.add(stack);
                }
            }
            return drops;
        }
        
        protected ItemStack getAppleDrop(final IBlockAccess world, final BlockPos pos, final IBlockState state, final Random rand, final int fortune, final int chance) {
            return StackHelper.empty();
        }
        
        @SideOnly(Side.CLIENT)
        public boolean func_176225_a(final IBlockState blockState, @Nonnull final IBlockAccess blockAccess, @Nonnull final BlockPos pos, final EnumFacing side) {
            return (this.isLeavesFancy() || blockAccess.func_180495_p(pos.func_177972_a(side)).func_177230_c() != this) && super.func_176225_a(blockState, blockAccess, pos, side);
        }
    }
    
    public static class XUTreePlanks extends XUBlockStatic
    {
        XUTree tree;
        
        public XUTreePlanks() {
            super(Material.field_151575_d);
            this.tree = (XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting);
            this.func_149711_c(2.0f);
            this.func_149752_b(5.0f);
            this.func_149672_a(SoundType.field_185848_a);
        }
        
        @Nonnull
        @Override
        protected XUBlockStateCreator createBlockState() {
            return ((XUTree)Validate.notNull((Object)XUTree.curXUTreeIniting)).getBuilder(this).build();
        }
        
        @Override
        public BoxModel getModel(final IBlockState state) {
            return this.tree.getModel(state).createPlanksModel();
        }
    }
}
