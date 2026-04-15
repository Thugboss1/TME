// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe;

import java.util.Collection;
import com.google.common.collect.ImmutableList;
import net.minecraftforge.fluids.Fluid;
import mekanism.common.util.StackUtils;
import java.lang.reflect.Constructor;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Locale;
import mekanism.common.block.states.BlockStateMachine;
import java.util.HashMap;
import mekanism.common.recipe.outputs.FluidOutput;
import mekanism.common.recipe.outputs.PressurizedOutput;
import mekanism.common.recipe.outputs.ChanceOutput;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mekanism.common.recipe.machines.SmeltingRecipe;
import mekanism.common.recipe.outputs.ItemStackOutput;
import net.minecraft.util.NonNullList;
import mekanism.common.recipe.inputs.IntegerInput;
import mekanism.common.recipe.inputs.PressurizedInput;
import mekanism.common.recipe.inputs.FluidInput;
import mekanism.common.recipe.inputs.IWildInput;
import mekanism.common.recipe.machines.ChanceMachineRecipe;
import java.util.Map;
import mekanism.common.recipe.inputs.ItemStackInput;
import mekanism.common.recipe.inputs.GasInput;
import mekanism.common.recipe.inputs.ChemicalPairInput;
import javax.annotation.Nullable;
import mekanism.common.recipe.machines.AmbientGasRecipe;
import mekanism.common.recipe.machines.SolarNeutronRecipe;
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;
import mekanism.common.recipe.machines.PressurizedRecipe;
import mekanism.common.recipe.machines.CrystallizerRecipe;
import mekanism.common.recipe.machines.WasherRecipe;
import mekanism.common.recipe.machines.DissolutionRecipe;
import mekanism.common.recipe.machines.SawmillRecipe;
import mekanism.common.recipe.machines.SeparatorRecipe;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.recipe.machines.InjectionRecipe;
import mekanism.api.gas.Gas;
import mekanism.common.recipe.machines.OxidationRecipe;
import mekanism.common.recipe.machines.ChemicalInfuserRecipe;
import mekanism.api.gas.GasStack;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;
import mekanism.common.recipe.inputs.InfusionInput;
import mekanism.api.infuse.InfuseType;
import mekanism.common.recipe.machines.PurificationRecipe;
import mekanism.common.recipe.machines.CrusherRecipe;
import mekanism.common.recipe.machines.CombinerRecipe;
import mekanism.common.recipe.machines.OsmiumCompressorRecipe;
import mekanism.common.recipe.machines.EnrichmentRecipe;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import javax.annotation.Nonnull;

public final class RecipeHandler
{
    public static <INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> void addRecipe(@Nonnull final Recipe<INPUT, OUTPUT, RECIPE> recipeMap, @Nonnull final RECIPE recipe) {
        recipeMap.put(recipe);
    }
    
    public static <INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> void removeRecipe(@Nonnull final Recipe<INPUT, OUTPUT, RECIPE> recipeMap, @Nonnull final RECIPE recipe) {
        final List<INPUT> toRemove = new ArrayList<INPUT>();
        for (final INPUT iterInput : recipeMap.get().keySet()) {
            if (iterInput.testEquality(((MachineRecipe<INPUT, OUTPUT, RECIPE>)recipe).getInput())) {
                toRemove.add(iterInput);
            }
        }
        for (final INPUT iterInput : toRemove) {
            recipeMap.get().remove(iterInput);
        }
    }
    
    public static void addEnrichmentChamberRecipe(final ItemStack input, final ItemStack output) {
        addRecipe(Recipe.ENRICHMENT_CHAMBER, new EnrichmentRecipe(input, output));
    }
    
    public static void addOsmiumCompressorRecipe(final ItemStack input, final ItemStack output) {
        addRecipe(Recipe.OSMIUM_COMPRESSOR, new OsmiumCompressorRecipe(input, output));
    }
    
    @Deprecated
    public static void addCombinerRecipe(final ItemStack input, final ItemStack output) {
        addRecipe(Recipe.COMBINER, new CombinerRecipe(input, output));
    }
    
    public static void addCombinerRecipe(final ItemStack input, final ItemStack extra, final ItemStack output) {
        addRecipe(Recipe.COMBINER, new CombinerRecipe(input, extra, output));
    }
    
