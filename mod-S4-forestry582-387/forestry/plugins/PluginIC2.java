// 
// Decompiled by Procyon v0.6.0
// 

package forestry.plugins;

import forestry.energy.blocks.BlockRegistryEnergy;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.items.ItemRegistryCore;
import net.minecraft.block.Block;
import forestry.energy.ModuleEnergy;
import forestry.farming.logic.farmables.FarmableBasicIC2Crop;
import net.minecraft.init.Blocks;
import forestry.core.blocks.BlockBogEarth;
import forestry.api.fuels.FuelManager;
import forestry.api.fuels.EngineBronzeFuel;
import net.minecraftforge.fluids.FluidRegistry;
import forestry.farming.logic.farmables.FarmableSapling;
import forestry.api.farming.IFarmable;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import forestry.apiculture.items.EnumPropolis;
import forestry.core.recipes.RecipeUtil;
import forestry.api.core.ForestryAPI;
import forestry.core.items.EnumElectronTube;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import forestry.core.ModuleCore;
import forestry.apiculture.items.ItemRegistryApiculture;
import forestry.energy.circuits.CircuitElectricBoost;
import forestry.energy.circuits.CircuitElectricEfficiency;
import forestry.energy.circuits.CircuitElectricChoke;
import forestry.core.utils.Log;
import net.minecraft.item.Item;
import forestry.apiculture.ModuleApiculture;
import ic2.api.recipe.Recipes;
import forestry.modules.ModuleHelper;
import net.minecraftforge.fml.common.Optional;
import forestry.api.circuits.ICircuitLayout;
import forestry.api.circuits.ChipsetManager;
import forestry.api.circuits.ICircuitSocketType;
import forestry.core.circuits.CircuitLayout;
import forestry.api.circuits.CircuitSocketType;
import forestry.core.circuits.Circuits;
import forestry.farming.circuits.CircuitFarmLogic;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.IFarmProperties;
import java.util.function.BiFunction;
import forestry.farming.logic.FarmLogicRubber;
import forestry.farming.FarmRegistry;
import ic2.api.item.IC2Items;
import javax.annotation.Nonnull;
import java.util.HashSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import forestry.core.utils.ModUtil;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry_compat", moduleID = "industrialcraft2", name = "IndustrialCraft2", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.ic2.description")
public class PluginIC2 extends BlankForestryModule
{
    public static final String MOD_ID = "ic2";
    @Nullable
    private static ItemStack rubberSapling;
    @Nullable
    private static ItemStack rubber;
    @Nullable
    public static ItemStack rubberWood;
    @Nullable
    public static ItemStack resin;
    @Nullable
    public static ItemStack fertilizer;
    @Nullable
    public static BlockRegistryIC2 blocks;
    
    public static BlockRegistryIC2 getBlocks() {
        Preconditions.checkNotNull((Object)PluginIC2.blocks);
        return PluginIC2.blocks;
    }
    
    @Override
    public void registerItemsAndBlocks() {
        PluginIC2.blocks = new BlockRegistryIC2();
    }
    
    @Override
    public boolean isAvailable() {
        return ModUtil.isModLoaded("ic2");
    }
    
    @Override
    public String getFailMessage() {
        return "IndustrialCraft2 not found";
    }
    
    @Nonnull
    @Override
    public Set<ResourceLocation> getDependencyUids() {
        final Set<ResourceLocation> dependencyUids = new HashSet<ResourceLocation>();
        dependencyUids.add(new ResourceLocation("forestry", "core"));
        dependencyUids.add(new ResourceLocation("forestry", "farming"));
        dependencyUids.add(new ResourceLocation("forestry", "factory"));
        return dependencyUids;
    }
    
