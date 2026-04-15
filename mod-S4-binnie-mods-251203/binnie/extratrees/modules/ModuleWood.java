// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.modules;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import binnie.core.models.DoublePassBakedModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraftforge.client.event.ModelBakeEvent;
import forestry.api.lepidopterology.IButterflyRoot;
import forestry.api.arboriculture.ITreeRoot;
import forestry.api.genetics.AlleleSpeciesRegisterEvent;
import forestry.api.core.ForestryAPI;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.api.genetics.AlleleRegisterEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.renderer.texture.TextureMap;
import binnie.extratrees.wood.planks.IPlankType;
import binnie.extratrees.wood.WoodManager;
import net.minecraft.client.Minecraft;
import binnie.extratrees.genetics.fruits.FruitSprite;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.arboriculture.IWoodAccess;
import binnie.core.liquid.ILiquidDefinition;
import binnie.extratrees.items.ExtraTreeLiquid;
import binnie.extratrees.blocks.decor.MultiFenceRecipeSolid;
import binnie.extratrees.blocks.decor.MultiFenceRecipeEmbedded;
import net.minecraftforge.registries.IForgeRegistryEntry;
import binnie.extratrees.blocks.decor.MultiFenceRecipeSize;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import binnie.core.Mods;
import forestry.core.fluids.Fluids;
import forestry.api.recipes.RecipeManagers;
import binnie.core.util.ModuleUtils;
import forestry.api.arboriculture.TreeManager;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.init.Items;
import binnie.core.util.RecipeUtil;
import binnie.extratrees.genetics.ButterflySpecies;
import binnie.core.BinnieCore;
import binnie.extratrees.genetics.ExtraTreeMutation;
import binnie.extratrees.genetics.AlleleETFruitDefinition;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.arboriculture.IWoodTyped;
import binnie.extratrees.wood.planks.ForestryPlanks;
import binnie.design.api.IDesignMaterial;
import binnie.extratrees.api.CarpentryManager;
import binnie.extratrees.wood.planks.VanillaPlanks;
import binnie.extratrees.blocks.property.PropertyETType;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import binnie.extratrees.wood.EnumShrubLog;
import binnie.extratrees.items.ItemBlockETDecorativeLeaves;
import java.util.HashMap;
import binnie.extratrees.blocks.property.PropertyETTypeFruit;
import net.minecraft.block.properties.IProperty;
import com.google.common.base.Preconditions;
import binnie.extratrees.genetics.ETTreeDefinition;
import forestry.arboriculture.blocks.BlockAbstractLeaves;
import forestry.arboriculture.items.ItemBlockLeaves;
import forestry.arboriculture.ModuleArboriculture;
import binnie.core.block.ItemMetadata;
import binnie.extratrees.blocks.wood.ItemBlockETWoodDoor;
import java.util.Collection;
import binnie.extratrees.wood.planks.ExtraTreePlanks;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import binnie.extratrees.blocks.wood.ItemETSlab;
import net.minecraft.item.ItemBlock;
import binnie.extratrees.blocks.wood.ItemBlockETWood;
import binnie.extratrees.ExtraTrees;
import forestry.arboriculture.WoodAccess;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.block.Block;
import binnie.extratrees.blocks.wood.BlockShrubLog;
import javax.annotation.Nullable;
import binnie.extratrees.blocks.decor.BlockMultiFence;
import binnie.extratrees.blocks.BlockETDefaultLeavesFruit;
import binnie.extratrees.blocks.BlockETDefaultLeaves;
import net.minecraft.item.ItemStack;
import java.util.Map;
import binnie.extratrees.blocks.BlockETDecorativeLeaves;
import binnie.extratrees.blocks.wood.BlockETDoor;
import forestry.arboriculture.blocks.BlockForestryFenceGate;
import binnie.extratrees.blocks.wood.BlockETFence;
import binnie.extratrees.wood.EnumETLog;
import forestry.arboriculture.blocks.BlockForestryStairs;
import binnie.extratrees.blocks.wood.BlockETSlab;
import binnie.extratrees.blocks.wood.BlockETPlank;
import binnie.extratrees.blocks.wood.BlockETLog;
import java.util.List;
import forestry.api.modules.ForestryModule;
import binnie.core.modules.BlankModule;

