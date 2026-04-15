// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory;

import forestry.api.fuels.GeneratorFuel;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.List;
import java.util.Arrays;
import forestry.core.config.LocalizedConfiguration;
import forestry.apiculture.items.ItemRegistryApiculture;
import forestry.core.items.ItemElectronTube;
import forestry.core.items.ItemRegistryFluids;
import forestry.core.blocks.BlockRegistryCore;
import forestry.storage.ModuleCrates;
import forestry.core.circuits.ItemCircuitBoard;
import forestry.api.circuits.ICircuit;
import forestry.core.circuits.EnumCircuitBoardType;
import forestry.core.blocks.BlockBogEarth;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockPlanks;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.Block;
import forestry.apiculture.ModuleApiculture;
import forestry.modules.ModuleHelper;
import net.minecraft.init.Blocks;
import forestry.core.items.EnumElectronTube;
import forestry.core.ModuleFluids;
import forestry.core.circuits.Circuits;
import forestry.factory.circuits.CircuitSpeedUpgrade;
import java.util.Set;
import forestry.api.circuits.ICircuitLayout;
import net.minecraftforge.fluids.Fluid;
import forestry.core.items.ItemRegistryCore;
import forestry.api.circuits.ChipsetManager;
import forestry.api.circuits.ICircuitSocketType;
import forestry.core.circuits.CircuitLayout;
import forestry.api.circuits.CircuitSocketType;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.api.fuels.EngineBronzeFuel;
import forestry.core.fluids.Fluids;
import forestry.api.fuels.EngineCopperFuel;
import net.minecraft.init.Items;
import forestry.api.core.ForestryAPI;
import forestry.core.ModuleCore;
import forestry.factory.network.PacketRegistryFactory;
import forestry.core.network.IPacketRegistry;
import forestry.core.utils.datastructures.FluidMap;
import forestry.api.fuels.RainSubstrate;
import forestry.api.fuels.MoistenerFuel;
import forestry.api.fuels.FuelManager;
import forestry.api.fuels.FermenterFuel;
import net.minecraft.item.ItemStack;
import forestry.core.utils.datastructures.DummyMap;
import forestry.core.utils.datastructures.ItemStackMap;
import forestry.factory.recipes.StillRecipeManager;
import forestry.factory.recipes.SqueezerRecipeManager;
import forestry.factory.recipes.MoistenerRecipeManager;
import forestry.factory.recipes.FermenterRecipeManager;
import forestry.factory.recipes.FabricatorSmeltingRecipeManager;
import forestry.factory.recipes.FabricatorRecipeManager;
import forestry.factory.recipes.CentrifugeRecipeManager;
import forestry.api.recipes.RecipeManagers;
import forestry.factory.recipes.CarpenterRecipeManager;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import forestry.factory.blocks.BlockRegistryFactory;
import java.util.Map;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "factory", name = "Factory", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.factory.description", lootTable = "factory")
public class ModuleFactory extends BlankForestryModule
{
    public static final Map<String, Boolean> MACHINE_ENABLED;
    @Nullable
    private static BlockRegistryFactory blocks;
    
    public static BlockRegistryFactory getBlocks() {
        Preconditions.checkNotNull((Object)ModuleFactory.blocks);
        return ModuleFactory.blocks;
    }
    
    @Override
    public void setupAPI() {
        RecipeManagers.carpenterManager = (machineEnabled("carpenter") ? new CarpenterRecipeManager() : new DummyManagers.DummyCarpenterManager());
        RecipeManagers.centrifugeManager = (machineEnabled("centrifuge") ? new CentrifugeRecipeManager() : new DummyManagers.DummyCentrifugeManager());
        RecipeManagers.fabricatorManager = (machineEnabled("fabricator") ? new FabricatorRecipeManager() : new DummyManagers.DummyFabricatorManager());
        RecipeManagers.fabricatorSmeltingManager = (machineEnabled("fabricator") ? new FabricatorSmeltingRecipeManager() : new DummyManagers.DummyFabricatorSmeltingManager());
        RecipeManagers.fermenterManager = (machineEnabled("fermenter") ? new FermenterRecipeManager() : new DummyManagers.DummyFermenterManager());
        RecipeManagers.moistenerManager = (machineEnabled("moistener") ? new MoistenerRecipeManager() : new DummyManagers.DummyMoistenerManager());
        RecipeManagers.squeezerManager = (machineEnabled("squeezer") ? new SqueezerRecipeManager() : new DummyManagers.DummySqueezerManager());
        RecipeManagers.stillManager = (machineEnabled("still") ? new StillRecipeManager() : new DummyManagers.DummyStillManager());
        setupFuelManager();
    }
    
