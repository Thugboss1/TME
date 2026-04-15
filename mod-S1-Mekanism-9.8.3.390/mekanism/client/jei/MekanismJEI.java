// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.jei;

import java.util.Locale;
import mekanism.common.item.ItemBlockEnergyCube;
import mekanism.common.item.ItemBlockGasTank;
import mekanism.common.base.IFactory;
import mekanism.common.base.ITierItem;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mekanism.common.inventory.container.robit.ContainerRobitInventory;
import net.minecraft.item.ItemStack;
import mekanism.common.MekanismItems;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.IGuiHelper;
import mekanism.client.jei.machine.other.ThermalEvaporationRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mekanism.client.jei.machine.MachineRecipeCategory;
import mekanism.client.jei.machine.ChanceMachineRecipeCategory;
import mekanism.client.jei.machine.AdvancedMachineRecipeCategory;
import mekanism.client.jei.machine.DoubleMachineRecipeCategory;
import mekanism.client.gui.element.GuiProgress;
import mekanism.common.recipe.RecipeHandler;
import mekanism.client.jei.machine.other.SolarNeutronRecipeCategory;
import mekanism.client.jei.machine.other.RotaryCondensentratorRecipeCategory;
import mekanism.client.jei.machine.other.PRCRecipeCategory;
import mekanism.client.jei.machine.other.MetallurgicInfuserRecipeCategory;
import mekanism.client.jei.machine.other.ElectrolyticSeparatorRecipeCategory;
import mekanism.client.jei.machine.chemical.ChemicalWasherRecipeCategory;
import mekanism.client.jei.machine.chemical.ChemicalOxidizerRecipeCategory;
import mekanism.client.jei.machine.chemical.ChemicalInfuserRecipeCategory;
import mekanism.client.jei.machine.chemical.ChemicalDissolutionChamberRecipeCategory;
import mekanism.client.jei.machine.chemical.ChemicalCrystallizerRecipeCategory;
import mekanism.common.block.states.BlockStateMachine;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.Collection;
import mekanism.client.jei.gas.GasStackRenderer;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasRegistry;
import java.util.List;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import net.minecraft.item.Item;
import mekanism.common.MekanismBlocks;
import mezz.jei.api.ISubtypeRegistry;
import mekanism.api.gas.GasStack;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class MekanismJEI implements IModPlugin
{
    public static final IIngredientType<GasStack> TYPE_GAS;
    public static final ISubtypeRegistry.ISubtypeInterpreter NBT_INTERPRETER;
    
    public void registerItemSubtypes(final ISubtypeRegistry registry) {
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.EnergyCube), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.MachineBlock), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.MachineBlock2), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.MachineBlock3), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.BasicBlock), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.BasicBlock2), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.GasTank), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.CardboardBox), MekanismJEI.NBT_INTERPRETER);
        registry.registerSubtypeInterpreter(Item.func_150898_a(MekanismBlocks.Transmitter), MekanismJEI.NBT_INTERPRETER);
    }
    
    public void registerIngredients(final IModIngredientRegistration registry) {
        final List<GasStack> list = GasRegistry.getRegisteredGasses().stream().filter(Gas::isVisible).map(g -> new GasStack(g, 1000)).collect((Collector<? super Object, ?, List<GasStack>>)Collectors.toList());
        registry.register((IIngredientType)MekanismJEI.TYPE_GAS, (Collection)list, (IIngredientHelper)new GasStackHelper(), (IIngredientRenderer)new GasStackRenderer());
    }
    
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        final IGuiHelper guiHelper = registry.getJeiHelpers().getGuiHelper();
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.CHEMICAL_CRYSTALLIZER, new ChemicalCrystallizerRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.CHEMICAL_DISSOLUTION_CHAMBER, new ChemicalDissolutionChamberRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.CHEMICAL_INFUSER, new ChemicalInfuserRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.CHEMICAL_OXIDIZER, new ChemicalOxidizerRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.CHEMICAL_WASHER, new ChemicalWasherRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.ELECTROLYTIC_SEPARATOR, new ElectrolyticSeparatorRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.METALLURGIC_INFUSER, new MetallurgicInfuserRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.PRESSURIZED_REACTION_CHAMBER, new PRCRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.ROTARY_CONDENSENTRATOR, new RotaryCondensentratorRecipeCategory(guiHelper, true));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.ROTARY_CONDENSENTRATOR, new RotaryCondensentratorRecipeCategory(guiHelper, false));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.SOLAR_NEUTRON_ACTIVATOR, new SolarNeutronRecipeCategory(guiHelper));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.COMBINER, new DoubleMachineRecipeCategory(guiHelper, RecipeHandler.Recipe.COMBINER.getJEICategory(), "tile.MachineBlock.Combiner.name", GuiProgress.ProgressBar.STONE));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.PURIFICATION_CHAMBER, new AdvancedMachineRecipeCategory(guiHelper, RecipeHandler.Recipe.PURIFICATION_CHAMBER.getJEICategory(), "tile.MachineBlock.PurificationChamber.name", GuiProgress.ProgressBar.RED));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.OSMIUM_COMPRESSOR, new AdvancedMachineRecipeCategory(guiHelper, RecipeHandler.Recipe.OSMIUM_COMPRESSOR.getJEICategory(), "tile.MachineBlock.OsmiumCompressor.name", GuiProgress.ProgressBar.RED));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.CHEMICAL_INJECTION_CHAMBER, new AdvancedMachineRecipeCategory(guiHelper, RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER.getJEICategory(), "tile.MachineBlock2.ChemicalInjectionChamber.name", GuiProgress.ProgressBar.YELLOW));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.PRECISION_SAWMILL, new ChanceMachineRecipeCategory(guiHelper, RecipeHandler.Recipe.PRECISION_SAWMILL.getJEICategory(), "tile.MachineBlock2.PrecisionSawmill.name", GuiProgress.ProgressBar.PURPLE));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.ENRICHMENT_CHAMBER, new MachineRecipeCategory(guiHelper, RecipeHandler.Recipe.ENRICHMENT_CHAMBER.getJEICategory(), "tile.MachineBlock.EnrichmentChamber.name", GuiProgress.ProgressBar.BLUE));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.CRUSHER, new MachineRecipeCategory(guiHelper, RecipeHandler.Recipe.CRUSHER.getJEICategory(), "tile.MachineBlock.Crusher.name", GuiProgress.ProgressBar.CRUSH));
        this.addRecipeCategory(registry, BlockStateMachine.MachineType.ENERGIZED_SMELTER, new MachineRecipeCategory(guiHelper, RecipeHandler.Recipe.ENERGIZED_SMELTER.getJEICategory(), "tile.MachineBlock.EnergizedSmelter.name", GuiProgress.ProgressBar.BLUE));
        registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)new ThermalEvaporationRecipeCategory(guiHelper) });
    }
    
    private void addRecipeCategory(final IRecipeCategoryRegistration registry, final BlockStateMachine.MachineType type, final BaseRecipeCategory category) {
        if (type.isEnabled()) {
            registry.addRecipeCategories(new IRecipeCategory[] { (IRecipeCategory)category });
        }
    }
    
    public void register(final IModRegistry registry) {
        registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler[] { (IAdvancedGuiHandler)new GuiElementHandler() });
        final IIngredientBlacklist ingredientBlacklist = registry.getJeiHelpers().getIngredientBlacklist();
        ingredientBlacklist.addIngredientToBlacklist((Object)new ItemStack(MekanismItems.ItemProxy));
        ingredientBlacklist.addIngredientToBlacklist((Object)new ItemStack(MekanismBlocks.BoundingBlock));
        RecipeRegistryHelper.registerEnrichmentChamber(registry);
        RecipeRegistryHelper.registerCrusher(registry);
        RecipeRegistryHelper.registerCombiner(registry);
        RecipeRegistryHelper.registerPurification(registry);
        RecipeRegistryHelper.registerCompressor(registry);
        RecipeRegistryHelper.registerInjection(registry);
        RecipeRegistryHelper.registerSawmill(registry);
        RecipeRegistryHelper.registerMetallurgicInfuser(registry);
        RecipeRegistryHelper.registerCrystallizer(registry);
        RecipeRegistryHelper.registerDissolution(registry);
        RecipeRegistryHelper.registerChemicalInfuser(registry);
        RecipeRegistryHelper.registerOxidizer(registry);
        RecipeRegistryHelper.registerWasher(registry);
        RecipeRegistryHelper.registerNeutronActivator(registry);
        RecipeRegistryHelper.registerSeparator(registry);
        RecipeRegistryHelper.registerEvaporationPlant(registry);
        RecipeRegistryHelper.registerReactionChamber(registry);
        RecipeRegistryHelper.registerCondensentrator(registry);
        RecipeRegistryHelper.registerSmelter(registry);
        RecipeRegistryHelper.registerFormulaicAssemblicator(registry);
        registry.getRecipeTransferRegistry().addRecipeTransferHandler((Class)ContainerRobitInventory.class, "minecraft.crafting", 1, 9, 10, 36);
    }
    
    static {
        TYPE_GAS = (() -> GasStack.class);
        NBT_INTERPRETER = (itemStack -> {
            String ret = Integer.toString(itemStack.func_77960_j());
            if (itemStack.func_77973_b() instanceof ITierItem) {
                ret = ret + ":" + ((ITierItem)itemStack.func_77973_b()).getBaseTier(itemStack).getSimpleName();
            }
            if (itemStack.func_77973_b() instanceof IFactory) {
                final IFactory.RecipeType recipeType = ((IFactory)itemStack.func_77973_b()).getRecipeTypeOrNull(itemStack);
                if (recipeType != null) {
                    ret = ret + ":" + recipeType.func_176610_l();
                }
            }
            if (itemStack.func_77973_b() instanceof ItemBlockGasTank) {
                final GasStack gasStack = ((ItemBlockGasTank)itemStack.func_77973_b()).getGas(itemStack);
                if (gasStack != null) {
                    ret = ret + ":" + gasStack.getGas().getName();
                }
            }
            if (itemStack.func_77973_b() instanceof ItemBlockEnergyCube) {
                ret = ret + ":" + ((((ItemBlockEnergyCube)itemStack.func_77973_b()).getEnergy(itemStack) > 0.0) ? "filled" : "empty");
            }
            return ret.toLowerCase(Locale.ROOT);
        });
    }
}
