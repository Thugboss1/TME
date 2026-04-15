// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.TextureStitchEvent;
import java.util.List;
import forestry.api.arboriculture.IFruitProvider;
import java.util.Iterator;
import forestry.api.arboriculture.ITreeRoot;
import java.util.Collection;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import forestry.api.arboriculture.ITree;
import forestry.api.arboriculture.TreeManager;
import forestry.core.recipes.RecipeUtil;
import forestry.core.items.EnumElectronTube;
import net.minecraft.nbt.NBTTagCompound;
import forestry.farming.models.EnumFarmBlockTexture;
import forestry.farming.blocks.EnumFarmBlockType;
import forestry.core.blocks.BlockRegistryCore;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.BlockOldLog;
import forestry.core.blocks.BlockBogEarth;
import net.minecraft.block.BlockDirt;
import forestry.core.circuits.Circuits;
import forestry.farming.circuits.CircuitFarmLogic;
import forestry.farming.logic.FarmLogicEnder;
import forestry.farming.logic.FarmLogicCocoa;
import forestry.farming.logic.FarmLogicGourd;
import forestry.farming.logic.FarmLogicOrchard;
import forestry.farming.logic.FarmLogicReeds;
import forestry.farming.logic.FarmLogicInfernal;
import forestry.farming.logic.FarmLogicPeat;
import forestry.farming.logic.FarmLogicSucculent;
import forestry.farming.logic.FarmLogicMushroom;
import forestry.farming.logic.FarmLogicCrops;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.IFarmProperties;
import java.util.function.BiFunction;
import forestry.farming.logic.FarmLogicArboreal;
import forestry.farming.tiles.TileFarmControl;
import forestry.farming.tiles.TileFarmValve;
import forestry.farming.tiles.TileFarmHatch;
import forestry.farming.tiles.TileFarmGearbox;
import net.minecraft.tileentity.TileEntity;
import forestry.core.tiles.TileUtil;
import forestry.farming.tiles.TileFarmPlain;
import forestry.core.config.LocalizedConfiguration;
import java.io.File;
import forestry.Forestry;
import forestry.farming.triggers.FarmingTriggers;
import forestry.api.circuits.ICircuitLayout;
import net.minecraft.block.state.IBlockState;
import forestry.api.farming.IFarmRegistry;
import forestry.core.items.ItemRegistryCore;
import forestry.api.circuits.ChipsetManager;
import forestry.api.circuits.ICircuitSocketType;
import forestry.core.circuits.CircuitLayout;
import forestry.api.circuits.CircuitSocketType;
import net.minecraft.item.Item;
import forestry.farming.logic.farmables.FarmableChorus;
import forestry.farming.logic.farmables.FarmableStacked;
import net.minecraft.block.BlockNetherWart;
import forestry.farming.logic.farmables.FarmableGourd;
import forestry.farming.logic.farmables.FarmableVanillaMushroom;
import net.minecraft.block.Block;
import forestry.farming.blocks.BlockMushroom;
import net.minecraft.block.BlockBeetroot;
import net.minecraft.block.properties.IProperty;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import net.minecraft.block.BlockCrops;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import forestry.farming.logic.farmables.FarmableGE;
import forestry.modules.ModuleHelper;
import forestry.farming.logic.farmables.FarmableVanillaSapling;
import forestry.api.farming.IFarmable;
import net.minecraftforge.common.MinecraftForge;
import forestry.core.ModuleCore;
import forestry.api.core.ForestryAPI;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.farming.blocks.BlockRegistryFarming;
import net.minecraftforge.fml.common.SidedProxy;
import forestry.farming.proxy.ProxyFarming;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "farming", name = "Farming", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.farming.description")
public class ModuleFarming extends BlankForestryModule
{
    @SidedProxy(clientSide = "forestry.farming.proxy.ProxyFarmingClient", serverSide = "forestry.farming.proxy.ProxyFarming")
    public static ProxyFarming proxy;
    @Nullable
    private static BlockRegistryFarming blocks;
    
    public static BlockRegistryFarming getBlocks() {
        Preconditions.checkNotNull((Object)ModuleFarming.blocks);
        return ModuleFarming.blocks;
    }
    
