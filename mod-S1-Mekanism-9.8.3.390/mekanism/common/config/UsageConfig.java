// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import mekanism.common.config.options.IntOption;
import mekanism.common.config.options.DoubleOption;

public class UsageConfig extends BaseConfig
{
    public final DoubleOption enrichmentChamber;
    public final DoubleOption osmiumCompressor;
    public final DoubleOption combiner;
    public final DoubleOption crusher;
    public final DoubleOption metallurgicInfuser;
    public final DoubleOption purificationChamber;
    public final DoubleOption energizedSmelter;
    public final DoubleOption digitalMiner;
    public final DoubleOption electricPump;
    public final DoubleOption rotaryCondensentrator;
    public final DoubleOption oxidationChamber;
    public final DoubleOption chemicalInfuser;
    public final DoubleOption chemicalInjectionChamber;
    public final DoubleOption precisionSawmill;
    public final DoubleOption chemicalDissolutionChamber;
    public final DoubleOption chemicalWasher;
    public final DoubleOption chemicalCrystallizer;
    public final DoubleOption seismicVibrator;
    public final DoubleOption pressurizedReactionBase;
    public final DoubleOption fluidicPlenisher;
    public final DoubleOption laser;
    public final DoubleOption heavyWaterElectrolysis;
    public final DoubleOption formulaicAssemblicator;
    public final IntOption teleporterBase;
    public final IntOption teleporterDistance;
    public final IntOption teleporterDimensionPenalty;
    
    public UsageConfig() {
        this.enrichmentChamber = new DoubleOption(this, "usage", "EnrichmentChamberUsage", 50.0, "Energy per operation tick (Joules).");
        this.osmiumCompressor = new DoubleOption(this, "usage", "OsmiumCompressorUsage", 100.0, "Energy per operation tick (Joules).");
        this.combiner = new DoubleOption(this, "usage", "CombinerUsage", 50.0, "Energy per operation tick (Joules).");
        this.crusher = new DoubleOption(this, "usage", "CrusherUsage", 50.0, "Energy per operation tick (Joules).");
        this.metallurgicInfuser = new DoubleOption(this, "usage", "MetallurgicInfuserUsage", 50.0, "Energy per operation tick (Joules).");
        this.purificationChamber = new DoubleOption(this, "usage", "PurificationChamberUsage", 200.0, "Energy per operation tick (Joules).");
        this.energizedSmelter = new DoubleOption(this, "usage", "EnergizedSmelterUsage", 50.0, "Energy per operation tick (Joules).");
        this.digitalMiner = new DoubleOption(this, "usage", "DigitalMinerUsage", 100.0, "Energy per operation tick (Joules).");
        this.electricPump = new DoubleOption(this, "usage", "ElectricPumpUsage", 100.0, "Energy per operation tick (Joules).");
        this.rotaryCondensentrator = new DoubleOption(this, "usage", "RotaryCondensentratorUsage", 50.0, "Energy per operation tick (Joules).");
        this.oxidationChamber = new DoubleOption(this, "usage", "OxidationChamberUsage", 200.0, "Energy per operation tick (Joules).");
        this.chemicalInfuser = new DoubleOption(this, "usage", "ChemicalInfuserUsage", 200.0, "Energy per operation tick (Joules).");
        this.chemicalInjectionChamber = new DoubleOption(this, "usage", "ChemicalInjectionChamberUsage", 400.0, "Energy per operation tick (Joules).");
        this.precisionSawmill = new DoubleOption(this, "usage", "PrecisionSawmillUsage", 50.0, "Energy per operation tick (Joules).");
        this.chemicalDissolutionChamber = new DoubleOption(this, "usage", "ChemicalDissolutionChamberUsage", 400.0, "Energy per operation tick (Joules).");
        this.chemicalWasher = new DoubleOption(this, "usage", "ChemicalWasherUsage", 200.0, "Energy per operation tick (Joules).");
        this.chemicalCrystallizer = new DoubleOption(this, "usage", "ChemicalCrystallizerUsage", 400.0, "Energy per operation tick (Joules).");
        this.seismicVibrator = new DoubleOption(this, "usage", "SeismicVibratorUsage", 50.0, "Energy per operation tick (Joules).");
        this.pressurizedReactionBase = new DoubleOption(this, "usage", "PressurizedReactionBaseUsage", 5.0, "Energy per operation tick (Joules).");
        this.fluidicPlenisher = new DoubleOption(this, "usage", "FluidicPlenisherUsage", 100.0, "Energy per operation tick (Joules).");
        this.laser = new DoubleOption(this, "usage", "LaserUsage", 5000.0, "Energy per operation tick (Joules).");
        this.heavyWaterElectrolysis = new DoubleOption(this, "usage", "HeavyWaterElectrolysisUsage", 800.0, "Energy needed for one [recipe unit] of heavy water production (Joules).");
        this.formulaicAssemblicator = new DoubleOption(this, "usage", "FormulaicAssemblicatorUsage", 100.0, "Energy per operation tick (Joules).");
        this.teleporterBase = new IntOption(this, "usage", "TeleporterBaseUsage", 1000, "Base Joules cost for a teleportation.");
        this.teleporterDistance = new IntOption(this, "usage", "TeleporterDistanceUsage", 10, "Joules per unit of distance travelled during teleportation - sqrt(xDiff^2 + yDiff^2 + zDiff^2).");
        this.teleporterDimensionPenalty = new IntOption(this, "usage", "TeleporterDimensionPenalty", 10000, "Flat additional cost for interdimensional teleportation.");
    }
}