    @Override
    public void disabledSetupAPI() {
        RecipeManagers.carpenterManager = new DummyManagers.DummyCarpenterManager();
        RecipeManagers.centrifugeManager = new DummyManagers.DummyCentrifugeManager();
        RecipeManagers.fabricatorManager = new DummyManagers.DummyFabricatorManager();
        RecipeManagers.fabricatorSmeltingManager = new DummyManagers.DummyFabricatorSmeltingManager();
        RecipeManagers.fermenterManager = new DummyManagers.DummyFermenterManager();
        RecipeManagers.moistenerManager = new DummyManagers.DummyMoistenerManager();
        RecipeManagers.squeezerManager = new DummyManagers.DummySqueezerManager();
        RecipeManagers.stillManager = new DummyManagers.DummyStillManager();
        setupFuelManager();
    }
    
    private static void setupFuelManager() {
        FuelManager.fermenterFuel = (Map<ItemStack, FermenterFuel>)(machineEnabled("fermenter") ? new ItemStackMap() : new DummyMap<ItemStack, FermenterFuel>());
        FuelManager.moistenerResource = (Map<ItemStack, MoistenerFuel>)(machineEnabled("moistener") ? new ItemStackMap() : new DummyMap<ItemStack, MoistenerFuel>());
        FuelManager.rainSubstrate = (Map<ItemStack, RainSubstrate>)(machineEnabled("rainmaker") ? new ItemStackMap() : new DummyMap<ItemStack, RainSubstrate>());
        FuelManager.bronzeEngineFuel = (Map<Fluid, EngineBronzeFuel>)new FluidMap();
        FuelManager.copperEngineFuel = (Map<ItemStack, EngineCopperFuel>)new ItemStackMap();
        FuelManager.generatorFuel = (Map<Fluid, GeneratorFuel>)new FluidMap();
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleFactory.blocks = new BlockRegistryFactory();
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryFactory();
    }
    