    public static void addCrusherRecipe(final ItemStack input, final ItemStack output) {
        addRecipe(Recipe.CRUSHER, new CrusherRecipe(input, output));
    }
    
    public static void addPurificationChamberRecipe(final ItemStack input, final ItemStack output) {
        addRecipe(Recipe.PURIFICATION_CHAMBER, new PurificationRecipe(input, output));
    }
    
    public static void addMetallurgicInfuserRecipe(final InfuseType infuse, final int amount, final ItemStack input, final ItemStack output) {
        addRecipe(Recipe.METALLURGIC_INFUSER, new MetallurgicInfuserRecipe(new InfusionInput(infuse, amount, input), output));
    }
    
    public static void addChemicalInfuserRecipe(final GasStack leftInput, final GasStack rightInput, final GasStack output) {
        addRecipe(Recipe.CHEMICAL_INFUSER, new ChemicalInfuserRecipe(leftInput, rightInput, output));
    }
    
    public static void addChemicalOxidizerRecipe(final ItemStack input, final GasStack output) {
        addRecipe(Recipe.CHEMICAL_OXIDIZER, new OxidationRecipe(input, output));
    }
    
    public static void addChemicalInjectionChamberRecipe(final ItemStack input, final Gas gas, final ItemStack output) {
        addRecipe(Recipe.CHEMICAL_INJECTION_CHAMBER, new InjectionRecipe(input, gas, output));
    }
    
    public static void addElectrolyticSeparatorRecipe(final FluidStack fluid, final double energy, final GasStack leftOutput, final GasStack rightOutput) {
        addRecipe(Recipe.ELECTROLYTIC_SEPARATOR, new SeparatorRecipe(fluid, energy, leftOutput, rightOutput));
    }
    
    public static void addPrecisionSawmillRecipe(final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput, final double chance) {
        addRecipe(Recipe.PRECISION_SAWMILL, new SawmillRecipe(input, primaryOutput, secondaryOutput, chance));
    }
    
    public static void addPrecisionSawmillRecipe(final ItemStack input, final ItemStack primaryOutput) {
        addRecipe(Recipe.PRECISION_SAWMILL, new SawmillRecipe(input, primaryOutput));
    }
    
    public static void addChemicalDissolutionChamberRecipe(final ItemStack input, final GasStack output) {
        addRecipe(Recipe.CHEMICAL_DISSOLUTION_CHAMBER, new DissolutionRecipe(input, output));
    }
    
    public static void addChemicalWasherRecipe(final GasStack input, final GasStack output) {
        addRecipe(Recipe.CHEMICAL_WASHER, new WasherRecipe(input, output));
    }
    
    public static void addChemicalCrystallizerRecipe(final GasStack input, final ItemStack output) {
        addRecipe(Recipe.CHEMICAL_CRYSTALLIZER, new CrystallizerRecipe(input, output));
    }
    
    public static void addPRCRecipe(final ItemStack inputSolid, final FluidStack inputFluid, final GasStack inputGas, final ItemStack outputSolid, final GasStack outputGas, final double extraEnergy, final int ticks) {
        addRecipe(Recipe.PRESSURIZED_REACTION_CHAMBER, new PressurizedRecipe(inputSolid, inputFluid, inputGas, outputSolid, outputGas, extraEnergy, ticks));
    }
    
    public static void addThermalEvaporationRecipe(final FluidStack inputFluid, final FluidStack outputFluid) {
        addRecipe(Recipe.THERMAL_EVAPORATION_PLANT, new ThermalEvaporationRecipe(inputFluid, outputFluid));
    }
    
    public static void addSolarNeutronRecipe(final GasStack inputGas, final GasStack outputGas) {
        addRecipe(Recipe.SOLAR_NEUTRON_ACTIVATOR, new SolarNeutronRecipe(inputGas, outputGas));
    }
    
    public static void addAmbientGas(final int dimensionID, final String ambientGasName) {
        addRecipe(Recipe.AMBIENT_ACCUMULATOR, new AmbientGasRecipe(dimensionID, ambientGasName));
    }
    
    @Nullable
    public static MetallurgicInfuserRecipe getMetallurgicInfuserRecipe(@Nonnull final InfusionInput input) {
        return getRecipe(input, Recipe.METALLURGIC_INFUSER);
    }
    
