// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.tier.FactoryTier;
import mekanism.common.util.MekanismUtils;
import mekanism.common.base.IFactory;
import mekanism.common.inventory.container.ContainerFormulaicAssemblicator;
import java.util.Map;
import mekanism.common.recipe.machines.BasicMachineRecipe;
import mekanism.common.recipe.inputs.ItemStackInput;
import net.minecraft.item.crafting.FurnaceRecipes;
import mekanism.client.gui.GuiEnergizedSmelter;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import mekanism.common.integration.crafttweaker.handlers.EnergizedSmelter;
import mekanism.common.Mekanism;
import mekanism.common.recipe.machines.SmeltingRecipe;
import java.util.Iterator;
import java.util.List;
import mekanism.client.gui.GuiRotaryCondensentrator;
import java.util.Collection;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasRegistry;
import mekanism.client.jei.machine.other.RotaryCondensentratorRecipeWrapper;
import java.util.ArrayList;
import mekanism.client.gui.GuiPRC;
import mekanism.common.recipe.machines.PressurizedRecipe;
import mekanism.client.jei.machine.other.PRCRecipeWrapper;
import mekanism.common.block.states.BlockStateBasic;
import mekanism.client.gui.GuiThermalEvaporationController;
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;
import mekanism.client.jei.machine.other.ThermalEvaporationRecipeWrapper;
import mekanism.client.gui.GuiElectrolyticSeparator;
import mekanism.common.recipe.machines.SeparatorRecipe;
import mekanism.client.jei.machine.other.ElectrolyticSeparatorRecipeWrapper;
import mekanism.client.gui.GuiSolarNeutronActivator;
import mekanism.common.recipe.machines.SolarNeutronRecipe;
import mekanism.client.jei.machine.other.SolarNeutronRecipeWrapper;
import mekanism.client.gui.chemical.GuiChemicalWasher;
import mekanism.common.recipe.machines.WasherRecipe;
import mekanism.client.jei.machine.chemical.ChemicalWasherRecipeWrapper;
import mekanism.client.gui.chemical.GuiChemicalOxidizer;
import mekanism.common.recipe.machines.OxidationRecipe;
import mekanism.client.jei.machine.chemical.ChemicalOxidizerRecipeWrapper;
import mekanism.client.gui.chemical.GuiChemicalInfuser;
import mekanism.common.recipe.machines.ChemicalInfuserRecipe;
import mekanism.client.jei.machine.chemical.ChemicalInfuserRecipeWrapper;
import mekanism.client.gui.chemical.GuiChemicalDissolutionChamber;
import mekanism.common.recipe.machines.DissolutionRecipe;
import mekanism.client.jei.machine.chemical.ChemicalDissolutionChamberRecipeWrapper;
import mekanism.client.gui.chemical.GuiChemicalCrystallizer;
import mekanism.common.recipe.machines.CrystallizerRecipe;
import mekanism.client.jei.machine.chemical.ChemicalCrystallizerRecipeWrapper;
import mekanism.client.gui.GuiMetallurgicInfuser;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;
import mekanism.client.jei.machine.other.MetallurgicInfuserRecipeWrapper;
import mekanism.client.gui.GuiPrecisionSawmill;
import mekanism.common.recipe.machines.SawmillRecipe;
import mekanism.client.jei.machine.ChanceMachineRecipeWrapper;
import mekanism.client.gui.chemical.GuiChemicalInjectionChamber;
import mekanism.common.recipe.machines.InjectionRecipe;
import mekanism.client.gui.GuiOsmiumCompressor;
import mekanism.common.recipe.machines.OsmiumCompressorRecipe;
import mekanism.client.gui.GuiPurificationChamber;
import mekanism.common.recipe.machines.PurificationRecipe;
import mekanism.client.jei.machine.AdvancedMachineRecipeWrapper;
import mekanism.client.gui.GuiCombiner;
import mekanism.common.recipe.machines.CombinerRecipe;
import mekanism.client.jei.machine.DoubleMachineRecipeWrapper;
import mekanism.client.gui.GuiCrusher;
import mekanism.common.recipe.machines.CrusherRecipe;
import mekanism.client.gui.GuiEnrichmentChamber;
import mekanism.common.recipe.machines.EnrichmentRecipe;
import mezz.jei.api.recipe.IRecipeWrapperFactory;
import mekanism.client.jei.machine.MachineRecipeWrapper;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.block.states.BlockStateMachine;
import mezz.jei.api.IModRegistry;

