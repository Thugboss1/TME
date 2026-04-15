// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.config;

import mekanism.common.config.options.DoubleOption;

public class StorageConfig extends BaseConfig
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
    public final DoubleOption chargePad;
    public final DoubleOption rotaryCondensentrator;
    public final DoubleOption oxidationChamber;
    public final DoubleOption chemicalInfuser;
    public final DoubleOption chemicalInjectionChamber;
    public final DoubleOption electrolyticSeparator;
    public final DoubleOption precisionSawmill;
    public final DoubleOption chemicalDissolutionChamber;
    public final DoubleOption chemicalWasher;
    public final DoubleOption chemicalCrystallizer;
    public final DoubleOption seismicVibrator;
    public final DoubleOption pressurizedReactionBase;
    public final DoubleOption fluidicPlenisher;
    public final DoubleOption laser;
    public final DoubleOption formulaicAssemblicator;
    public final DoubleOption teleporter;
    
    public StorageConfig() {
        this.enrichmentChamber = new DoubleOption(this, "storage", "EnrichmentChamberStorage", 20000.0, "Base energy storage (Joules).");
        this.osmiumCompressor = new DoubleOption(this, "storage", "OsmiumCompressorStorage", 80000.0, "Base energy storage (Joules).");
        this.combiner = new DoubleOption(this, "storage", "CombinerStorage", 40000.0, "Base energy storage (Joules).");
        this.crusher = new DoubleOption(this, "storage", "CrusherStorage", 20000.0, "Base energy storage (Joules).");
        this.metallurgicInfuser = new DoubleOption(this, "storage", "MetallurgicInfuserStorage", 20000.0, "Base energy storage (Joules).");
        this.purificationChamber = new DoubleOption(this, "storage", "PurificationChamberStorage", 80000.0, "Base energy storage (Joules).");
        this.energizedSmelter = new DoubleOption(this, "storage", "EnergizedSmelterStorage", 20000.0, "Base energy storage (Joules).");
        this.digitalMiner = new DoubleOption(this, "storage", "DigitalMinerStorage", 40000.0, "Base energy storage (Joules).");
        this.electricPump = new DoubleOption(this, "storage", "ElectricPumpStorage", 40000.0, "Base energy storage (Joules).");
        this.chargePad = new DoubleOption(this, "storage", "ChargePadStorage", 40000.0, "Base energy storage (Joules).");
        this.rotaryCondensentrator = new DoubleOption(this, "storage", "RotaryCondensentratorStorage", 20000.0, "Base energy storage (Joules).");
        this.oxidationChamber = new DoubleOption(this, "storage", "OxidationChamberStorage", 80000.0, "Base energy storage (Joules).");
        this.chemicalInfuser = new DoubleOption(this, "storage", "ChemicalInfuserStorage", 80000.0, "Base energy storage (Joules).");
        this.chemicalInjectionChamber = new DoubleOption(this, "storage", "ChemicalInjectionChamberStorage", 160000.0, "Base energy storage (Joules).");
        this.electrolyticSeparator = new DoubleOption(this, "storage", "ElectrolyticSeparatorStorage", 160000.0, "Base energy storage (Joules).");
        this.precisionSawmill = new DoubleOption(this, "storage", "PrecisionSawmillStorage", 20000.0, "Base energy storage (Joules).");
        this.chemicalDissolutionChamber = new DoubleOption(this, "storage", "ChemicalDissolutionChamberStorage", 160000.0, "Base energy storage (Joules).");
        this.chemicalWasher = new DoubleOption(this, "storage", "ChemicalWasherStorage", 80000.0, "Base energy storage (Joules).");
        this.chemicalCrystallizer = new DoubleOption(this, "storage", "ChemicalCrystallizerStorage", 160000.0, "Base energy storage (Joules).");
        this.seismicVibrator = new DoubleOption(this, "storage", "SeismicVibratorStorage", 20000.0, "Base energy storage (Joules).");
        this.pressurizedReactionBase = new DoubleOption(this, "storage", "PressurizedReactionBaseStorage", 2000.0, "Base energy storage (Joules).");
        this.fluidicPlenisher = new DoubleOption(this, "storage", "FluidicPlenisherStorage", 40000.0, "Base energy storage (Joules).");
        this.laser = new DoubleOption(this, "storage", "LaserStorage", 2000000.0, "Base energy storage (Joules).");
        this.formulaicAssemblicator = new DoubleOption(this, "storage", "FormulaicAssemblicatorStorage", 40000.0, "Base energy storage (Joules).");
        this.teleporter = new DoubleOption(this, "storage", "TeleporterStorage", 5000000.0, "Base energy storage (Joules).");
    }
}