    @Override
    public void setupAPI() {
        ForestryAPI.farmRegistry = FarmRegistry.getInstance();
    }
    
    @Override
    public void disabledSetupAPI() {
        ForestryAPI.farmRegistry = new DummyFarmRegistry();
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleFarming.blocks = new BlockRegistryFarming();
    }
    
    @Override
    public void preInit() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final BlockRegistryFarming blocks = getBlocks();
        MinecraftForge.EVENT_BUS.register((Object)this);
        final IFarmRegistry registry = ForestryAPI.farmRegistry;
        registry.registerFarmables("farmArboreal", new FarmableVanillaSapling());
        if (ModuleHelper.isEnabled("arboriculture")) {
            registry.registerFarmables("farmArboreal", new FarmableGE());
        }
        registry.registerFarmables("farmCrops", new FarmableAgingCrop(new ItemStack(Items.field_151014_N), Blocks.field_150464_aj, new ItemStack(Items.field_151015_O), (IProperty<Integer>)BlockCrops.field_176488_a, 7, 0), new FarmableAgingCrop(new ItemStack(Items.field_151174_bG), Blocks.field_150469_bN, new ItemStack(Items.field_151174_bG), (IProperty<Integer>)BlockCrops.field_176488_a, 7, 0), new FarmableAgingCrop(new ItemStack(Items.field_151172_bF), Blocks.field_150459_bM, new ItemStack(Items.field_151172_bF), (IProperty<Integer>)BlockCrops.field_176488_a, 7, 0), new FarmableAgingCrop(new ItemStack(Items.field_185163_cU), Blocks.field_185773_cZ, new ItemStack(Items.field_185164_cV), (IProperty<Integer>)BlockBeetroot.field_185531_a, 3, 0));
        final IBlockState plantedBrownMushroom = blocks.mushroom.func_176223_P().func_177226_a((IProperty)BlockMushroom.VARIANT, (Comparable)BlockMushroom.MushroomType.BROWN);
        registry.registerFarmables("farmShroom", new FarmableVanillaMushroom(new ItemStack((Block)Blocks.field_150338_P), plantedBrownMushroom, Blocks.field_150420_aW));
        final IBlockState plantedRedMushroom = blocks.mushroom.func_176223_P().func_177226_a((IProperty)BlockMushroom.VARIANT, (Comparable)BlockMushroom.MushroomType.RED);
        registry.registerFarmables("farmShroom", new FarmableVanillaMushroom(new ItemStack((Block)Blocks.field_150337_Q), plantedRedMushroom, Blocks.field_150419_aX));
        registry.registerFarmables("farmGourd", new FarmableGourd(new ItemStack(Items.field_151080_bb), Blocks.field_150393_bb, Blocks.field_150423_aK));
        registry.registerFarmables("farmGourd", new FarmableGourd(new ItemStack(Items.field_151081_bc), Blocks.field_150394_bc, Blocks.field_150440_ba));
        registry.registerFarmables("farmInfernal", new FarmableAgingCrop(new ItemStack(Items.field_151075_bm), Blocks.field_150388_bm, (IProperty<Integer>)BlockNetherWart.field_176486_a, 3));
        registry.registerFarmables("farmPoales", new FarmableStacked(new ItemStack(Items.field_151120_aE), (Block)Blocks.field_150436_aH, 3));
        registry.registerFarmables("farmSucculentes", new FarmableStacked(new ItemStack((Block)Blocks.field_150434_aF), (Block)Blocks.field_150434_aF, 3));
        registry.registerFarmables("farmEnder", FarmableChorus.INSTANCE);
        registry.registerFertilizer(new ItemStack((Item)coreItems.fertilizerCompound, 1, 32767), 500);
        ModuleFarming.proxy.initializeModels();
        final ICircuitLayout layoutManaged = new CircuitLayout("farms.managed", CircuitSocketType.FARM);
        ChipsetManager.circuitRegistry.registerLayout(layoutManaged);
        final ICircuitLayout layoutManual = new CircuitLayout("farms.manual", CircuitSocketType.FARM);
        ChipsetManager.circuitRegistry.registerLayout(layoutManual);
    }
    
    @Override
    public void registerTriggers() {
        FarmingTriggers.initialize();
    }
    
    @Override
    public void doInit() {
        final File configFile = new File(Forestry.instance.getConfigFolder(), "farm.cfg");
        final LocalizedConfiguration config = new LocalizedConfiguration(configFile, "1.0.0");
        FarmRegistry.getInstance().loadConfig(config);
        config.save();
        TileUtil.registerTile(TileFarmPlain.class, "farm");
        TileUtil.registerTile(TileFarmGearbox.class, "farm_gearbox");
        TileUtil.registerTile(TileFarmHatch.class, "farm_hatch");
        TileUtil.registerTile(TileFarmValve.class, "farm_valve");
        TileUtil.registerTile(TileFarmControl.class, "farm_control");
        final IFarmRegistry registry = FarmRegistry.getInstance();
        final BlockRegistryCore coreBlocks = ModuleCore.getBlocks();
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final IFarmProperties arborealFarm = registry.registerLogic("farmArboreal", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicArboreal::new, new String[0]);
        final IFarmProperties cropsFarm = registry.registerLogic("farmCrops", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicCrops::new, new String[0]);
        final IFarmProperties mushroomFarm = registry.registerLogic("farmShroom", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicMushroom::new, new String[0]);
        final IFarmProperties succulentFarm = registry.registerLogic("farmSucculentes", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicSucculent::new, new String[0]);
        final IFarmProperties peatFarm = registry.registerLogic("farmPeat", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicPeat::new, new String[0]);
        final IFarmProperties infernalFarm = registry.registerLogic("farmInfernal", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicInfernal::new, new String[0]);
        final IFarmProperties poalesFarm = registry.registerLogic("farmPoales", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicReeds::new, new String[0]);
        final IFarmProperties orchardFarm = registry.registerLogic("farmOrchard", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicOrchard::new, new String[0]);
        final IFarmProperties gourdFarm = registry.registerLogic("farmGourd", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicGourd::new, new String[0]);
        final IFarmProperties cocoaFarm = registry.registerLogic("farmCocoa", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicCocoa::new, new String[0]);
        final IFarmProperties enderFarm = registry.registerLogic("farmEnder", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicEnder::new, new String[0]);
        Circuits.farmArborealManaged = new CircuitFarmLogic("managedArboreal", arborealFarm, false);
        Circuits.farmArborealManual = new CircuitFarmLogic("manualArboreal", arborealFarm, true);
        arborealFarm.registerSoil(new ItemStack(Blocks.field_150346_d), coreBlocks.humus.func_176223_P());
        arborealFarm.registerSoil(new ItemStack((Block)coreBlocks.humus), coreBlocks.humus.func_176223_P());
        arborealFarm.addProducts(new ItemStack((Block)Blocks.field_150354_m));
        Circuits.farmShroomManaged = new CircuitFarmLogic("managedShroom", mushroomFarm, false);
        Circuits.farmShroomManual = new CircuitFarmLogic("manualShroom", mushroomFarm, true);
        mushroomFarm.registerSoil(new ItemStack((Block)Blocks.field_150391_bh), Blocks.field_150391_bh.func_176223_P());
        mushroomFarm.registerSoil(new ItemStack(Blocks.field_150346_d, 1, 2), Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.PODZOL), true);
        Circuits.farmPeatManaged = new CircuitFarmLogic("managedPeat", peatFarm, false);
        Circuits.farmPeatManual = new CircuitFarmLogic("manualPeat", peatFarm, true);
        peatFarm.registerSoil(coreBlocks.bogEarth.get(BlockBogEarth.SoilType.BOG_EARTH, 1), coreBlocks.bogEarth.func_176223_P());
        peatFarm.addProducts(new ItemStack((Item)coreItems.peat), new ItemStack(Blocks.field_150346_d));
        Circuits.farmCropsManaged = new CircuitFarmLogic("managedCrops", cropsFarm, false);
        Circuits.farmCropsManual = new CircuitFarmLogic("manualCrops", cropsFarm, true);
        cropsFarm.registerSoil(new ItemStack(Blocks.field_150346_d), Blocks.field_150458_ak.func_176223_P());
        cocoaFarm.registerFarmables("farmWheat");
        Circuits.farmInfernalManaged = new CircuitFarmLogic("managedInfernal", infernalFarm, false);
        Circuits.farmInfernalManual = new CircuitFarmLogic("manualInfernal", infernalFarm, true);
        infernalFarm.registerSoil(new ItemStack(Blocks.field_150425_aM), Blocks.field_150425_aM.func_176223_P());
        Circuits.farmOrchardManaged = new CircuitFarmLogic("managedOrchard", orchardFarm, false);
        Circuits.farmOrchardManual = new CircuitFarmLogic("manualOrchard", orchardFarm, true);
        Circuits.farmSucculentManaged = new CircuitFarmLogic("managedSucculent", succulentFarm, false);
        Circuits.farmSucculentManual = new CircuitFarmLogic("manualSucculent", succulentFarm, true);
        succulentFarm.registerSoil(new ItemStack((Block)Blocks.field_150354_m), Blocks.field_150354_m.func_176223_P(), true);
        Circuits.farmPoalesManaged = new CircuitFarmLogic("managedPoales", poalesFarm, false);
        Circuits.farmPoalesManual = new CircuitFarmLogic("manualPoales", poalesFarm, true);
        poalesFarm.registerSoil(new ItemStack((Block)Blocks.field_150354_m), Blocks.field_150354_m.func_176223_P(), true);
        poalesFarm.registerSoil(new ItemStack(Blocks.field_150346_d), Blocks.field_150346_d.func_176223_P(), false);
        Circuits.farmGourdManaged = new CircuitFarmLogic("managedGourd", gourdFarm, false);
        Circuits.farmGourdManual = new CircuitFarmLogic("manualGourd", gourdFarm, true);
        Circuits.farmCocoaManaged = new CircuitFarmLogic("managedCocoa", cocoaFarm, false);
        Circuits.farmCocoaManual = new CircuitFarmLogic("manualCocoa", cocoaFarm, true);
        cocoaFarm.registerSoil(new ItemStack(Blocks.field_150364_r, 1, 3), Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)BlockPlanks.EnumType.JUNGLE));
        cocoaFarm.addGermlings(new ItemStack(Items.field_151100_aR, 1, 3));
        cocoaFarm.addProducts(new ItemStack(Items.field_151100_aR, 1, 3));
        Circuits.farmEnderManaged = new CircuitFarmLogic("managedEnder", enderFarm, false);
        Circuits.farmEnderManual = new CircuitFarmLogic("manualEnder", enderFarm, true);
        enderFarm.registerSoil(new ItemStack(Blocks.field_150377_bs), Blocks.field_150377_bs.func_176223_P());
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final BlockRegistryFarming blocks = getBlocks();
        final ItemStack basic = blocks.farm.get(EnumFarmBlockType.PLAIN, 1);
        final ItemStack gearbox = blocks.farm.get(EnumFarmBlockType.GEARBOX, 1);
        final ItemStack hatch = blocks.farm.get(EnumFarmBlockType.HATCH, 1);
        final ItemStack valve = blocks.farm.get(EnumFarmBlockType.VALVE, 1);
        final ItemStack control = blocks.farm.get(EnumFarmBlockType.CONTROL, 1);
        for (final EnumFarmBlockTexture block : EnumFarmBlockTexture.values()) {
            final NBTTagCompound compound = new NBTTagCompound();
            block.saveToCompound(compound);
            basic.func_77982_d(compound);
            gearbox.func_77982_d(compound);
            hatch.func_77982_d(compound);
            valve.func_77982_d(compound);
            control.func_77982_d(compound);
            RecipeUtil.addRecipe("farm_basic_" + block.getUid(), basic, "I#I", "WCW", '#', block.getBase(), 'W', "slabWood", 'C', coreItems.tubes.get(EnumElectronTube.TIN, 1), 'I', "ingotCopper");
            RecipeUtil.addRecipe("farm_gearbox_" + block.getUid(), gearbox, " # ", "TTT", '#', basic, 'T', "gearTin");
            RecipeUtil.addRecipe("farm_hatch_" + block.getUid(), hatch, " # ", "TDT", '#', basic, 'T', "gearTin", 'D', "trapdoorWood");
            RecipeUtil.addRecipe("farm_valve_" + block.getUid(), valve, " # ", "XTX", '#', basic, 'T', "gearTin", 'X', "blockGlass");
            RecipeUtil.addRecipe("farm_control_" + block.getUid(), control, " # ", "XTX", '#', basic, 'T', coreItems.tubes.get(EnumElectronTube.GOLD, 1), 'X', "dustRedstone");
        }
        final ICircuitLayout layoutManaged = ChipsetManager.circuitRegistry.getLayout("forestry.farms.managed");
        final ICircuitLayout layoutManual = ChipsetManager.circuitRegistry.getLayout("forestry.farms.manual");
        ChipsetManager.circuitRegistry.registerDeprecatedCircuitReplacement("managedCereal", Circuits.farmCropsManaged);
        ChipsetManager.circuitRegistry.registerDeprecatedCircuitReplacement("manualCereal", Circuits.farmCropsManual);
        ChipsetManager.circuitRegistry.registerDeprecatedCircuitReplacement("managedVegetable", Circuits.farmCropsManaged);
        ChipsetManager.circuitRegistry.registerDeprecatedCircuitReplacement("manualVegetable", Circuits.farmCropsManual);
        if (layoutManaged == null || layoutManual == null) {
            return;
        }
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.GOLD, 1), Circuits.farmArborealManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.COPPER, 1), Circuits.farmSucculentManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.OBSIDIAN, 1), Circuits.farmPeatManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.BRONZE, 1), Circuits.farmCropsManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.BLAZE, 1), Circuits.farmInfernalManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.TIN, 1), Circuits.farmPoalesManual);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.LAPIS, 1), Circuits.farmGourdManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.APATITE, 1), Circuits.farmShroomManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.DIAMOND, 1), Circuits.farmCocoaManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.EMERALD, 1), Circuits.farmOrchardManaged);
        ChipsetManager.solderManager.addRecipe(layoutManaged, coreItems.tubes.get(EnumElectronTube.ENDER, 1), Circuits.farmEnderManaged);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.GOLD, 1), Circuits.farmArborealManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.COPPER, 1), Circuits.farmSucculentManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.OBSIDIAN, 1), Circuits.farmPeatManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.BRONZE, 1), Circuits.farmCropsManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.TIN, 1), Circuits.farmPoalesManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.LAPIS, 1), Circuits.farmGourdManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.APATITE, 1), Circuits.farmShroomManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.DIAMOND, 1), Circuits.farmCocoaManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.EMERALD, 1), Circuits.farmOrchardManual);
        ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.ENDER, 1), Circuits.farmEnderManual);
    }
    
    @Override
    public void postInit() {
        final IFarmProperties orchardFarm = FarmRegistry.getInstance().getProperties("farmOrchard");
        if (orchardFarm != null && ModuleHelper.isEnabled("arboriculture")) {
            final ITreeRoot treeRoot = TreeManager.treeRoot;
            if (treeRoot != null) {
                for (final ITree tree : treeRoot.getIndividualTemplates()) {
                    final IFruitProvider fruitProvider = tree.getGenome().getFruitProvider();
                    if (fruitProvider != AlleleFruits.fruitNone.getProvider()) {
                        orchardFarm.addGermlings(treeRoot.getMemberStack(tree, EnumGermlingType.SAPLING));
                        orchardFarm.addProducts(fruitProvider.getProducts().keySet());
                        orchardFarm.addProducts(fruitProvider.getSpecialty().keySet());
                    }
                }
            }
        }
    }
    
    @Override
    public void getHiddenItems(final List<ItemStack> hiddenItems) {
        hiddenItems.add(new ItemStack((Block)getBlocks().mushroom, 1, 32767));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void handleTextureRemap(final TextureStitchEvent.Pre event) {
        EnumFarmBlockType.registerSprites();
    }
}
