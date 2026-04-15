// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.common.config.Configuration;
import mekanism.generators.common.block.states.BlockStateGenerator;
import mekanism.common.config.options.IntSetOption;
import mekanism.common.config.options.IntOption;
import mekanism.common.config.options.DoubleOption;

public class GeneratorsConfig extends BaseConfig
{
    public final DoubleOption advancedSolarGeneration;
    public final DoubleOption bioGeneration;
    public final DoubleOption heatGeneration;
    public final DoubleOption heatGenerationLava;
    public final DoubleOption heatGenerationNether;
    public final DoubleOption solarGeneration;
    public final IntOption turbineBladesPerCoil;
    public final DoubleOption turbineVentGasFlow;
    public final DoubleOption turbineDisperserGasFlow;
    public final IntOption condenserRate;
    public final DoubleOption energyPerFusionFuel;
    public final DoubleOption windGenerationMin;
    public final DoubleOption windGenerationMax;
    public final IntOption windGenerationMinY;
    public final IntOption windGenerationMaxY;
    public final IntSetOption windGenerationDimBlacklist;
    public TypeConfigManager<BlockStateGenerator.GeneratorType> generatorsManager;
    
    public GeneratorsConfig() {
        this.advancedSolarGeneration = new DoubleOption(this, "generation", "AdvancedSolarGeneration", 300.0, "Peak output for the Advanced Solar Generator. Note: It can go higher than this value in some extreme environments.");
        this.bioGeneration = new DoubleOption(this, "generation", "BioGeneration", 350.0, "Amount of energy in Joules the Bio Generator produces per tick.");
        this.heatGeneration = new DoubleOption(this, "generation", "HeatGeneration", 150.0, "Amount of energy in Joules the Heat Generator produces per tick. (heatGenerationLava * heatGenerationLava) + heatGenerationNether");
        this.heatGenerationLava = new DoubleOption(this, "generation", "HeatGenerationLava", 5.0, "Multiplier of effectiveness of Lava in the Heat Generator.");
        this.heatGenerationNether = new DoubleOption(this, "generation", "HeatGenerationNether", 100.0, "Add this amount of Joules to the energy produced by a heat generator if it is in the Nether.");
        this.solarGeneration = new DoubleOption(this, "generation", "SolarGeneration", 50.0, "Peak output for the Solar Generator. Note: It can go higher than this value in some extreme environments.");
        this.turbineBladesPerCoil = new IntOption(this, "generation", "TurbineBladesPerCoil", 4, "The number of blades on each turbine coil per blade applied.");
        this.turbineVentGasFlow = new DoubleOption(this, "generation", "TurbineVentGasFlow", 16000.0, "The rate at which steam is vented into the turbine.");
        this.turbineDisperserGasFlow = new DoubleOption(this, "generation", "TurbineDisperserGasFlow", 640.0, "The rate at which steam is dispersed into the turbine.");
        this.condenserRate = new IntOption(this, "generation", "TurbineCondenserFlowRate", 32000, "The rate at which steam is condensed in the turbine.");
        this.energyPerFusionFuel = new DoubleOption(this, "generation", "EnergyPerFusionFuel", 5000000.0, "Affects the Injection Rate, Max Temp, and Ignition Temp.");
        this.windGenerationMin = new DoubleOption(this, "generation", "WindGenerationMin", 60.0, "Minimum base generation value of the Wind Generator.");
        this.windGenerationMax = new DoubleOption(this, "generation", "WindGenerationMax", 480.0, "Maximum base generation value of the Wind Generator.");
        this.windGenerationMinY = new IntOption(this, "generation", "WindGenerationMinY", 24, "The minimum Y value that affects the Wind Generators Power generation.");
        this.windGenerationMaxY = new IntOption(this, "generation", "WindGenerationMaxY", 255, "The maximum Y value that affects the Wind Generators Power generation.");
        this.windGenerationDimBlacklist = new IntSetOption(this, "generation", "WindGenerationDimBlacklist", new int[0], "The list of dimension ids that the Wind Generator will not generate power in.");
        this.generatorsManager = new TypeConfigManager<BlockStateGenerator.GeneratorType>(this, "generators", BlockStateGenerator.GeneratorType.class, BlockStateGenerator.GeneratorType::getGeneratorsForConfig, BlockStateGenerator.GeneratorType::getBlockName);
    }
    
    @Override
    public void load(final Configuration config) {
        super.load(config);
        this.validate();
    }
    
    @Override
    public void read(final ByteBuf config) {
        super.read(config);
        this.validate();
    }
    
    private void validate() {
        this.windGenerationMaxY.set(Math.max(this.windGenerationMinY.val() + 1, this.windGenerationMaxY.val()));
    }
}