    @Optional.Method(modid = "ic2")
    @Override
    public void preInit() {
        PluginIC2.rubberWood = IC2Items.getItem("rubber_wood");
        PluginIC2.resin = IC2Items.getItem("misc_resource", "resin");
        PluginIC2.rubberSapling = IC2Items.getItem("sapling");
        PluginIC2.rubber = IC2Items.getItem("crafting", "rubber");
        PluginIC2.fertilizer = IC2Items.getItem("crop_res", "fertilizer");
        final IFarmProperties rubberFarm = FarmRegistry.getInstance().registerLogic("farmRubber", (BiFunction<IFarmProperties, Boolean, IFarmLogic>)FarmLogicRubber::new, new String[0]);
        Circuits.farmRubberManual = new CircuitFarmLogic("manualRubber", rubberFarm, true);
        final ICircuitLayout layoutEngineTin = new CircuitLayout("engine.tin", CircuitSocketType.ELECTRIC_ENGINE);
        ChipsetManager.circuitRegistry.registerLayout(layoutEngineTin);
        if (PluginIC2.fertilizer != null) {
            FarmRegistry.getInstance().registerFertilizer(PluginIC2.fertilizer, 250);
        }
    }
    
    @Optional.Method(modid = "ic2")
    @Override
    public void doInit() {
        if (ModuleHelper.isEnabled("apiculture")) {
            if (Recipes.recyclerBlacklist != null) {
                final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
                Recipes.recyclerBlacklist.add(Recipes.inputFactory.forStack(new ItemStack((Item)beeItems.beeQueenGE)));
                Recipes.recyclerBlacklist.add(Recipes.inputFactory.forStack(new ItemStack((Item)beeItems.beePrincessGE)));
            }
            else {
                Log.error("IC2 Recipes.recyclerBlacklist not found.", new Object[0]);
            }
        }
        Circuits.energyElectricChoke1 = new CircuitElectricChoke("electric.choke.1");
        Circuits.energyElectricEfficiency1 = new CircuitElectricEfficiency("electric.efficiency.1");
        Circuits.energyElectricBoost1 = new CircuitElectricBoost("electric.boost.1", 4, 10);
        Circuits.energyElectricBoost2 = new CircuitElectricBoost("electric.boost.2", 7, 20);
        getBlocks().electricalEngine.init();
        getBlocks().generator.init();
    }
    
    @Override
    public void postInit() {
        final ItemStack rubberLeaves = IC2Items.getItem("leaves");
        ModuleHelper.addItemToBackpack("forestry.forester", PluginIC2.resin);
        ModuleHelper.addItemToBackpack("forestry.forester", PluginIC2.rubberSapling);
        ModuleHelper.addItemToBackpack("forestry.forester", PluginIC2.rubber);
        ModuleHelper.addItemToBackpack("forestry.forester", rubberLeaves);
    }
    
    @Override
    public void registerCrates() {
        ModuleHelper.registerCrate(PluginIC2.resin);
        final ItemStack scrap = IC2Items.getItem("crafting", "scrap");
        ModuleHelper.registerCrate(scrap);
        final ItemStack uuMatter = IC2Items.getItem("misc_resource", "matter");
        ModuleHelper.registerCrate(uuMatter);
        ModuleHelper.registerCrate("ingotSilver");
        ModuleHelper.registerCrate("itemRubber");
    }
    