    @Override
    public void preInit() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final ItemStack fertilizerCompound = coreItems.fertilizerCompound.getItemStack();
        FuelManager.fermenterFuel.put(fertilizerCompound, new FermenterFuel(fertilizerCompound, ForestryAPI.activeMode.getIntegerSetting("fermenter.value.fertilizer"), ForestryAPI.activeMode.getIntegerSetting("fermenter.cycles.fertilizer")));
        final int cyclesCompost = ForestryAPI.activeMode.getIntegerSetting("fermenter.cycles.compost");
        final int valueCompost = ForestryAPI.activeMode.getIntegerSetting("fermenter.value.compost");
        final ItemStack fertilizerBio = coreItems.compost.getItemStack();
        final ItemStack mulch = coreItems.mulch.getItemStack();
        FuelManager.fermenterFuel.put(fertilizerBio, new FermenterFuel(fertilizerBio, valueCompost, cyclesCompost));
        FuelManager.fermenterFuel.put(mulch, new FermenterFuel(mulch, valueCompost, cyclesCompost));
        final ItemStack wheat = new ItemStack(Items.field_151015_O);
        final ItemStack mouldyWheat = coreItems.mouldyWheat.getItemStack();
        final ItemStack decayingWheat = coreItems.decayingWheat.getItemStack();
        FuelManager.moistenerResource.put(wheat, new MoistenerFuel(wheat, mouldyWheat, 0, 300));
        FuelManager.moistenerResource.put(mouldyWheat, new MoistenerFuel(mouldyWheat, decayingWheat, 1, 600));
        FuelManager.moistenerResource.put(decayingWheat, new MoistenerFuel(decayingWheat, mulch, 2, 900));
        final ItemStack peat = coreItems.peat.getItemStack();
        FuelManager.copperEngineFuel.put(peat, new EngineCopperFuel(peat, 20, 2500));
        final ItemStack bituminousPeat = coreItems.bituminousPeat.getItemStack();
        FuelManager.copperEngineFuel.put(bituminousPeat, new EngineCopperFuel(bituminousPeat, 40, 3000));
        final Fluid biomass = Fluids.BIOMASS.getFluid();
        if (biomass != null) {
            FuelManager.bronzeEngineFuel.put(biomass, new EngineBronzeFuel(biomass, 50, (int)(2500.0f * ForestryAPI.activeMode.getFloatSetting("fuel.biomass.biogas")), 1));
        }
        FuelManager.bronzeEngineFuel.put(FluidRegistry.WATER, new EngineBronzeFuel(FluidRegistry.WATER, 10, 1000, 3));
        final Fluid milk = Fluids.MILK.getFluid();
        if (milk != null) {
            FuelManager.bronzeEngineFuel.put(milk, new EngineBronzeFuel(milk, 10, 10000, 3));
        }
        final Fluid seedOil = Fluids.SEED_OIL.getFluid();
        if (seedOil != null) {
            FuelManager.bronzeEngineFuel.put(seedOil, new EngineBronzeFuel(seedOil, 30, 2500, 1));
        }
        final Fluid honey = Fluids.FOR_HONEY.getFluid();
        if (honey != null) {
            FuelManager.bronzeEngineFuel.put(honey, new EngineBronzeFuel(honey, 20, 2500, 1));
        }
        final Fluid juice = Fluids.JUICE.getFluid();
        if (juice != null) {
            FuelManager.bronzeEngineFuel.put(juice, new EngineBronzeFuel(juice, 10, 2500, 1));
        }
        final ItemStack iodineCharge = coreItems.iodineCharge.getItemStack();
        final ItemStack dissipationCharge = coreItems.craftingMaterial.getDissipationCharge();
        FuelManager.rainSubstrate.put(iodineCharge, new RainSubstrate(iodineCharge, 10000, 0.01f));
        FuelManager.rainSubstrate.put(dissipationCharge, new RainSubstrate(dissipationCharge, 0.075f));
        final ICircuitLayout layoutMachineUpgrade = new CircuitLayout("machine.upgrade", CircuitSocketType.MACHINE);
        ChipsetManager.circuitRegistry.registerLayout(layoutMachineUpgrade);
    }
    
    @Override
    public void addLootPoolNames(final Set<String> lootPoolNames) {
        lootPoolNames.add("forestry_factory_items");
    }
    
    @Override
    public void registerTriggers() {
    }
    
    @Override
    public void doInit() {
        final BlockRegistryFactory blocks = getBlocks();
        blocks.bottler.init();
        blocks.carpenter.init();
        blocks.centrifuge.init();
        blocks.fermenter.init();
        blocks.moistener.init();
        blocks.squeezer.init();
        blocks.still.init();
        blocks.rainmaker.init();
        blocks.fabricator.init();
        blocks.raintank.init();
        Circuits.machineSpeedUpgrade1 = new CircuitSpeedUpgrade("machine.speed.boost.1", 0.125, 0.05f);
        Circuits.machineSpeedUpgrade2 = new CircuitSpeedUpgrade("machine.speed.boost.2", 0.25, 0.1f);
        Circuits.machineEfficiencyUpgrade1 = new CircuitSpeedUpgrade("machine.efficiency.1", 0.0, -0.1f);
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final BlockRegistryCore coreBlocks = ModuleCore.getBlocks();
        final ItemRegistryFluids fluidItems = ModuleFluids.getItems();
        final BlockRegistryFactory blocks = getBlocks();
        final ItemElectronTube electronTube = coreItems.tubes;
        final FluidStack liquidGlass = Fluids.GLASS.getFluid(500);
        if (liquidGlass != null) {
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.COPPER, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "ingotCopper" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.TIN, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "ingotTin" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.BRONZE, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "ingotBronze" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.IRON, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "ingotIron" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.GOLD, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "ingotGold" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.DIAMOND, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "gemDiamond" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.OBSIDIAN, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', Blocks.field_150343_Z });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.BLAZE, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', Items.field_151065_br });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.EMERALD, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "gemEmerald" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.APATITE, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "gemApatite" });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.LAPIS, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', new ItemStack(Items.field_151100_aR, 1, 4) });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.ENDER, 4), new Object[] { " X ", "#X#", "XXX", '#', new ItemStack(Items.field_151061_bv, 1, 0), 'X', new ItemStack(Blocks.field_150377_bs, 1, 0) });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, electronTube.get(EnumElectronTube.ORCHID, 4), new Object[] { " X ", "#X#", "XXX", '#', new ItemStack(Items.field_151107_aW, 1, 0), 'X', new ItemStack(Blocks.field_150450_ax, 1, 0) });
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, coreItems.flexibleCasing.getItemStack(), new Object[] { "#E#", "B B", "#E#", '#', "ingotBronze", 'B', "slimeball", 'E', "gemEmerald" });
        }
        final String[] dyes = { "dyeBlack", "dyeRed", "dyeGreen", "dyeBrown", "dyeBlue", "dyePurple", "dyeCyan", "dyeLightGray", "dyeGray", "dyePink", "dyeLime", "dyeYellow", "dyeLightBlue", "dyeMagenta", "dyeOrange", "dyeWhite" };
        final FluidStack liquidGlassBucket = Fluids.GLASS.getFluid(1000);
        final FluidStack liquidGlassX4 = Fluids.GLASS.getFluid(4000);
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
            if (liquidGlassBucket != null && liquidGlassX4 != null) {
                for (int i = 0; i < 16; ++i) {
                    RecipeManagers.fabricatorManager.addRecipe(beeItems.waxCast.getWildcard(), liquidGlassBucket, new ItemStack((Block)Blocks.field_150399_cn, 4, 15 - i), new Object[] { "#", "X", '#', dyes[i], 'X', beeItems.propolis.getWildcard() });
                }
                RecipeManagers.fabricatorManager.addRecipe(beeItems.waxCast.getWildcard(), liquidGlassX4, new ItemStack(Blocks.field_150359_w, 1, 0), new Object[] { "X", 'X', beeItems.propolis.getWildcard() });
            }
        }
        final int appleMulchAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.mulch.apple");
        final int appleJuiceAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple");
        final FluidStack appleJuice = Fluids.JUICE.getFluid(appleJuiceAmount);
        if (appleJuice != null) {
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(Items.field_151034_e), appleJuice, coreItems.mulch.getItemStack(), appleMulchAmount);
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(Items.field_151172_bF), appleJuice, coreItems.mulch.getItemStack(), appleMulchAmount);
        }
        final int seedOilAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        final FluidStack seedOil = Fluids.SEED_OIL.getFluid(seedOilAmount);
        if (seedOil != null) {
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(Items.field_151014_N), seedOil);
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(Items.field_151080_bb), seedOil);
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(Items.field_151081_bc), seedOil);
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(Items.field_185163_cU), seedOil);
        }
        RecipeManagers.squeezerManager.addRecipe(10, new ItemStack((Block)Blocks.field_150434_aF), new FluidStack(FluidRegistry.WATER, 500));
        final NonNullList<ItemStack> lavaRecipeResources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        lavaRecipeResources.add((Object)coreItems.phosphor.getItemStack(2));
        lavaRecipeResources.add((Object)new ItemStack(Blocks.field_150347_e));
        RecipeManagers.squeezerManager.addRecipe(10, lavaRecipeResources, new FluidStack(FluidRegistry.LAVA, 1600));
        final NonNullList<ItemStack> iceRecipeResources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        iceRecipeResources.add((Object)new ItemStack(Items.field_151126_ay));
        iceRecipeResources.add((Object)coreItems.craftingMaterial.getIceShard(4));
        final FluidStack liquidIce = Fluids.ICE.getFluid(4000);
        if (liquidIce != null) {
            RecipeManagers.squeezerManager.addRecipe(10, iceRecipeResources, liquidIce);
        }
        final FluidStack biomass = Fluids.BIOMASS.getFluid(10);
        final FluidStack ethanol = Fluids.BIO_ETHANOL.getFluid(3);
        if (biomass != null && ethanol != null) {
            RecipeManagers.stillManager.addRecipe(100, biomass, ethanol);
        }
        RecipeManagers.moistenerManager.addRecipe(new ItemStack(Items.field_151014_N), new ItemStack((Block)Blocks.field_150391_bh), 5000);
        RecipeManagers.moistenerManager.addRecipe(new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150341_Y), 20000);
        RecipeManagers.moistenerManager.addRecipe(new ItemStack(Blocks.field_150417_aV), new ItemStack(Blocks.field_150417_aV, 1, 1), 20000);
        RecipeManagers.moistenerManager.addRecipe(new ItemStack((Block)Blocks.field_150362_t, 1, BlockPlanks.EnumType.SPRUCE.ordinal()), new ItemStack(Blocks.field_150346_d, 1, BlockDirt.DirtType.PODZOL.ordinal()), 5000);
        RecipeUtil.addFermenterRecipes("treeSapling", ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.sapling"), Fluids.BIOMASS);
        RecipeUtil.addFermenterRecipes("blockCactus", ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.cactus"), Fluids.BIOMASS);
        RecipeUtil.addFermenterRecipes("cropWheat", ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.wheat"), Fluids.BIOMASS);
        RecipeUtil.addFermenterRecipes("cropPotato", 2 * ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.wheat"), Fluids.BIOMASS);
        RecipeUtil.addFermenterRecipes("sugarcane", ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.cane"), Fluids.BIOMASS);
        RecipeUtil.addFermenterRecipes(new ItemStack((Block)Blocks.field_150338_P), ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.mushroom"), Fluids.BIOMASS);
        RecipeUtil.addFermenterRecipes(new ItemStack((Block)Blocks.field_150337_Q), ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.mushroom"), Fluids.BIOMASS);
        final FluidStack liquidGlass2 = Fluids.GLASS.getFluid(375);
        if (liquidGlass2 != null && liquidGlassBucket != null && liquidGlassX4 != null) {
            RecipeManagers.fabricatorSmeltingManager.addSmelting(new ItemStack(Blocks.field_150359_w), liquidGlassBucket, 1000);
            RecipeManagers.fabricatorSmeltingManager.addSmelting(new ItemStack(Blocks.field_150410_aZ), liquidGlass2, 1000);
            RecipeManagers.fabricatorSmeltingManager.addSmelting(new ItemStack((Block)Blocks.field_150354_m), liquidGlassBucket, 3000);
            RecipeManagers.fabricatorSmeltingManager.addSmelting(new ItemStack((Block)Blocks.field_150354_m, 1, 1), liquidGlassBucket, 3000);
            RecipeManagers.fabricatorSmeltingManager.addSmelting(new ItemStack(Blocks.field_150322_A), liquidGlassX4, 4800);
            RecipeManagers.fabricatorSmeltingManager.addSmelting(new ItemStack(Blocks.field_150322_A, 1, 1), liquidGlassX4, 4800);
            RecipeManagers.fabricatorSmeltingManager.addSmelting(new ItemStack(Blocks.field_150322_A, 1, 2), liquidGlassX4, 4800);
        }
        RecipeManagers.carpenterManager.addRecipe(50, Fluids.SEED_OIL.getFluid(250), ItemStack.field_190927_a, coreItems.impregnatedCasing.getItemStack(), "###", "# #", "###", '#', "logWood");
        RecipeManagers.carpenterManager.addRecipe(50, Fluids.SEED_OIL.getFluid(500), ItemStack.field_190927_a, new ItemStack((Block)coreBlocks.escritoire), "#  ", "###", "# #", '#', "plankWood");
        RecipeManagers.carpenterManager.addRecipe(10, Fluids.SEED_OIL.getFluid(100), ItemStack.field_190927_a, coreItems.stickImpregnated.getItemStack(2), "#", "#", '#', "logWood");
        RecipeManagers.carpenterManager.addRecipe(5, new FluidStack(FluidRegistry.WATER, 250), ItemStack.field_190927_a, coreItems.woodPulp.getItemStack(4), "#", '#', "logWood");
        RecipeManagers.carpenterManager.addRecipe(5, new FluidStack(FluidRegistry.WATER, 250), ItemStack.field_190927_a, new ItemStack(Items.field_151121_aF, 1), "#", "#", '#', "pulpWood");
        RecipeManagers.carpenterManager.addRecipe(5, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, new ItemStack((Block)coreBlocks.humus, 9), "###", "#X#", "###", '#', Blocks.field_150346_d, 'X', coreItems.mulch);
        RecipeManagers.carpenterManager.addRecipe(5, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, coreBlocks.bogEarth.get(BlockBogEarth.SoilType.BOG_EARTH, 8), "#X#", "XYX", "#X#", '#', Blocks.field_150346_d, 'X', "sand", 'Y', coreItems.mulch);
        RecipeManagers.carpenterManager.addRecipe(75, new FluidStack(FluidRegistry.WATER, 5000), ItemStack.field_190927_a, coreItems.hardenedCasing.getItemStack(), "# #", " Y ", "# #", '#', "gemDiamond", 'Y', coreItems.sturdyCasing);
        final ItemStack basicCircuitboard = ItemCircuitBoard.createCircuitboard(EnumCircuitBoardType.BASIC, null, new ICircuit[0]);
        final ItemStack enhancedCircuitboard = ItemCircuitBoard.createCircuitboard(EnumCircuitBoardType.ENHANCED, null, new ICircuit[0]);
        final ItemStack refinedCircuitboard = ItemCircuitBoard.createCircuitboard(EnumCircuitBoardType.REFINED, null, new ICircuit[0]);
        final ItemStack intricateCircuitboard = ItemCircuitBoard.createCircuitboard(EnumCircuitBoardType.INTRICATE, null, new ICircuit[0]);
        RecipeManagers.carpenterManager.addRecipe(20, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, basicCircuitboard, "R R", "R#R", "R R", '#', "ingotTin", 'R', "dustRedstone");
        RecipeManagers.carpenterManager.addRecipe(40, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, enhancedCircuitboard, "R#R", "R#R", "R#R", '#', "ingotBronze", 'R', "dustRedstone");
        RecipeManagers.carpenterManager.addRecipe(80, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, refinedCircuitboard, "R#R", "R#R", "R#R", '#', "ingotIron", 'R', "dustRedstone");
        RecipeManagers.carpenterManager.addRecipe(80, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, intricateCircuitboard, "R#R", "R#R", "R#R", '#', "ingotGold", 'R', "dustRedstone");
        RecipeManagers.carpenterManager.addRecipe(40, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, coreItems.solderingIron.getItemStack(), " # ", "# #", "  B", '#', "ingotIron", 'B', "ingotBronze");
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems2 = ModuleApiculture.getItems();
            RecipeManagers.carpenterManager.addRecipe(5, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, coreItems.iodineCharge.getItemStack(), "Z#Z", "#Y#", "X#X", '#', beeItems2.pollenCluster.getWildcard(), 'X', Items.field_151016_H, 'Y', fluidItems.canEmpty, 'Z', beeItems2.honeyDrop);
            RecipeManagers.carpenterManager.addRecipe(5, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, coreItems.craftingMaterial.getDissipationCharge(), "Z#Z", "#Y#", "X#X", '#', beeItems2.royalJelly, 'X', Items.field_151016_H, 'Y', fluidItems.canEmpty, 'Z', beeItems2.honeydew);
        }
        RecipeManagers.carpenterManager.addRecipe(100, ItemStack.field_190927_a, new ItemStack(Items.field_151079_bi, 1), " # ", "###", " # ", '#', coreItems.craftingMaterial.getPulsatingMesh());
        RecipeManagers.carpenterManager.addRecipe(10, new FluidStack(FluidRegistry.WATER, 500), ItemStack.field_190927_a, coreItems.craftingMaterial.getWovenSilk(), "###", "###", "###", '#', coreItems.craftingMaterial.getSilkWisp());
        RecipeManagers.carpenterManager.addRecipe(5, new FluidStack(FluidRegistry.WATER, 1000), ItemStack.field_190927_a, coreItems.carton.getItemStack(2), " # ", "# #", " # ", '#', "pulpWood");
        RecipeManagers.carpenterManager.addRecipe(20, null, coreItems.carton.getItemStack(), coreItems.kitPickaxe.getItemStack(), "###", " X ", " X ", '#', "ingotBronze", 'X', "stickWood");
        RecipeManagers.carpenterManager.addRecipe(20, null, coreItems.carton.getItemStack(), coreItems.kitShovel.getItemStack(), " # ", " X ", " X ", '#', "ingotBronze", 'X', "stickWood");
        ItemStack ingotBronze = coreItems.ingotBronze.func_77946_l();
        ingotBronze.func_190920_e(2);
        RecipeManagers.carpenterManager.addRecipe(ItemStack.field_190927_a, ingotBronze, "#", '#', coreItems.brokenBronzePickaxe);
        ingotBronze = ingotBronze.func_77946_l();
        ingotBronze.func_190920_e(1);
        RecipeManagers.carpenterManager.addRecipe(ItemStack.field_190927_a, ingotBronze, "#", '#', coreItems.brokenBronzeShovel);
        if (ModuleHelper.isEnabled("crates")) {
            ModuleCrates.createCrateRecipes();
        }
        final ICircuitLayout layout = ChipsetManager.circuitRegistry.getLayout("forestry.machine.upgrade");
        if (layout != null) {
            ChipsetManager.solderManager.addRecipe(layout, coreItems.tubes.get(EnumElectronTube.EMERALD, 1), Circuits.machineSpeedUpgrade1);
            ChipsetManager.solderManager.addRecipe(layout, coreItems.tubes.get(EnumElectronTube.BLAZE, 1), Circuits.machineSpeedUpgrade2);
            ChipsetManager.solderManager.addRecipe(layout, coreItems.tubes.get(EnumElectronTube.GOLD, 1), Circuits.machineEfficiencyUpgrade1);
        }
        if (machineEnabled("bottler")) {
            RecipeUtil.addRecipe("bottler", blocks.bottler, "X#X", "#Y#", "X#X", '#', "blockGlass", 'X', fluidItems.canEmpty, 'Y', coreItems.sturdyCasing);
        }
        if (machineEnabled("carpenter")) {
            RecipeUtil.addRecipe("carpenter", blocks.carpenter, "X#X", "XYX", "X#X", '#', "blockGlass", 'X', "ingotBronze", 'Y', coreItems.sturdyCasing);
        }
        if (machineEnabled("centrifuge")) {
            RecipeUtil.addRecipe("centrifuge", blocks.centrifuge, "X#X", "XYX", "X#X", '#', "blockGlass", 'X', "ingotCopper", 'Y', coreItems.sturdyCasing);
        }
        if (machineEnabled("fermenter")) {
            RecipeUtil.addRecipe("fermenter", blocks.fermenter, "X#X", "#Y#", "X#X", '#', "blockGlass", 'X', "gearBronze", 'Y', coreItems.sturdyCasing);
        }
        if (machineEnabled("moistener")) {
            RecipeUtil.addRecipe("moistener", blocks.moistener, "X#X", "#Y#", "X#X", '#', "blockGlass", 'X', "gearCopper", 'Y', coreItems.sturdyCasing);
        }
        if (machineEnabled("squeezer")) {
            RecipeUtil.addRecipe("squeezer", blocks.squeezer, "X#X", "XYX", "X#X", '#', "blockGlass", 'X', "ingotTin", 'Y', coreItems.sturdyCasing);
        }
        if (machineEnabled("still")) {
            RecipeUtil.addRecipe("still", blocks.still, "X#X", "#Y#", "X#X", '#', "blockGlass", 'X', "dustRedstone", 'Y', coreItems.sturdyCasing);
        }
        if (machineEnabled("rainmaker")) {
            RecipeUtil.addRecipe("rainmaker", blocks.rainmaker, "X#X", "#Y#", "X#X", '#', "blockGlass", 'X', "gearTin", 'Y', coreItems.hardenedCasing);
        }
        if (machineEnabled("fabricator")) {
            RecipeUtil.addRecipe("fabricator", blocks.fabricator, "X#X", "#Y#", "XZX", '#', "blockGlass", 'X', "ingotGold", 'Y', coreItems.sturdyCasing, 'Z', "chestWood");
        }
        if (machineEnabled("raintank")) {
            RecipeUtil.addRecipe("raintank", blocks.raintank, "X#X", "XYX", "X#X", '#', "blockGlass", 'X', "ingotIron", 'Y', coreItems.sturdyCasing);
        }
    }
    
    public static void loadMachineConfig(final LocalizedConfiguration config) {
        final List<String> enabled = Arrays.asList(config.getStringListLocalized("machines", "enabled", MachineUIDs.ALL.toArray(new String[0]), MachineUIDs.ALL.toArray(new String[0])));
        for (final String machineID : MachineUIDs.ALL) {
            ModuleFactory.MACHINE_ENABLED.put(machineID, enabled.contains(machineID));
        }
    }
    
    public static boolean machineEnabled(final String machineName) {
        final Boolean ret = ModuleFactory.MACHINE_ENABLED.get(machineName);
        return ret != null && ret;
    }
    
    static {
        MACHINE_ENABLED = Maps.newHashMap();
    }
}