    @Nullable
    public static ChemicalInfuserRecipe getChemicalInfuserRecipe(@Nonnull final ChemicalPairInput input) {
        return getRecipe(input, Recipe.CHEMICAL_INFUSER);
    }
    
    @Nullable
    public static CrystallizerRecipe getChemicalCrystallizerRecipe(@Nonnull final GasInput input) {
        return getRecipe(input, Recipe.CHEMICAL_CRYSTALLIZER);
    }
    
    @Nullable
    public static WasherRecipe getChemicalWasherRecipe(@Nonnull final GasInput input) {
        return getRecipe(input, Recipe.CHEMICAL_WASHER);
    }
    
    @Nullable
    public static DissolutionRecipe getDissolutionRecipe(@Nonnull final ItemStackInput input) {
        return getRecipe(input, Recipe.CHEMICAL_DISSOLUTION_CHAMBER);
    }
    
    @Nullable
    public static OxidationRecipe getOxidizerRecipe(@Nonnull final ItemStackInput input) {
        return getRecipe(input, Recipe.CHEMICAL_OXIDIZER);
    }
    
    @Nullable
    public static <RECIPE extends ChanceMachineRecipe<RECIPE>> RECIPE getChanceRecipe(@Nonnull final ItemStackInput input, @Nonnull final Map<ItemStackInput, RECIPE> recipes) {
        return getRecipe(input, recipes);
    }
    
    @Nullable
    public static <INPUT extends MachineInput<INPUT>, RECIPE extends MachineRecipe<INPUT, ?, RECIPE>> RECIPE getRecipe(@Nonnull final INPUT input, @Nonnull final Map<INPUT, RECIPE> recipes) {
        if (input.isValid()) {
            RECIPE recipe = recipes.get(input);
            if (recipe == null && input instanceof IWildInput) {
                final IWildInput<INPUT> wildInput = (IWildInput<INPUT>)input;
                recipe = recipes.get(wildInput.wildCopy());
            }
            return (RECIPE)((recipe == null) ? null : ((MachineRecipe<INPUT, OUTPUT, RECIPE>)recipe).copy());
        }
        return null;
    }
    
    @Nullable
    public static <INPUT extends MachineInput<INPUT>, RECIPE extends MachineRecipe<INPUT, ?, RECIPE>> RECIPE getRecipe(@Nonnull final INPUT input, @Nonnull final Recipe<INPUT, ?, RECIPE> type) {
        return getRecipe(input, type.get());
    }
    
    @Nullable
    public static SeparatorRecipe getElectrolyticSeparatorRecipe(@Nonnull final FluidInput input) {
        return getRecipe(input, Recipe.ELECTROLYTIC_SEPARATOR);
    }
    
    @Nullable
    public static ThermalEvaporationRecipe getThermalEvaporationRecipe(@Nonnull final FluidInput input) {
        return getRecipe(input, Recipe.THERMAL_EVAPORATION_PLANT);
    }
    
    @Nullable
    public static SolarNeutronRecipe getSolarNeutronRecipe(@Nonnull final GasInput input) {
        return getRecipe(input, Recipe.SOLAR_NEUTRON_ACTIVATOR);
    }
    
    @Nullable
    public static PressurizedRecipe getPRCRecipe(@Nonnull final PressurizedInput input) {
        return getRecipe(input, Recipe.PRESSURIZED_REACTION_CHAMBER);
    }
    
    @Nullable
    public static AmbientGasRecipe getDimensionGas(final IntegerInput input) {
        return getRecipe(input, Recipe.AMBIENT_ACCUMULATOR);
    }
    