    @Optional.Method(modid = "ic2")
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final FluidStack glass = Fluids.GLASS.getFluid(500);
        if (PluginIC2.rubber != null && glass != null) {
            RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, glass, coreItems.tubes.get(EnumElectronTube.RUBBER, 4), new Object[] { " X ", "#X#", "XXX", '#', "dustRedstone", 'X', "itemRubber" });
        }
        final ItemStack plantBall = IC2Items.getItem("crafting", "plant_ball");
        if (plantBall != null) {
            RecipeUtil.addFermenterRecipes(plantBall, ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.wheat") * 9, Fluids.BIOMASS);
        }
        final ItemStack bioChaff = IC2Items.getItem("crafting", "bio_chaff");
        if (bioChaff != null) {
            RecipeUtil.addFermenterRecipes(bioChaff, ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.wheat") * 9, Fluids.BIOMASS);
        }
        if (ModuleHelper.isEnabled("apiculture")) {
            final ItemRegistryApiculture beeItems = ModuleApiculture.getItems();
            if (PluginIC2.resin != null) {
                RecipeManagers.centrifugeManager.addRecipe(20, beeItems.propolis.get(EnumPropolis.NORMAL, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)PluginIC2.resin, (Object)1.0f));
            }
            else {
                Log.info("Missing IC2 resin, skipping centrifuge recipe for propolis to resin.", new Object[0]);
            }
        }
        if (PluginIC2.rubberSapling != null) {
            RecipeUtil.addFermenterRecipes(PluginIC2.rubberSapling, ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.sapling"), Fluids.BIOMASS);
        }
        else {
            Log.info("Missing IC2 rubber sapling, skipping fermenter recipe for converting rubber sapling to biomass.", new Object[0]);
        }
        if (PluginIC2.rubberSapling != null && PluginIC2.resin != null) {
            FarmRegistry.getInstance().registerFarmables("farmArboreal", new FarmableSapling(PluginIC2.rubberSapling, new ItemStack[0]));
        }
        if (ModuleHelper.isEnabled("energy")) {
            final Fluid biogas = FluidRegistry.getFluid("ic2biogas");
            final Fluid biomass = Fluids.BIOMASS.getFluid();
            if (biogas != null && biomass != null) {
                final int burnDuration = Math.round(2500.0f * ForestryAPI.activeMode.getFloatSetting("fuel.biomass.biogas"));
                final EngineBronzeFuel bronzeFuel = new EngineBronzeFuel(biomass, 50, burnDuration, 1);
                FuelManager.bronzeEngineFuel.put(biogas, bronzeFuel);
            }
        }
        final ItemStack waterCell = IC2Items.getItem("fluid_cell", "water");
        if (waterCell != null) {
            final int bogEarthOutputCan = ForestryAPI.activeMode.getIntegerSetting("recipe.output.bogearth.can");
            if (bogEarthOutputCan > 0) {
                final ItemStack bogEarthCan = ModuleCore.getBlocks().bogEarth.get(BlockBogEarth.SoilType.BOG_EARTH, bogEarthOutputCan);
                RecipeUtil.addRecipe("ic2_bog_earth_can", bogEarthCan, "#Y#", "YXY", "#Y#", '#', Blocks.field_150346_d, 'X', waterCell, 'Y', "sand");
            }
        }
        final ICircuitLayout layout = (ICircuitLayout)Preconditions.checkNotNull((Object)ChipsetManager.circuitRegistry.getLayout("forestry.engine.tin"));
        ChipsetManager.solderManager.addRecipe(layout, coreItems.tubes.get(EnumElectronTube.COPPER, 1), Circuits.energyElectricChoke1);
        ChipsetManager.solderManager.addRecipe(layout, coreItems.tubes.get(EnumElectronTube.TIN, 1), Circuits.energyElectricBoost1);
        ChipsetManager.solderManager.addRecipe(layout, coreItems.tubes.get(EnumElectronTube.BRONZE, 1), Circuits.energyElectricBoost2);
        ChipsetManager.solderManager.addRecipe(layout, coreItems.tubes.get(EnumElectronTube.IRON, 1), Circuits.energyElectricEfficiency1);
        if (ModuleHelper.isEnabled("farming")) {
            if (PluginIC2.resin != null && PluginIC2.rubberWood != null) {
                final ICircuitLayout layoutManual = (ICircuitLayout)Preconditions.checkNotNull((Object)ChipsetManager.circuitRegistry.getLayout("forestry.farms.manual"));
                ChipsetManager.solderManager.addRecipe(layoutManual, coreItems.tubes.get(EnumElectronTube.RUBBER, 1), Circuits.farmRubberManual);
            }
            FarmRegistry.getInstance().registerFarmables("farmOrchard", new FarmableBasicIC2Crop());
        }
        final BlockRegistryEnergy energyBlocks = ModuleEnergy.blocks;
        if (energyBlocks != null) {
            RecipeUtil.addRecipe("ic2_generator", getBlocks().generator, "X#X", "XYX", "X#X", '#', "blockGlass", 'X', "ingotGold", 'Y', coreItems.sturdyCasing);
            RecipeUtil.addRecipe("ic2_electrical_engine", getBlocks().electricalEngine, "###", " X ", "YVY", '#', "ingotTin", 'X', "blockGlass", 'Y', "gearTin", 'V', Blocks.field_150331_J);
        }
    }
}