@ForestryModule(moduleID = "extratrees.wood", containerID = "extratrees", name = "Wood", unlocalizedDescription = "extratrees.module.wood")
public class ModuleWood extends BlankModule
{
    public static List<BlockETLog> logs;
    public static List<BlockETLog> logsFireproof;
    public static List<BlockETPlank> planks;
    public static List<BlockETPlank> planksFireproof;
    public static List<BlockETSlab> slabs;
    public static List<BlockETSlab> slabsDouble;
    public static List<BlockETSlab> slabsFireproof;
    public static List<BlockETSlab> slabsDoubleFireproof;
    public static List<BlockForestryStairs<EnumETLog>> stairs;
    public static List<BlockForestryStairs<EnumETLog>> stairsFireproof;
    public static List<BlockETFence> fences;
    public static List<BlockETFence> fencesFireproof;
    public static List<BlockForestryFenceGate<EnumETLog>> fenceGates;
    public static List<BlockForestryFenceGate<EnumETLog>> fenceGatesFireproof;
    public static List<BlockETDoor> doors;
    public static List<BlockETDecorativeLeaves> leavesDecorative;
    public static Map<String, ItemStack> speciesToLeavesDecorative;
    public static List<BlockETDefaultLeaves> leavesDefault;
    public static List<BlockETDefaultLeavesFruit> leavesDefaultFruit;
    @Nullable
    public static BlockMultiFence blockMultiFence;
    @Nullable
    public static BlockShrubLog shrubLog;
    
    public ModuleWood() {
        super("extratrees", "extratrees.core");
    }
    
    private static void registerOreDictWildcard(final String oreDictName, final Block block) {
        OreDictionary.registerOre(oreDictName, new ItemStack(block, 1, 32767));
    }
    
    public static ItemStack getDecorativeLeaves(final String speciesUid) {
        final ItemStack itemStack = ModuleWood.speciesToLeavesDecorative.get(speciesUid);
        return itemStack.func_77946_l();
    }
    