    public static <RECIPE extends MachineRecipe<ItemStackInput, ?, RECIPE>> boolean isInRecipe(@Nonnull final ItemStack itemstack, @Nonnull final Map<ItemStackInput, RECIPE> recipes) {
        if (!itemstack.func_190926_b()) {
            for (final RECIPE recipe : recipes.values()) {
                final ItemStackInput required = ((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)recipe).getInput();
                final NonNullList<ItemStack> list = (NonNullList<ItemStack>)NonNullList.func_191196_a();
                list.add((Object)itemstack);
                if (required.useItemStackFromInventory(list, 0, false)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static boolean isInPressurizedRecipe(@Nonnull final ItemStack stack) {
        if (!stack.func_190926_b()) {
            for (final PressurizedInput key : Recipe.PRESSURIZED_REACTION_CHAMBER.get().keySet()) {
                if (key.containsType(stack)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public static class Recipe<INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>>
    {
        private static List<Recipe> values;
        public static final Recipe<ItemStackInput, ItemStackOutput, SmeltingRecipe> ENERGIZED_SMELTER;
        public static final Recipe<ItemStackInput, ItemStackOutput, EnrichmentRecipe> ENRICHMENT_CHAMBER;
        public static final Recipe<AdvancedMachineInput, ItemStackOutput, OsmiumCompressorRecipe> OSMIUM_COMPRESSOR;
        public static final Recipe<DoubleMachineInput, ItemStackOutput, CombinerRecipe> COMBINER;
        public static final Recipe<ItemStackInput, ItemStackOutput, CrusherRecipe> CRUSHER;
        public static final Recipe<AdvancedMachineInput, ItemStackOutput, PurificationRecipe> PURIFICATION_CHAMBER;
        public static final Recipe<InfusionInput, ItemStackOutput, MetallurgicInfuserRecipe> METALLURGIC_INFUSER;
        public static final Recipe<ChemicalPairInput, GasOutput, ChemicalInfuserRecipe> CHEMICAL_INFUSER;
        public static final Recipe<ItemStackInput, GasOutput, OxidationRecipe> CHEMICAL_OXIDIZER;
        public static final Recipe<AdvancedMachineInput, ItemStackOutput, InjectionRecipe> CHEMICAL_INJECTION_CHAMBER;
        public static final Recipe<FluidInput, ChemicalPairOutput, SeparatorRecipe> ELECTROLYTIC_SEPARATOR;
        public static final Recipe<ItemStackInput, ChanceOutput, SawmillRecipe> PRECISION_SAWMILL;
        public static final Recipe<ItemStackInput, GasOutput, DissolutionRecipe> CHEMICAL_DISSOLUTION_CHAMBER;
        public static final Recipe<GasInput, GasOutput, WasherRecipe> CHEMICAL_WASHER;
        public static final Recipe<GasInput, ItemStackOutput, CrystallizerRecipe> CHEMICAL_CRYSTALLIZER;
        public static final Recipe<PressurizedInput, PressurizedOutput, PressurizedRecipe> PRESSURIZED_REACTION_CHAMBER;
        public static final Recipe<IntegerInput, GasOutput, AmbientGasRecipe> AMBIENT_ACCUMULATOR;
        public static final Recipe<FluidInput, FluidOutput, ThermalEvaporationRecipe> THERMAL_EVAPORATION_PLANT;
        public static final Recipe<GasInput, GasOutput, SolarNeutronRecipe> SOLAR_NEUTRON_ACTIVATOR;
        private final HashMap<INPUT, RECIPE> recipes;
        private final String recipeName;
        @Nonnull
        private final String jeiCategory;
        private Class<INPUT> inputClass;
        private Class<OUTPUT> outputClass;
        private Class<RECIPE> recipeClass;
        
        public static Iterable<Recipe> values() {
            return Recipe.values;
        }
        
        private Recipe(final BlockStateMachine.MachineType type, final Class<INPUT> input, final Class<OUTPUT> output, final Class<RECIPE> recipe) {
            this(type.getBlockName(), input, output, recipe);
        }
        
        private Recipe(final String name, final Class<INPUT> input, final Class<OUTPUT> output, final Class<RECIPE> recipe) {
            this.recipes = new HashMap<INPUT, RECIPE>();
            this.recipeName = name;
            this.jeiCategory = "mekanism." + this.recipeName.toLowerCase(Locale.ROOT);
            this.inputClass = input;
            this.outputClass = output;
            this.recipeClass = recipe;
            Recipe.values.add(this);
        }
        
        public void put(@Nonnull final RECIPE recipe) {
            this.recipes.put(((MachineRecipe<INPUT, OUTPUT, RECIPE>)recipe).getInput(), recipe);
        }
        
        public void remove(@Nonnull final RECIPE recipe) {
            this.recipes.remove(((MachineRecipe<Object, OUTPUT, RECIPE>)recipe).getInput());
        }
        
        public String getRecipeName() {
            return this.recipeName;
        }
        
        @Nonnull
        public String getJEICategory() {
            return this.jeiCategory;
        }
        
        @Nullable
        public INPUT createInput(final NBTTagCompound nbtTags) {
            try {
                final INPUT input = this.inputClass.newInstance();
                input.load(nbtTags);
                return input;
            }
            catch (final Exception e) {
                return null;
            }
        }
        
        @Nullable
        public RECIPE createRecipe(final INPUT input, final NBTTagCompound nbtTags) {
            try {
                final OUTPUT output = this.outputClass.newInstance();
                output.load(nbtTags);
                try {
                    final Constructor<RECIPE> construct = this.recipeClass.getDeclaredConstructor(this.inputClass, this.outputClass);
                    return construct.newInstance(input, output);
                }
                catch (final Exception e) {
                    final Constructor<RECIPE> construct2 = this.recipeClass.getDeclaredConstructor(this.inputClass, this.outputClass, NBTTagCompound.class);
                    return construct2.newInstance(input, output, nbtTags);
                }
            }
            catch (final Exception e2) {
                return null;
            }
        }
        
        public boolean containsRecipe(final ItemStack input) {
            for (final Map.Entry<INPUT, RECIPE> entry : this.recipes.entrySet()) {
                if (entry.getKey() instanceof ItemStackInput) {
                    final ItemStack stack = ((ItemStackInput)entry.getKey()).ingredient;
                    if (StackUtils.equalsWildcard(stack, input)) {
                        return true;
                    }
                    continue;
                }
                else if (entry.getKey() instanceof FluidInput) {
                    if (((FluidInput)entry.getKey()).ingredient.isFluidEqual(input)) {
                        return true;
                    }
                    continue;
                }
                else {
                    if (!(entry.getKey() instanceof AdvancedMachineInput)) {
                        continue;
                    }
                    final ItemStack stack = ((AdvancedMachineInput)entry.getKey()).itemStack;
                    if (StackUtils.equalsWildcard(stack, input)) {
                        return true;
                    }
                    continue;
                }
            }
            return false;
        }
        
        public boolean containsRecipe(final Fluid input) {
            for (final Map.Entry<INPUT, RECIPE> entry : this.recipes.entrySet()) {
                if (entry.getKey() instanceof FluidInput && ((FluidInput)entry.getKey()).ingredient.getFluid() == input) {
                    return true;
                }
            }
            return false;
        }
        
        public boolean containsRecipe(final Gas input) {
            for (final Map.Entry<INPUT, RECIPE> entry : this.recipes.entrySet()) {
                Gas toCheck = null;
                if (entry.getKey() instanceof GasInput) {
                    toCheck = ((GasInput)entry.getKey()).ingredient.getGas();
                }
                else if (entry.getKey() instanceof AdvancedMachineInput) {
                    toCheck = ((AdvancedMachineInput)entry.getKey()).gasType;
                }
                if (toCheck == input) {
                    return true;
                }
            }
            return false;
        }
        
        public Class<RECIPE> getRecipeClass() {
            return this.recipeClass;
        }
        
        @Nonnull
        public HashMap<INPUT, RECIPE> get() {
            return this.recipes;
        }
        
        static {
            Recipe.values = new ArrayList<Recipe>();
            ENERGIZED_SMELTER = new Recipe<ItemStackInput, ItemStackOutput, SmeltingRecipe>(BlockStateMachine.MachineType.ENERGIZED_SMELTER, ItemStackInput.class, ItemStackOutput.class, SmeltingRecipe.class);
            ENRICHMENT_CHAMBER = new Recipe<ItemStackInput, ItemStackOutput, EnrichmentRecipe>(BlockStateMachine.MachineType.ENRICHMENT_CHAMBER, ItemStackInput.class, ItemStackOutput.class, EnrichmentRecipe.class);
            OSMIUM_COMPRESSOR = new Recipe<AdvancedMachineInput, ItemStackOutput, OsmiumCompressorRecipe>(BlockStateMachine.MachineType.OSMIUM_COMPRESSOR, AdvancedMachineInput.class, ItemStackOutput.class, OsmiumCompressorRecipe.class);
            COMBINER = new Recipe<DoubleMachineInput, ItemStackOutput, CombinerRecipe>(BlockStateMachine.MachineType.COMBINER, DoubleMachineInput.class, ItemStackOutput.class, CombinerRecipe.class);
            CRUSHER = new Recipe<ItemStackInput, ItemStackOutput, CrusherRecipe>(BlockStateMachine.MachineType.CRUSHER, ItemStackInput.class, ItemStackOutput.class, CrusherRecipe.class);
            PURIFICATION_CHAMBER = new Recipe<AdvancedMachineInput, ItemStackOutput, PurificationRecipe>(BlockStateMachine.MachineType.PURIFICATION_CHAMBER, AdvancedMachineInput.class, ItemStackOutput.class, PurificationRecipe.class);
            METALLURGIC_INFUSER = new Recipe<InfusionInput, ItemStackOutput, MetallurgicInfuserRecipe>(BlockStateMachine.MachineType.METALLURGIC_INFUSER, InfusionInput.class, ItemStackOutput.class, MetallurgicInfuserRecipe.class);
            CHEMICAL_INFUSER = new Recipe<ChemicalPairInput, GasOutput, ChemicalInfuserRecipe>(BlockStateMachine.MachineType.CHEMICAL_INFUSER, ChemicalPairInput.class, GasOutput.class, ChemicalInfuserRecipe.class);
            CHEMICAL_OXIDIZER = new Recipe<ItemStackInput, GasOutput, OxidationRecipe>(BlockStateMachine.MachineType.CHEMICAL_OXIDIZER, ItemStackInput.class, GasOutput.class, OxidationRecipe.class);
            CHEMICAL_INJECTION_CHAMBER = new Recipe<AdvancedMachineInput, ItemStackOutput, InjectionRecipe>(BlockStateMachine.MachineType.CHEMICAL_INJECTION_CHAMBER, AdvancedMachineInput.class, ItemStackOutput.class, InjectionRecipe.class);
            ELECTROLYTIC_SEPARATOR = new Recipe<FluidInput, ChemicalPairOutput, SeparatorRecipe>(BlockStateMachine.MachineType.ELECTROLYTIC_SEPARATOR, FluidInput.class, ChemicalPairOutput.class, SeparatorRecipe.class);
            PRECISION_SAWMILL = new Recipe<ItemStackInput, ChanceOutput, SawmillRecipe>(BlockStateMachine.MachineType.PRECISION_SAWMILL, ItemStackInput.class, ChanceOutput.class, SawmillRecipe.class);
            CHEMICAL_DISSOLUTION_CHAMBER = new Recipe<ItemStackInput, GasOutput, DissolutionRecipe>(BlockStateMachine.MachineType.CHEMICAL_DISSOLUTION_CHAMBER, ItemStackInput.class, GasOutput.class, DissolutionRecipe.class);
            CHEMICAL_WASHER = new Recipe<GasInput, GasOutput, WasherRecipe>(BlockStateMachine.MachineType.CHEMICAL_WASHER, GasInput.class, GasOutput.class, WasherRecipe.class);
            CHEMICAL_CRYSTALLIZER = new Recipe<GasInput, ItemStackOutput, CrystallizerRecipe>(BlockStateMachine.MachineType.CHEMICAL_CRYSTALLIZER, GasInput.class, ItemStackOutput.class, CrystallizerRecipe.class);
            PRESSURIZED_REACTION_CHAMBER = new Recipe<PressurizedInput, PressurizedOutput, PressurizedRecipe>(BlockStateMachine.MachineType.PRESSURIZED_REACTION_CHAMBER, PressurizedInput.class, PressurizedOutput.class, PressurizedRecipe.class);
            AMBIENT_ACCUMULATOR = new Recipe<IntegerInput, GasOutput, AmbientGasRecipe>(BlockStateMachine.MachineType.AMBIENT_ACCUMULATOR, IntegerInput.class, GasOutput.class, AmbientGasRecipe.class);
            THERMAL_EVAPORATION_PLANT = new Recipe<FluidInput, FluidOutput, ThermalEvaporationRecipe>("ThermalEvaporationPlant", FluidInput.class, FluidOutput.class, ThermalEvaporationRecipe.class);
            SOLAR_NEUTRON_ACTIVATOR = new Recipe<GasInput, GasOutput, SolarNeutronRecipe>(BlockStateMachine.MachineType.SOLAR_NEUTRON_ACTIVATOR, GasInput.class, GasOutput.class, SolarNeutronRecipe.class);
            Recipe.values = (List<Recipe>)ImmutableList.copyOf((Collection)Recipe.values);
        }
    }
}
