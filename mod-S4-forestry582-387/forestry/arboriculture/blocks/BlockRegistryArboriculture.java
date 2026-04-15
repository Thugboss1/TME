// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import javax.annotation.Nullable;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import net.minecraftforge.fml.common.eventhandler.Event;
import forestry.api.genetics.AlleleRegisterEvent;
import forestry.api.arboriculture.IAlleleFruit;
import net.minecraftforge.common.MinecraftForge;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import forestry.arboriculture.items.ItemBlockDecorativeLeaves;
import net.minecraft.block.properties.IProperty;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import forestry.arboriculture.items.ItemBlockLeaves;
import forestry.core.items.ItemBlockForestry;
import forestry.arboriculture.genetics.TreeDefinition;
import forestry.arboriculture.items.ItemBlockWoodDoor;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.arboriculture.EnumForestryWoodType;
import java.util.ArrayList;
import forestry.arboriculture.items.ItemBlockWoodSlab;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import forestry.arboriculture.items.ItemBlockWood;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import java.util.List;
import forestry.core.blocks.BlockRegistry;

public class BlockRegistryArboriculture extends BlockRegistry
{
    public final List<BlockArbLog> logs;
    public final List<BlockArbLog> logsFireproof;
    public final List<BlockFireproofVanillaLog> logsVanillaFireproof;
    public final List<BlockArbPlanks> planks;
    public final List<BlockArbPlanks> planksFireproof;
    public final List<BlockFireproofVanillaPlanks> planksVanillaFireproof;
    public final List<BlockArbSlab> slabs;
    public final List<BlockArbSlab> slabsDouble;
    public final List<BlockArbSlab> slabsFireproof;
    public final List<BlockArbSlab> slabsDoubleFireproof;
    public final List<BlockFireproofVanillaSlab> slabsVanillaFireproof;
    public final List<BlockFireproofVanillaSlab> slabsVanillaDoubleFireproof;
    public final List<BlockArbFence> fences;
    public final List<BlockArbFence> fencesFireproof;
    public final List<BlockFireproofVanillaFence> fencesVanillaFireproof;
    public final List<BlockForestryFenceGate> fenceGates;
    public final List<BlockForestryFenceGate> fenceGatesFireproof;
    public final List<BlockForestryFenceGate> fenceGatesVanillaFireproof;
    public final List<BlockForestryStairs> stairs;
    public final List<BlockForestryStairs> stairsFireproof;
    public final List<BlockForestryStairs> stairsVanillaFireproof;
    public final List<BlockArbDoor> doors;
    public final BlockSapling saplingGE;
    public final BlockForestryLeaves leaves;
    public final List<BlockDefaultLeaves> leavesDefault;
    public final Map<String, IBlockState> speciesToLeavesDefault;
    public final List<BlockDefaultLeavesFruit> leavesDefaultFruit;
    public final Map<String, IBlockState> speciesToLeavesDefaultFruit;
    public final List<BlockDecorativeLeaves> leavesDecorative;
    private final Map<String, ItemStack> speciesToLeavesDecorative;
    public final Map<String, BlockFruitPod> podsMap;
    public final BlockArboriculture treeChest;
    