public class RecipeRegistryHelper
{
    public static void registerEnrichmentChamber(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.ENRICHMENT_CHAMBER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.ENRICHMENT_CHAMBER, (mezz.jei.api.recipe.IRecipeWrapperFactory<EnrichmentRecipe>)MachineRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiEnrichmentChamber.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.ENRICHMENT_CHAMBER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.ENRICHMENT_CHAMBER, RecipeHandler.Recipe.ENRICHMENT_CHAMBER);
    }
    
    public static void registerCrusher(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.CRUSHER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.CRUSHER, (mezz.jei.api.recipe.IRecipeWrapperFactory<CrusherRecipe>)MachineRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiCrusher.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.CRUSHER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.CRUSHER, RecipeHandler.Recipe.CRUSHER);
    }
    
    public static void registerCombiner(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.COMBINER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.COMBINER, (mezz.jei.api.recipe.IRecipeWrapperFactory<CombinerRecipe>)DoubleMachineRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiCombiner.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.COMBINER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.COMBINER, RecipeHandler.Recipe.COMBINER);
    }
    
    public static void registerPurification(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.PURIFICATION_CHAMBER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.PURIFICATION_CHAMBER, (mezz.jei.api.recipe.IRecipeWrapperFactory<PurificationRecipe>)AdvancedMachineRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiPurificationChamber.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.PURIFICATION_CHAMBER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.PURIFICATION_CHAMBER, RecipeHandler.Recipe.PURIFICATION_CHAMBER);
    }
    
    public static void registerCompressor(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.OSMIUM_COMPRESSOR.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.OSMIUM_COMPRESSOR, (mezz.jei.api.recipe.IRecipeWrapperFactory<OsmiumCompressorRecipe>)AdvancedMachineRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiOsmiumCompressor.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.OSMIUM_COMPRESSOR.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.OSMIUM_COMPRESSOR, RecipeHandler.Recipe.OSMIUM_COMPRESSOR);
    }
    
    public static void registerInjection(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.CHEMICAL_INJECTION_CHAMBER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER, (mezz.jei.api.recipe.IRecipeWrapperFactory<InjectionRecipe>)AdvancedMachineRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiChemicalInjectionChamber.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.CHEMICAL_INJECTION_CHAMBER, RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER);
    }
    
    public static void registerSawmill(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.PRECISION_SAWMILL.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.PRECISION_SAWMILL, (mezz.jei.api.recipe.IRecipeWrapperFactory<SawmillRecipe>)ChanceMachineRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiPrecisionSawmill.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.PRECISION_SAWMILL.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.PRECISION_SAWMILL, RecipeHandler.Recipe.PRECISION_SAWMILL);
    }
    
    public static void registerMetallurgicInfuser(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.METALLURGIC_INFUSER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.METALLURGIC_INFUSER, (mezz.jei.api.recipe.IRecipeWrapperFactory<MetallurgicInfuserRecipe>)MetallurgicInfuserRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiMetallurgicInfuser.class, 72, 47, 32, 8, new String[] { RecipeHandler.Recipe.METALLURGIC_INFUSER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.METALLURGIC_INFUSER, RecipeHandler.Recipe.METALLURGIC_INFUSER);
    }
    
    public static void registerCrystallizer(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.CHEMICAL_CRYSTALLIZER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.CHEMICAL_CRYSTALLIZER, (mezz.jei.api.recipe.IRecipeWrapperFactory<CrystallizerRecipe>)ChemicalCrystallizerRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiChemicalCrystallizer.class, 53, 62, 48, 8, new String[] { RecipeHandler.Recipe.CHEMICAL_CRYSTALLIZER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.CHEMICAL_CRYSTALLIZER, RecipeHandler.Recipe.CHEMICAL_CRYSTALLIZER);
    }
    
    public static void registerDissolution(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.CHEMICAL_DISSOLUTION_CHAMBER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER, (mezz.jei.api.recipe.IRecipeWrapperFactory<DissolutionRecipe>)ChemicalDissolutionChamberRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiChemicalDissolutionChamber.class, 64, 40, 48, 8, new String[] { RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.CHEMICAL_DISSOLUTION_CHAMBER, RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER);
    }
    
    public static void registerChemicalInfuser(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.CHEMICAL_INFUSER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.CHEMICAL_INFUSER, (mezz.jei.api.recipe.IRecipeWrapperFactory<ChemicalInfuserRecipe>)ChemicalInfuserRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiChemicalInfuser.class, 47, 39, 28, 8, new String[] { RecipeHandler.Recipe.CHEMICAL_INFUSER.getJEICategory() });
        registry.addRecipeClickArea((Class)GuiChemicalInfuser.class, 101, 39, 28, 8, new String[] { RecipeHandler.Recipe.CHEMICAL_INFUSER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.CHEMICAL_INFUSER, RecipeHandler.Recipe.CHEMICAL_INFUSER);
    }
    
    public static void registerOxidizer(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.CHEMICAL_OXIDIZER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.CHEMICAL_OXIDIZER, (mezz.jei.api.recipe.IRecipeWrapperFactory<OxidationRecipe>)ChemicalOxidizerRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiChemicalOxidizer.class, 64, 40, 48, 8, new String[] { RecipeHandler.Recipe.CHEMICAL_OXIDIZER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.CHEMICAL_OXIDIZER, RecipeHandler.Recipe.CHEMICAL_OXIDIZER);
    }
    
    public static void registerWasher(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.CHEMICAL_WASHER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.CHEMICAL_WASHER, (mezz.jei.api.recipe.IRecipeWrapperFactory<WasherRecipe>)ChemicalWasherRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiChemicalWasher.class, 61, 39, 55, 8, new String[] { RecipeHandler.Recipe.CHEMICAL_WASHER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.CHEMICAL_WASHER, RecipeHandler.Recipe.CHEMICAL_WASHER);
    }
    
    public static void registerNeutronActivator(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.SOLAR_NEUTRON_ACTIVATOR.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.SOLAR_NEUTRON_ACTIVATOR, (mezz.jei.api.recipe.IRecipeWrapperFactory<SolarNeutronRecipe>)SolarNeutronRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiSolarNeutronActivator.class, 64, 39, 48, 8, new String[] { RecipeHandler.Recipe.SOLAR_NEUTRON_ACTIVATOR.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.SOLAR_NEUTRON_ACTIVATOR, RecipeHandler.Recipe.SOLAR_NEUTRON_ACTIVATOR);
    }
    
    public static void registerSeparator(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.ELECTROLYTIC_SEPARATOR.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR, (mezz.jei.api.recipe.IRecipeWrapperFactory<SeparatorRecipe>)ElectrolyticSeparatorRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiElectrolyticSeparator.class, 80, 30, 16, 6, new String[] { RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.ELECTROLYTIC_SEPARATOR, RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR);
    }
    
    public static void registerEvaporationPlant(final IModRegistry registry) {
        addRecipes(registry, RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT, (mezz.jei.api.recipe.IRecipeWrapperFactory<ThermalEvaporationRecipe>)ThermalEvaporationRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiThermalEvaporationController.class, 49, 20, 78, 38, new String[] { RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT.getJEICategory() });
        registry.addRecipeCatalyst((Object)BlockStateBasic.BasicBlockType.THERMAL_EVAPORATION_CONTROLLER.getStack(1), new String[] { RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT.getJEICategory() });
    }
    
    public static void registerReactionChamber(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.PRESSURIZED_REACTION_CHAMBER.isEnabled()) {
            return;
        }
        addRecipes(registry, RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER, (mezz.jei.api.recipe.IRecipeWrapperFactory<PressurizedRecipe>)PRCRecipeWrapper::new);
        registry.addRecipeClickArea((Class)GuiPRC.class, 75, 37, 36, 10, new String[] { RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER.getJEICategory() });
        registerRecipeItem(registry, BlockStateMachine.MachineType.PRESSURIZED_REACTION_CHAMBER, RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER);
    }
    
    public static void registerCondensentrator(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.ROTARY_CONDENSENTRATOR.isEnabled()) {
            return;
        }
        final List<RotaryCondensentratorRecipeWrapper> condensentratorRecipes = new ArrayList<RotaryCondensentratorRecipeWrapper>();
        final List<RotaryCondensentratorRecipeWrapper> decondensentratorRecipes = new ArrayList<RotaryCondensentratorRecipeWrapper>();
        for (final Gas gas : GasRegistry.getRegisteredGasses()) {
            if (gas.hasFluid()) {
                condensentratorRecipes.add(new RotaryCondensentratorRecipeWrapper(gas.getFluid(), gas, true));
                decondensentratorRecipes.add(new RotaryCondensentratorRecipeWrapper(gas.getFluid(), gas, false));
            }
        }
        final String condensentrating = "mekanism.rotary_condensentrator_condensentrating";
        final String decondensentrating = "mekanism.rotary_condensentrator_decondensentrating";
        registry.addRecipes((Collection)condensentratorRecipes, condensentrating);
        registry.addRecipes((Collection)decondensentratorRecipes, decondensentrating);
        registry.addRecipeClickArea((Class)GuiRotaryCondensentrator.class, 64, 39, 48, 8, new String[] { condensentrating, decondensentrating });
        registry.addRecipeCatalyst((Object)BlockStateMachine.MachineType.ROTARY_CONDENSENTRATOR.getStack(), new String[] { condensentrating, decondensentrating });
    }
    
    public static void registerSmelter(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.ENERGIZED_SMELTER.isEnabled()) {
            return;
        }
        registry.handleRecipes((Class)SmeltingRecipe.class, MachineRecipeWrapper::new, RecipeHandler.Recipe.ENERGIZED_SMELTER.getJEICategory());
        if (Mekanism.hooks.CraftTweakerLoaded && EnergizedSmelter.hasRemovedRecipe()) {
            final Collection<SmeltingRecipe> recipeList = RecipeHandler.Recipe.ENERGIZED_SMELTER.get().values();
            registry.addRecipes((Collection)recipeList.stream().map((Function<? super SmeltingRecipe, ?>)MachineRecipeWrapper::new).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), RecipeHandler.Recipe.ENERGIZED_SMELTER.getJEICategory());
            registry.addRecipeClickArea((Class)GuiEnergizedSmelter.class, 79, 40, 24, 7, new String[] { RecipeHandler.Recipe.ENERGIZED_SMELTER.getJEICategory() });
        }
        else if (Mekanism.hooks.CraftTweakerLoaded && EnergizedSmelter.hasAddedRecipe()) {
            final Map<ItemStackInput, SmeltingRecipe> smeltingRecipes = RecipeHandler.Recipe.ENERGIZED_SMELTER.get();
            final List<MachineRecipeWrapper> smeltingWrapper = smeltingRecipes.entrySet().stream().filter(entry -> !FurnaceRecipes.func_77602_a().func_77599_b().containsKey(entry.getKey().ingredient)).map(entry -> new MachineRecipeWrapper(entry.getValue())).collect((Collector<? super Object, ?, List<MachineRecipeWrapper>>)Collectors.toList());
            registry.addRecipes((Collection)smeltingWrapper, RecipeHandler.Recipe.ENERGIZED_SMELTER.getJEICategory());
            registry.addRecipeClickArea((Class)GuiEnergizedSmelter.class, 79, 40, 24, 7, new String[] { "minecraft.smelting", RecipeHandler.Recipe.ENERGIZED_SMELTER.getJEICategory() });
            registerVanillaSmeltingRecipeCatalyst(registry);
        }
        else {
            registry.addRecipeClickArea((Class)GuiEnergizedSmelter.class, 79, 40, 24, 7, new String[] { "minecraft.smelting" });
            registerVanillaSmeltingRecipeCatalyst(registry);
        }
        registerRecipeItem(registry, BlockStateMachine.MachineType.ENERGIZED_SMELTER, RecipeHandler.Recipe.ENERGIZED_SMELTER);
    }
    
    public static void registerFormulaicAssemblicator(final IModRegistry registry) {
        if (!BlockStateMachine.MachineType.FORMULAIC_ASSEMBLICATOR.isEnabled()) {
            return;
        }
        registry.addRecipeCatalyst((Object)BlockStateMachine.MachineType.FORMULAIC_ASSEMBLICATOR.getStack(), new String[] { "minecraft.crafting" });
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerFormulaicAssemblicator.class, "minecraft.crafting", 20, 9, 35, 36);
    }
    
    private static void registerVanillaSmeltingRecipeCatalyst(final IModRegistry registry) {
        registry.addRecipeCatalyst((Object)BlockStateMachine.MachineType.ENERGIZED_SMELTER.getStack(), new String[] { "minecraft.smelting" });
        FactoryTier.forEnabled(tier -> registry.addRecipeCatalyst((Object)MekanismUtils.getFactory(tier, IFactory.RecipeType.SMELTING), new String[] { "minecraft.smelting" }));
    }
    
    private static <INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> void addRecipes(final IModRegistry registry, final RecipeHandler.Recipe<INPUT, OUTPUT, RECIPE> type, final IRecipeWrapperFactory<RECIPE> factory) {
        final String recipeCategoryUid = type.getJEICategory();
        registry.handleRecipes((Class)type.getRecipeClass(), (IRecipeWrapperFactory)factory, recipeCategoryUid);
        registry.addRecipes((Collection)type.get().values().stream().map((Function<? super RECIPE, ?>)factory::getRecipeWrapper).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), recipeCategoryUid);
    }
    
    private static void registerRecipeItem(final IModRegistry registry, final BlockStateMachine.MachineType type, final RecipeHandler.Recipe recipe) {
        registry.addRecipeCatalyst((Object)type.getStack(), new String[] { recipe.getJEICategory() });
        IFactory.RecipeType factoryType = null;
        for (final IFactory.RecipeType t : IFactory.RecipeType.values()) {
            if (t.getType() == type) {
                factoryType = t;
                break;
            }
        }
        if (factoryType != null) {
            final IFactory.RecipeType finalFactoryType = factoryType;
            FactoryTier.forEnabled(tier -> registry.addRecipeCatalyst((Object)MekanismUtils.getFactory(tier, finalFactoryType), new String[] { recipe.getJEICategory() }));
        }
    }
}