    public void registerItemsAndBlocks() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        final WoodAccess woodAccess = WoodAccess.getInstance();
        registerPlanks();
        ModuleWood.logs = BlockETLog.create(false);
        ModuleWood.logsFireproof = BlockETLog.create(true);
        for (final BlockETLog block : ModuleWood.logs) {
            ExtraTrees.proxy.registerBlock(block, (ItemBlock)new ItemBlockETWood((Block)block));
            registerOreDictWildcard("logWood", (Block)block);
        }
        ModuleWood.logsFireproof = BlockETLog.create(true);
        for (final BlockETLog block : ModuleWood.logsFireproof) {
            ExtraTrees.proxy.registerBlock(block, (ItemBlock)new ItemBlockETWood((Block)block));
            registerOreDictWildcard("logWood", (Block)block);
        }
        woodAccess.registerLogs((List)ModuleWood.logs);
        woodAccess.registerLogs((List)ModuleWood.logsFireproof);
        ModuleWood.planks = BlockETPlank.create(false);
        for (final BlockETPlank block2 : ModuleWood.planks) {
            ExtraTrees.proxy.registerBlock(block2, (ItemBlock)new ItemBlockETWood((Block)block2));
            registerOreDictWildcard("plankWood", (Block)block2);
        }
        ModuleWood.planksFireproof = BlockETPlank.create(true);
        for (final BlockETPlank block2 : ModuleWood.planksFireproof) {
            ExtraTrees.proxy.registerBlock(block2, (ItemBlock)new ItemBlockETWood((Block)block2));
            registerOreDictWildcard("plankWood", (Block)block2);
        }
        woodAccess.registerPlanks((List)ModuleWood.planks);
        woodAccess.registerPlanks((List)ModuleWood.planksFireproof);
        ModuleWood.slabs = BlockETSlab.create(false, false);
        ModuleWood.slabsDouble = BlockETSlab.create(false, true);
        for (int i = 0; i < ModuleWood.slabs.size(); ++i) {
            final BlockETSlab slab = ModuleWood.slabs.get(i);
            final BlockETSlab slabDouble = ModuleWood.slabsDouble.get(i);
            ExtraTrees.proxy.registerBlock(slab, (ItemBlock)new ItemETSlab(slab, slab, slabDouble));
            ExtraTrees.proxy.registerBlock(slabDouble, (ItemBlock)new ItemETSlab(slabDouble, slab, slabDouble));
            registerOreDictWildcard("slabWood", (Block)slab);
        }
        ModuleWood.slabsFireproof = BlockETSlab.create(true, false);
        ModuleWood.slabsDoubleFireproof = BlockETSlab.create(true, true);
        for (int i = 0; i < ModuleWood.slabsFireproof.size(); ++i) {
            final BlockETSlab slab = ModuleWood.slabsFireproof.get(i);
            final BlockETSlab slabDouble = ModuleWood.slabsDoubleFireproof.get(i);
            ExtraTrees.proxy.registerBlock(slab, (ItemBlock)new ItemETSlab(slab, slab, slabDouble));
            ExtraTrees.proxy.registerBlock(slabDouble, (ItemBlock)new ItemETSlab(slabDouble, slab, slabDouble));
            registerOreDictWildcard("slabWood", (Block)slab);
        }
        woodAccess.registerSlabs((List)ModuleWood.slabs);
        woodAccess.registerSlabs((List)ModuleWood.slabsFireproof);
        ModuleWood.stairs = new ArrayList<BlockForestryStairs<EnumETLog>>();
        for (final BlockETPlank plank : ModuleWood.planks) {
            for (final IBlockState blockState : plank.func_176194_O().func_177619_a()) {
                final int meta = plank.func_176201_c(blockState);
                final EnumETLog woodType = plank.getWoodType(meta);
                final BlockForestryStairs<EnumETLog> stair = (BlockForestryStairs<EnumETLog>)new BlockForestryStairs(false, blockState, (Enum)woodType);
                final String name = "stairs." + woodType;
                stair.setRegistryName(new ResourceLocation("extratrees", name));
                stair.func_149663_c(name);
                ExtraTrees.proxy.registerBlock((Block)stair, (ItemBlock)new ItemBlockETWood((Block)stair));
                ModuleWood.stairs.add(stair);
                registerOreDictWildcard("stairWood", (Block)stair);
            }
        }
        ModuleWood.stairsFireproof = new ArrayList<BlockForestryStairs<EnumETLog>>();
        for (final BlockETPlank plank : ModuleWood.planksFireproof) {
            for (final IBlockState blockState : plank.func_176194_O().func_177619_a()) {
                final int meta = plank.func_176201_c(blockState);
                final EnumETLog woodType = plank.getWoodType(meta);
                final BlockForestryStairs<EnumETLog> stair = (BlockForestryStairs<EnumETLog>)new BlockForestryStairs(true, blockState, (Enum)woodType);
                final String name = "stairs.fireproof." + woodType;
                stair.setRegistryName(new ResourceLocation("extratrees", name));
                stair.func_149663_c(name);
                ExtraTrees.proxy.registerBlock((Block)stair, (ItemBlock)new ItemBlockETWood((Block)stair));
                ModuleWood.stairsFireproof.add(stair);
                registerOreDictWildcard("stairWood", (Block)stair);
            }
        }
        woodAccess.registerStairs((List)ModuleWood.stairs);
        woodAccess.registerStairs((List)ModuleWood.stairsFireproof);
        ModuleWood.fences = BlockETFence.create(false);
        for (final BlockETFence block3 : ModuleWood.fences) {
            ExtraTrees.proxy.registerBlock(block3, (ItemBlock)new ItemBlockETWood((Block)block3));
            registerOreDictWildcard("fenceWood", (Block)block3);
            FMLInterModComms.sendMessage("forestry", "add-fence-block", block3.getRegistryName().toString());
        }
        ModuleWood.fencesFireproof = BlockETFence.create(true);
        for (final BlockETFence block3 : ModuleWood.fencesFireproof) {
            ExtraTrees.proxy.registerBlock(block3, (ItemBlock)new ItemBlockETWood((Block)block3));
            registerOreDictWildcard("fenceWood", (Block)block3);
            FMLInterModComms.sendMessage("forestry", "add-fence-block", block3.getRegistryName().toString());
        }
        woodAccess.registerFences((List)ModuleWood.fences);
        woodAccess.registerFences((List)ModuleWood.fencesFireproof);
        ModuleWood.fenceGates = new ArrayList<BlockForestryFenceGate<EnumETLog>>();
        ModuleWood.fenceGatesFireproof = new ArrayList<BlockForestryFenceGate<EnumETLog>>();
        for (final ExtraTreePlanks plankType : ExtraTreePlanks.VALUES) {
            final EnumETLog woodType2 = plankType.getWoodType();
            final BlockForestryFenceGate<EnumETLog> fenceGate = (BlockForestryFenceGate<EnumETLog>)new BlockForestryFenceGate(false, (Enum)woodType2);
            final String name2 = "fence.gates." + woodType2;
            fenceGate.setRegistryName(new ResourceLocation("extratrees", name2));
            fenceGate.func_149663_c(name2);
            ExtraTrees.proxy.registerBlock((Block)fenceGate, (ItemBlock)new ItemBlockETWood((Block)fenceGate));
            registerOreDictWildcard("fenceGateWood", (Block)fenceGate);
            ModuleWood.fenceGates.add(fenceGate);
            FMLInterModComms.sendMessage("forestry", "add-fence-block", fenceGate.getRegistryName().toString());
            final BlockForestryFenceGate<EnumETLog> fenceGateFireproof = (BlockForestryFenceGate<EnumETLog>)new BlockForestryFenceGate(true, (Enum)woodType2);
            final String nameFireproof = "fence.gates.fireproof." + woodType2;
            fenceGateFireproof.setRegistryName(new ResourceLocation("extratrees", nameFireproof));
            fenceGateFireproof.func_149663_c(nameFireproof);
            ExtraTrees.proxy.registerBlock((Block)fenceGateFireproof, (ItemBlock)new ItemBlockETWood((Block)fenceGateFireproof));
            registerOreDictWildcard("fenceGateWood", (Block)fenceGateFireproof);
            ModuleWood.fenceGatesFireproof.add(fenceGateFireproof);
            FMLInterModComms.sendMessage("forestry", "add-fence-block", fenceGateFireproof.getRegistryName().toString());
        }
        woodAccess.registerFenceGates((List)new ArrayList(ModuleWood.fenceGates));
        woodAccess.registerFenceGates((List)new ArrayList(ModuleWood.fenceGatesFireproof));
        ModuleWood.doors = new ArrayList<BlockETDoor>();
        for (final EnumETLog woodType3 : EnumETLog.VALUES) {
            if (woodType3.hasProducts()) {
                final BlockETDoor door = new BlockETDoor(woodType3);
                ExtraTrees.proxy.registerBlock((Block)door, (ItemBlock)new ItemBlockETWoodDoor(door));
                registerOreDictWildcard("doorWood", (Block)door);
                ModuleWood.doors.add(door);
            }
        }
        this.registerDoors(woodAccess, ModuleWood.doors);
        ModuleWood.blockMultiFence = new BlockMultiFence();
        ExtraTrees.proxy.registerBlock(ModuleWood.blockMultiFence, new ItemMetadata((Block)ModuleWood.blockMultiFence));
        ModuleWood.leavesDefault = BlockETDefaultLeaves.create();
        final Map speciesToLeavesDefault = ModuleArboriculture.getBlocks().speciesToLeavesDefault;
        for (final BlockETDefaultLeaves leaves : ModuleWood.leavesDefault) {
            ExtraTrees.proxy.registerBlock(leaves, (ItemBlock)new ItemBlockLeaves((BlockAbstractLeaves)leaves));
            registerOreDictWildcard("treeLeaves", (Block)leaves);
            final PropertyETType treeType = leaves.getVariant();
            for (final ETTreeDefinition treeDefinition : treeType.func_177700_c()) {
                Preconditions.checkNotNull((Object)treeDefinition);
                final String speciesUid = treeDefinition.getUID();
                final IBlockState blockState2 = leaves.func_176223_P().func_177226_a((IProperty)treeType, (Comparable)treeDefinition);
                speciesToLeavesDefault.put(speciesUid, blockState2);
            }
        }
        ModuleWood.leavesDefaultFruit = BlockETDefaultLeavesFruit.create();
        final Map speciesToLeavesDefaultFruit = ModuleArboriculture.getBlocks().speciesToLeavesDefaultFruit;
        for (final BlockETDefaultLeavesFruit leaves2 : ModuleWood.leavesDefaultFruit) {
            ExtraTrees.proxy.registerBlock(leaves2, (ItemBlock)new ItemBlockLeaves((BlockAbstractLeaves)leaves2));
            registerOreDictWildcard("treeLeaves", (Block)leaves2);
            final PropertyETTypeFruit treeType2 = leaves2.getVariant();
            for (final PropertyETTypeFruit.LeafVariant leafVariant : treeType2.func_177700_c()) {
                Preconditions.checkNotNull((Object)leafVariant);
                final String speciesUid2 = leafVariant.definition.getUID();
                final IBlockState blockState3 = leaves2.func_176223_P().func_177226_a((IProperty)treeType2, (Comparable)leafVariant);
                speciesToLeavesDefaultFruit.put(speciesUid2, blockState3);
            }
        }
        ModuleWood.leavesDecorative = BlockETDecorativeLeaves.create();
        ModuleWood.speciesToLeavesDecorative = new HashMap<String, ItemStack>();
        for (final BlockETDecorativeLeaves leaves3 : ModuleWood.leavesDecorative) {
            ExtraTrees.proxy.registerBlock(leaves3, (ItemBlock)new ItemBlockETDecorativeLeaves(leaves3));
            registerOreDictWildcard("treeLeaves", leaves3);
            for (final IBlockState state : leaves3.func_176194_O().func_177619_a()) {
                final ETTreeDefinition treeDefinition2 = (ETTreeDefinition)state.func_177229_b((IProperty)leaves3.getVariant());
                final String speciesUid2 = treeDefinition2.getUID();
                final int meta2 = leaves3.func_176201_c(state);
                ModuleWood.speciesToLeavesDecorative.put(speciesUid2, new ItemStack((Block)leaves3, 1, meta2));
            }
        }
        ModuleWood.shrubLog = new BlockShrubLog();
        ExtraTrees.proxy.registerBlock(ModuleWood.shrubLog, (ItemBlock)new ItemBlockETWood(ModuleWood.shrubLog));
        woodAccess.register((IWoodType)EnumShrubLog.INSTANCE, WoodBlockKind.LOG, false, ModuleWood.shrubLog.func_176203_a(0), new ItemStack((Block)ModuleWood.shrubLog, 1, 0));
        woodAccess.register((IWoodType)EnumShrubLog.INSTANCE, WoodBlockKind.LOG, true, ModuleWood.shrubLog.func_176203_a(1), new ItemStack((Block)ModuleWood.shrubLog, 1, 1));
    }
    
    public static void registerPlanks() {
        for (final VanillaPlanks plank : VanillaPlanks.values()) {
            CarpentryManager.carpentryInterface.registerCarpentryWood(plank.ordinal(), plank);
        }
        for (final ExtraTreePlanks plank2 : ExtraTreePlanks.values()) {
            CarpentryManager.carpentryInterface.registerCarpentryWood(plank2.ordinal() + 32, plank2);
        }
        for (final ForestryPlanks plank3 : ForestryPlanks.values()) {
            CarpentryManager.carpentryInterface.registerCarpentryWood(plank3.ordinal() + 128, plank3);
        }
    }
    
    private void registerDoors(final WoodAccess woodAccess, final List<BlockETDoor> blocks) {
        for (final BlockETDoor block : blocks) {
            this.registerWithoutVariants(woodAccess, block, WoodBlockKind.DOOR);
        }
    }
    
    private <T extends Block & IWoodTyped> void registerWithoutVariants(final WoodAccess woodAccess, final T woodTyped, final WoodBlockKind woodBlockKind) {
        final boolean fireproof = woodTyped.isFireproof();
        final IBlockState blockState = woodTyped.func_176223_P();
        final IWoodType woodType = woodTyped.getWoodType(0);
        final ItemStack itemStack = new ItemStack((Block)woodTyped);
        if (!(woodType instanceof EnumVanillaWoodType)) {
            ModuleArboriculture.proxy.registerWoodModel((Block)woodTyped, false);
        }
        woodAccess.register(woodType, woodBlockKind, fireproof, blockState, itemStack);
    }
    
    public void doInit() {
        AlleleETFruitDefinition.init();
        ETTreeDefinition.initTrees();
        ExtraTreeMutation.init();
        if (BinnieCore.isLepidopteryActive()) {
            ButterflySpecies.initButterflies();
        }
        final RecipeUtil recipeUtil = new RecipeUtil("extratrees");
        for (final BlockETLog log : ModuleWood.logs) {
            final ItemStack logInput = new ItemStack((Block)log, 1, 32767);
            final ItemStack coalOutput = new ItemStack(Items.field_151044_h, 1, 1);
            GameRegistry.addSmelting(logInput, coalOutput, 0.15f);
        }
        final IWoodAccess woodAccess = TreeManager.woodAccess;
        for (final EnumETLog log2 : EnumETLog.VALUES) {
            final ItemStack logs = woodAccess.getStack((IWoodType)log2, WoodBlockKind.LOG, false);
            final ItemStack planks = log2.getPlank().getStack(false);
            final ItemStack fireproofLogs = woodAccess.getStack((IWoodType)log2, WoodBlockKind.LOG, true);
            final ItemStack fireproofPlanks = log2.getPlank().getStack(true);
            planks.func_190920_e(4);
            recipeUtil.addShapelessRecipe(log2.getUid() + "_planks", planks.func_77946_l(), logs.func_77946_l());
            fireproofPlanks.func_190920_e(4);
            recipeUtil.addShapelessRecipe(log2.getUid() + "_fireproof_planks", fireproofPlanks.func_77946_l(), fireproofLogs);
            if (ModuleUtils.isModuleActive("factory", "apiculture")) {
                logs.func_190920_e(1);
                fireproofLogs.func_190920_e(1);
                RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, Fluids.GLASS.getFluid(500), fireproofLogs.func_77946_l(), new Object[] { " # ", "#X#", " # ", '#', Mods.Forestry.item("refractory_wax"), 'X', logs.func_77946_l() });
            }
        }
        for (final ExtraTreePlanks plankType : ExtraTreePlanks.VALUES) {
            for (final boolean fireproof : new boolean[] { false, true }) {
                final ItemStack planks2 = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.PLANKS, fireproof);
                final ItemStack slabs = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.SLAB, fireproof);
                final ItemStack fences = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.FENCE, fireproof);
                final ItemStack fenceGates = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.FENCE_GATE, fireproof);
                final ItemStack stairs = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.STAIRS, fireproof);
                String plankUid = plankType.getWoodType().getUid();
                if (fireproof) {
                    plankUid += "_fireproof";
                }
                stairs.func_190920_e(4);
                recipeUtil.addRecipe(plankUid + "_stairs", stairs.func_77946_l(), "#  ", "## ", "###", '#', planks2.func_77946_l());
                slabs.func_190920_e(6);
                recipeUtil.addRecipe(plankUid + "_slabs", slabs.func_77946_l(), "###", '#', planks2.func_77946_l());
                fences.func_190920_e(3);
                planks2.func_190920_e(1);
                recipeUtil.addRecipe(plankUid + "_fences", fences.func_77946_l(), "#X#", "#X#", '#', planks2.func_77946_l(), 'X', "stickWood");
                fenceGates.func_190920_e(1);
                planks2.func_190920_e(1);
                recipeUtil.addRecipe(plankUid + "_fence_gates", fenceGates.func_77946_l(), "X#X", "X#X", '#', planks2.func_77946_l(), 'X', "stickWood");
                if (!fireproof) {
                    final ItemStack doors = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.DOOR, false);
                    doors.func_190920_e(3);
                    planks2.func_190920_e(1);
                    recipeUtil.addRecipe(plankUid + "_doors", doors.func_77946_l(), "## ", "## ", "## ", '#', planks2.func_77946_l());
                }
            }
            if (ModuleUtils.isModuleActive("factory", "apiculture")) {
                final ItemStack planks3 = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.PLANKS, false);
                final ItemStack fireproofPlanks2 = woodAccess.getStack((IWoodType)plankType.getWoodType(), WoodBlockKind.PLANKS, true);
                planks3.func_190920_e(1);
                fireproofPlanks2.func_190920_e(5);
                RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, Fluids.GLASS.getFluid(500), fireproofPlanks2.func_77946_l(), new Object[] { "X#X", "#X#", "X#X", '#', Mods.Forestry.item("refractory_wax"), 'X', planks3.func_77946_l() });
            }
        }
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)new MultiFenceRecipeSize());
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)new MultiFenceRecipeEmbedded());
        ForgeRegistries.RECIPES.register((IForgeRegistryEntry)new MultiFenceRecipeSolid());
        this.addSqueezer((IWoodType)EnumVanillaWoodType.SPRUCE, ExtraTreeLiquid.Resin, 50);
    }
    
    private void addSqueezer(final IWoodType log, final ILiquidDefinition liquid, final int amount, final float pulpChance) {
        final FluidStack liquidStack = liquid.get(amount);
        final ItemStack logStack = TreeManager.woodAccess.getStack(log, WoodBlockKind.LOG, false);
        RecipeManagers.squeezerManager.addRecipe(10, logStack, liquidStack, Mods.Forestry.stack("wood_pulp"), (int)(100.0f * pulpChance));
    }
    
    private void addSqueezer(final IWoodType log, final ILiquidDefinition liquid, final int amount) {
        this.addSqueezer(log, liquid, amount, 0.5f);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void registerSprites(final TextureStitchEvent.Pre event) {
        for (final FruitSprite sprite : FruitSprite.VALUES) {
            sprite.registerSprites();
        }
        final TextureMap map = Minecraft.func_71410_x().func_147117_R();
        for (final IPlankType type : WoodManager.getAllPlankTypes()) {
            type.registerSprites(map);
        }
    }
    
    @SubscribeEvent
    public static void onRegisterAllele(final AlleleRegisterEvent<IAlleleFruit> event) {
        if (!ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.wood")) {
            return;
        }
        if (event.getAlleleClass() == IAlleleFruit.class) {
            AlleleETFruitDefinition.preInit();
        }
    }
    
    @SubscribeEvent
    public static void speciesRegister(final AlleleSpeciesRegisterEvent event) {
        if (!ForestryAPI.moduleManager.isModuleEnabled("extratrees", "extratrees.wood")) {
            return;
        }
        if (event.getRoot() instanceof ITreeRoot) {
            ETTreeDefinition.preInitTrees();
            ExtraTreePlanks.initWoodTypes();
        }
        else if (event.getRoot() instanceof IButterflyRoot && BinnieCore.isLepidopteryActive()) {
            ButterflySpecies.preInit();
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onBakedEvent(final ModelBakeEvent e) {
        final List<ModelResourceLocation> models = (List<ModelResourceLocation>)e.getModelRegistry().func_148742_b().stream().filter(mrl -> mrl.func_110624_b().startsWith("extratrees")).filter(mrl -> mrl.func_110623_a().startsWith("germlings")).collect(Collectors.toList());
        final Map<String, ETTreeDefinition> map = Arrays.stream(ETTreeDefinition.values()).collect(Collectors.toMap(o -> o.name().toLowerCase(), o -> o));
        models.forEach(model -> {
            final String species = model.func_177518_c().split("=")[1];
            final ETTreeDefinition treeSpecies = map.get(species);
            final int primaryColor = treeSpecies.getLeafColor().getRGB();
            final int secondaryColor = treeSpecies.getWoodColor().getRGB();
            final IBakedModel bakedModel = (IBakedModel)e.getModelRegistry().func_82594_a((Object)model);
            if (bakedModel != null) {
                e.getModelRegistry().func_82595_a((Object)model, (Object)new DoublePassBakedModel(bakedModel, primaryColor, secondaryColor));
            }
        });
    }
    
    static {
        ModuleWood.logs = new ArrayList<BlockETLog>();
        ModuleWood.logsFireproof = new ArrayList<BlockETLog>();
        ModuleWood.planks = new ArrayList<BlockETPlank>();
        ModuleWood.planksFireproof = new ArrayList<BlockETPlank>();
        ModuleWood.slabs = new ArrayList<BlockETSlab>();
        ModuleWood.slabsDouble = new ArrayList<BlockETSlab>();
        ModuleWood.slabsFireproof = new ArrayList<BlockETSlab>();
        ModuleWood.slabsDoubleFireproof = new ArrayList<BlockETSlab>();
        ModuleWood.stairs = new ArrayList<BlockForestryStairs<EnumETLog>>();
        ModuleWood.stairsFireproof = new ArrayList<BlockForestryStairs<EnumETLog>>();
        ModuleWood.fences = new ArrayList<BlockETFence>();
        ModuleWood.fencesFireproof = new ArrayList<BlockETFence>();
        ModuleWood.fenceGates = new ArrayList<BlockForestryFenceGate<EnumETLog>>();
        ModuleWood.fenceGatesFireproof = new ArrayList<BlockForestryFenceGate<EnumETLog>>();
        ModuleWood.doors = new ArrayList<BlockETDoor>();
        ModuleWood.leavesDecorative = new ArrayList<BlockETDecorativeLeaves>();
        ModuleWood.speciesToLeavesDecorative = new HashMap<String, ItemStack>();
        ModuleWood.leavesDefault = new ArrayList<BlockETDefaultLeaves>();
        ModuleWood.leavesDefaultFruit = new ArrayList<BlockETDefaultLeavesFruit>();
    }
}