    public BlockRegistryArboriculture() {
        this.logs = BlockArbLog.create(false);
        for (final BlockArbLog block : this.logs) {
            this.registerBlock(block, new ItemBlockWood<Object>(block), "logs." + block.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("logWood", (Block)block);
        }
        this.logsFireproof = BlockArbLog.create(true);
        for (final BlockArbLog block : this.logsFireproof) {
            this.registerBlock(block, new ItemBlockWood<Object>(block), "logs.fireproof." + block.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("logWood", (Block)block);
        }
        this.logsVanillaFireproof = BlockFireproofVanillaLog.create();
        for (final BlockFireproofVanillaLog block2 : this.logsVanillaFireproof) {
            this.registerBlock(block2, new ItemBlockWood<Object>(block2), "logs.vanilla.fireproof." + block2.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("logWood", (Block)block2);
        }
        this.planks = BlockArbPlanks.create(false);
        for (final BlockArbPlanks block3 : this.planks) {
            this.registerBlock(block3, new ItemBlockWood<Object>(block3), "planks." + block3.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("plankWood", block3);
        }
        this.planksFireproof = BlockArbPlanks.create(true);
        for (final BlockArbPlanks block3 : this.planksFireproof) {
            this.registerBlock(block3, new ItemBlockWood<Object>(block3), "planks.fireproof." + block3.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("plankWood", block3);
        }
        this.planksVanillaFireproof = BlockFireproofVanillaPlanks.create();
        for (final BlockFireproofVanillaPlanks block4 : this.planksVanillaFireproof) {
            this.registerBlock(block4, new ItemBlockWood<Object>(block4), "planks.vanilla.fireproof." + block4.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("plankWood", block4);
        }
        this.slabs = BlockArbSlab.create(false, false);
        this.slabsDouble = BlockArbSlab.create(false, true);
        for (int i = 0; i < this.slabs.size(); ++i) {
            final BlockArbSlab slab = this.slabs.get(i);
            final BlockArbSlab slabDouble = this.slabsDouble.get(i);
            this.registerBlock(slab, (ItemBlock)new ItemBlockWoodSlab(slab, slab, slabDouble), "slabs." + slab.getBlockNumber());
            this.registerBlock(slabDouble, (ItemBlock)new ItemBlockWoodSlab(slabDouble, slab, slabDouble), "slabs.double." + slabDouble.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("slabWood", (Block)slab);
        }
        this.slabsFireproof = BlockArbSlab.create(true, false);
        this.slabsDoubleFireproof = BlockArbSlab.create(true, true);
        for (int i = 0; i < this.slabsFireproof.size(); ++i) {
            final BlockArbSlab slab = this.slabsFireproof.get(i);
            final BlockArbSlab slabDouble = this.slabsDoubleFireproof.get(i);
            this.registerBlock(slab, (ItemBlock)new ItemBlockWoodSlab(slab, slab, slabDouble), "slabs.fireproof." + slab.getBlockNumber());
            this.registerBlock(slabDouble, (ItemBlock)new ItemBlockWoodSlab(slabDouble, slab, slabDouble), "slabs.double.fireproof." + slabDouble.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("slabWood", (Block)slab);
        }
        this.slabsVanillaFireproof = BlockFireproofVanillaSlab.create(false);
        this.slabsVanillaDoubleFireproof = BlockFireproofVanillaSlab.create(true);
        for (int i = 0; i < this.slabsVanillaFireproof.size(); ++i) {
            final BlockForestrySlab slab2 = this.slabsVanillaFireproof.get(i);
            final BlockForestrySlab slabDouble2 = this.slabsVanillaDoubleFireproof.get(i);
            this.registerBlock(slab2, (ItemBlock)new ItemBlockWoodSlab(slab2, slab2, slabDouble2), "slabs.vanilla.fireproof." + slab2.getBlockNumber());
            this.registerBlock(slabDouble2, (ItemBlock)new ItemBlockWoodSlab(slabDouble2, slab2, slabDouble2), "slabs.vanilla.double.fireproof." + slabDouble2.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("slabWood", (Block)slab2);
        }
        this.fences = BlockArbFence.create(false);
        for (final BlockArbFence block5 : this.fences) {
            this.registerBlock(block5, new ItemBlockWood<Object>(block5), "fences." + block5.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("fenceWood", (Block)block5);
        }
        this.fencesFireproof = BlockArbFence.create(true);
        for (final BlockArbFence block5 : this.fencesFireproof) {
            this.registerBlock(block5, new ItemBlockWood<Object>(block5), "fences.fireproof." + block5.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("fenceWood", (Block)block5);
        }
        this.fencesVanillaFireproof = BlockFireproofVanillaFence.create();
        for (final BlockFireproofVanillaFence block6 : this.fencesVanillaFireproof) {
            this.registerBlock(block6, new ItemBlockWood<Object>(block6), "fences.vanilla.fireproof." + block6.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("fenceWood", (Block)block6);
        }
        this.fenceGates = new ArrayList<BlockForestryFenceGate>();
        this.fenceGatesFireproof = new ArrayList<BlockForestryFenceGate>();
        for (final EnumForestryWoodType woodType : EnumForestryWoodType.VALUES) {
            final BlockForestryFenceGate fenceGate = new BlockForestryFenceGate(false, (T)woodType);
            this.registerBlock((Block)fenceGate, new ItemBlockWood<Object>(fenceGate), "fence.gates." + woodType);
            BlockRegistry.registerOreDictWildcard("fenceGateWood", (Block)fenceGate);
            this.fenceGates.add(fenceGate);
            final BlockForestryFenceGate fenceGateFireproof = new BlockForestryFenceGate(true, (T)woodType);
            this.registerBlock((Block)fenceGateFireproof, new ItemBlockWood<Object>(fenceGateFireproof), "fence.gates.fireproof." + woodType);
            BlockRegistry.registerOreDictWildcard("fenceGateWood", (Block)fenceGateFireproof);
            this.fenceGatesFireproof.add(fenceGateFireproof);
        }
        this.fenceGatesVanillaFireproof = new ArrayList<BlockForestryFenceGate>();
        for (final EnumVanillaWoodType woodType2 : EnumVanillaWoodType.VALUES) {
            final BlockForestryFenceGate fenceGateFireproof2 = new BlockForestryFenceGate(true, (T)woodType2);
            this.registerBlock((Block)fenceGateFireproof2, new ItemBlockWood<Object>(fenceGateFireproof2), "fence.gates.vanilla.fireproof." + woodType2);
            BlockRegistry.registerOreDictWildcard("fenceGateWood", (Block)fenceGateFireproof2);
            this.fenceGatesFireproof.add(fenceGateFireproof2);
        }
        this.stairs = new ArrayList<BlockForestryStairs>();
        for (final BlockArbPlanks plank : this.planks) {
            for (final IBlockState blockState : plank.func_176194_O().func_177619_a()) {
                final int meta = plank.func_176201_c(blockState);
                final EnumForestryWoodType woodType3 = plank.getWoodType(meta);
                final BlockForestryStairs stair = new BlockForestryStairs(false, blockState, (T)woodType3);
                this.registerBlock((Block)stair, new ItemBlockWood<Object>(stair), "stairs." + woodType3);
                BlockRegistry.registerOreDictWildcard("stairWood", (Block)stair);
                this.stairs.add(stair);
            }
        }
        this.stairsFireproof = new ArrayList<BlockForestryStairs>();
        for (final BlockArbPlanks plank : this.planksFireproof) {
            for (final IBlockState blockState : plank.func_176194_O().func_177619_a()) {
                final int meta = plank.func_176201_c(blockState);
                final EnumForestryWoodType woodType3 = plank.getWoodType(meta);
                final BlockForestryStairs stair = new BlockForestryStairs(true, blockState, (T)woodType3);
                this.registerBlock((Block)stair, new ItemBlockWood<Object>(stair), "stairs.fireproof." + woodType3);
                BlockRegistry.registerOreDictWildcard("stairWood", (Block)stair);
                this.stairsFireproof.add(stair);
            }
        }
        this.stairsVanillaFireproof = new ArrayList<BlockForestryStairs>();
        for (final BlockFireproofVanillaPlanks plank2 : this.planksVanillaFireproof) {
            for (final IBlockState blockState : plank2.func_176194_O().func_177619_a()) {
                final int meta = plank2.func_176201_c(blockState);
                final EnumVanillaWoodType woodType4 = plank2.getWoodType(meta);
                final BlockForestryStairs stair = new BlockForestryStairs(true, blockState, (T)woodType4);
                this.registerBlock((Block)stair, new ItemBlockWood<Object>(stair), "stairs.vanilla.fireproof." + woodType4);
                BlockRegistry.registerOreDictWildcard("stairWood", (Block)stair);
                this.stairsVanillaFireproof.add(stair);
            }
        }
        this.doors = new ArrayList<BlockArbDoor>();
        for (final EnumForestryWoodType woodType : EnumForestryWoodType.VALUES) {
            final BlockArbDoor door = new BlockArbDoor(woodType);
            this.registerBlock((Block)door, new ItemBlockWoodDoor(door), "doors." + woodType);
            BlockRegistry.registerOreDictWildcard("doorWood", (Block)door);
            this.doors.add(door);
        }
        TreeDefinition.preInit();
        this.registerBlock(this.saplingGE = new BlockSapling(), new ItemBlockForestry<Object>(this.saplingGE), "sapling_ge");
        BlockRegistry.registerOreDictWildcard("treeSapling", (Block)this.saplingGE);
        this.registerBlock(this.leaves = new BlockForestryLeaves(), new ItemBlockLeaves(this.leaves), "leaves");
        BlockRegistry.registerOreDictWildcard("treeLeaves", (Block)this.leaves);
        this.leavesDefault = BlockDefaultLeaves.create();
        this.speciesToLeavesDefault = new HashMap<String, IBlockState>();
        for (final BlockDefaultLeaves leaves : this.leavesDefault) {
            this.registerBlock(leaves, new ItemBlockLeaves(leaves), "leaves.default." + leaves.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("treeLeaves", (Block)leaves);
            final PropertyTreeType treeType = leaves.getVariant();
            for (final TreeDefinition treeDefinition : treeType.func_177700_c()) {
                Preconditions.checkNotNull((Object)treeDefinition);
                final String speciesUid = treeDefinition.getUID();
                final IBlockState blockState2 = leaves.func_176223_P().func_177226_a((IProperty)treeType, (Comparable)treeDefinition);
                this.speciesToLeavesDefault.put(speciesUid, blockState2);
            }
        }
        this.leavesDefaultFruit = BlockDefaultLeavesFruit.create();
        this.speciesToLeavesDefaultFruit = new HashMap<String, IBlockState>();
        for (final BlockDefaultLeavesFruit leaves2 : this.leavesDefaultFruit) {
            this.registerBlock(leaves2, new ItemBlockLeaves(leaves2), "leaves.default.fruit." + leaves2.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("treeLeaves", (Block)leaves2);
            final PropertyTreeTypeFruit treeType2 = leaves2.getVariant();
            for (final PropertyTreeTypeFruit.LeafVariant variant : treeType2.func_177700_c()) {
                Preconditions.checkNotNull((Object)variant);
                final String speciesUid = variant.definition.getUID();
                final IBlockState blockState2 = leaves2.func_176223_P().func_177226_a((IProperty)treeType2, (Comparable)variant);
                this.speciesToLeavesDefaultFruit.put(speciesUid, blockState2);
            }
        }
        this.leavesDecorative = BlockDecorativeLeaves.create();
        this.speciesToLeavesDecorative = new HashMap<String, ItemStack>();
        for (final BlockDecorativeLeaves leaves3 : this.leavesDecorative) {
            this.registerBlock(leaves3, new ItemBlockDecorativeLeaves(leaves3), "leaves.decorative." + leaves3.getBlockNumber());
            BlockRegistry.registerOreDictWildcard("treeLeaves", leaves3);
            for (final IBlockState state : leaves3.func_176194_O().func_177619_a()) {
                final TreeDefinition treeDefinition = (TreeDefinition)state.func_177229_b((IProperty)leaves3.getVariant());
                final String speciesUid = treeDefinition.getUID();
                final int meta2 = leaves3.func_176201_c(state);
                this.speciesToLeavesDecorative.put(speciesUid, new ItemStack((Block)leaves3, 1, meta2));
            }
        }
        AlleleFruits.registerAlleles();
        MinecraftForge.EVENT_BUS.post((Event)new AlleleRegisterEvent<Object>(IAlleleFruit.class));
        this.podsMap = new HashMap<String, BlockFruitPod>();
        for (final BlockFruitPod pod : BlockFruitPod.create()) {
            final IAlleleFruit fruit = pod.getFruit();
            this.registerBlock(pod, "pods." + fruit.getModelName());
            this.podsMap.put(fruit.getUID(), pod);
        }
        this.registerBlock(this.treeChest = new BlockArboriculture(BlockTypeArboricultureTesr.ARB_CHEST), new ItemBlockForestry<Object>(this.treeChest), "tree_chest");
    }
    
    public ItemStack getDecorativeLeaves(final String speciesUid) {
        final ItemStack itemStack = this.speciesToLeavesDecorative.get(speciesUid);
        if (itemStack == null) {
            return ItemStack.field_190927_a;
        }
        return itemStack.func_77946_l();
    }
    
    public IBlockState getDefaultLeaves(final String speciesUid) {
        return this.speciesToLeavesDefault.get(speciesUid);
    }
    
    public IBlockState getDefaultLeavesFruit(final String speciesUid) {
        return this.speciesToLeavesDefaultFruit.get(speciesUid);
    }
    
    @Nullable
    public BlockFruitPod getFruitPod(final IAlleleFruit fruit) {
        return this.podsMap.get(fruit.getUID());
    }
}
