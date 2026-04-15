// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import java.util.function.Consumer;
import java.util.Arrays;
import java.util.ArrayList;
import mekanism.common.tile.TileEntityFuelwoodHeater;
import mekanism.common.tile.TileEntityFormulaicAssemblicator;
import mekanism.common.tile.TileEntityResistiveHeater;
import mekanism.common.tile.TileEntityOredictionificator;
import mekanism.common.tile.TileEntityAmbientAccumulator;
import mekanism.common.tile.TileEntitySolarNeutronActivator;
import mekanism.common.tile.TileEntityQuantumEntangloporter;
import mekanism.common.tile.TileEntityLaserTractorBeam;
import mekanism.common.tile.TileEntityLaserAmplifier;
import mekanism.common.tile.TileEntityLaser;
import mekanism.common.tile.TileEntityFluidicPlenisher;
import mekanism.common.tile.TileEntityFluidTank;
import mekanism.common.tile.TileEntityPRC;
import mekanism.common.tile.TileEntitySeismicVibrator;
import mekanism.common.tile.TileEntityChemicalCrystallizer;
import mekanism.common.tile.TileEntityChemicalWasher;
import mekanism.common.tile.TileEntityChemicalDissolutionChamber;
import mekanism.common.tile.TileEntityPrecisionSawmill;
import mekanism.common.tile.TileEntityElectrolyticSeparator;
import mekanism.common.tile.TileEntityChemicalInjectionChamber;
import mekanism.common.tile.TileEntityChemicalInfuser;
import mekanism.common.tile.TileEntityChemicalOxidizer;
import mekanism.common.tile.TileEntityRotaryCondensentrator;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.common.tile.TileEntityChargepad;
import mekanism.common.tile.TileEntityPersonalChest;
import mekanism.common.tile.TileEntityElectricPump;
import mekanism.common.tile.TileEntityTeleporter;
import mekanism.common.tile.TileEntityEnergizedSmelter;
import mekanism.common.tile.TileEntityPurificationChamber;
import mekanism.common.tile.TileEntityMetallurgicInfuser;
import mekanism.common.tile.TileEntityEliteFactory;
import mekanism.common.tile.TileEntityAdvancedFactory;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.tile.TileEntityDigitalMiner;
import mekanism.common.tile.TileEntityCrusher;
import mekanism.common.tile.TileEntityCombiner;
import mekanism.common.tile.TileEntityOsmiumCompressor;
import mekanism.common.tile.TileEntityEnrichmentChamber;
import java.util.Locale;
import mekanism.common.util.LangUtils;
import mekanism.common.config.MekanismConfig;
import net.minecraft.item.ItemStack;
import java.util.List;
import mekanism.common.tier.FactoryTier;
import net.minecraft.util.EnumFacing;
import java.util.function.Predicate;
import net.minecraft.tileentity.TileEntity;
import java.util.function.Supplier;
import mekanism.common.base.IBlockType;
import net.minecraft.util.IStringSerializable;
import mekanism.common.MekanismBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockMachine;
import mekanism.common.base.IFactory;
import mekanism.common.tier.BaseTier;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyBool;
import net.minecraftforge.common.property.ExtendedBlockState;

public class BlockStateMachine extends ExtendedBlockState
{
    public static final PropertyBool activeProperty;
    public static final PropertyEnum<BaseTier> tierProperty;
    public static final PropertyEnum<IFactory.RecipeType> recipeProperty;
    
    public BlockStateMachine(final BlockMachine block, final PropertyEnum<?> typeProperty) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateFacing.facingProperty, (IProperty)typeProperty, (IProperty)BlockStateMachine.activeProperty, (IProperty)BlockStateMachine.tierProperty, (IProperty)BlockStateMachine.recipeProperty }, new IUnlistedProperty[0]);
    }
    
    static {
        activeProperty = PropertyBool.func_177716_a("active");
        tierProperty = PropertyEnum.func_177709_a("tier", (Class)BaseTier.class);
        recipeProperty = PropertyEnum.func_177709_a("recipe", (Class)IFactory.RecipeType.class);
    }
    
    public enum MachineBlock
    {
        MACHINE_BLOCK_1, 
        MACHINE_BLOCK_2, 
        MACHINE_BLOCK_3;
        
        PropertyEnum<MachineType> machineTypeProperty;
        
        public PropertyEnum<MachineType> getProperty() {
            if (this.machineTypeProperty == null) {
                this.machineTypeProperty = (PropertyEnum<MachineType>)PropertyEnum.func_177708_a("type", (Class)MachineType.class, input -> input != null && input.typeBlock == this && input.isValidMachine());
            }
            return this.machineTypeProperty;
        }
        
        public Block getBlock() {
            switch (this) {
                case MACHINE_BLOCK_1: {
                    return MekanismBlocks.MachineBlock;
                }
                case MACHINE_BLOCK_2: {
                    return MekanismBlocks.MachineBlock2;
                }
                case MACHINE_BLOCK_3: {
                    return MekanismBlocks.MachineBlock3;
                }
                default: {
                    return null;
                }
            }
        }
    }
    
    public enum MachineType implements IStringSerializable, IBlockType
    {
        ENRICHMENT_CHAMBER(MachineBlock.MACHINE_BLOCK_1, 0, "EnrichmentChamber", 3, (Supplier<TileEntity>)TileEntityEnrichmentChamber::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        OSMIUM_COMPRESSOR(MachineBlock.MACHINE_BLOCK_1, 1, "OsmiumCompressor", 4, (Supplier<TileEntity>)TileEntityOsmiumCompressor::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        COMBINER(MachineBlock.MACHINE_BLOCK_1, 2, "Combiner", 5, (Supplier<TileEntity>)TileEntityCombiner::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        CRUSHER(MachineBlock.MACHINE_BLOCK_1, 3, "Crusher", 6, (Supplier<TileEntity>)TileEntityCrusher::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        DIGITAL_MINER(MachineBlock.MACHINE_BLOCK_1, 4, "DigitalMiner", 2, (Supplier<TileEntity>)TileEntityDigitalMiner::new, true, true, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        BASIC_FACTORY(MachineBlock.MACHINE_BLOCK_1, 5, "Factory", 11, (Supplier<TileEntity>)TileEntityFactory::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true, FactoryTier.BASIC), 
        ADVANCED_FACTORY(MachineBlock.MACHINE_BLOCK_1, 6, "Factory", 11, (Supplier<TileEntity>)TileEntityAdvancedFactory::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true, FactoryTier.ADVANCED), 
        ELITE_FACTORY(MachineBlock.MACHINE_BLOCK_1, 7, "Factory", 11, (Supplier<TileEntity>)TileEntityEliteFactory::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true, FactoryTier.ELITE), 
        METALLURGIC_INFUSER(MachineBlock.MACHINE_BLOCK_1, 8, "MetallurgicInfuser", 12, (Supplier<TileEntity>)TileEntityMetallurgicInfuser::new, true, true, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        PURIFICATION_CHAMBER(MachineBlock.MACHINE_BLOCK_1, 9, "PurificationChamber", 15, (Supplier<TileEntity>)TileEntityPurificationChamber::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        ENERGIZED_SMELTER(MachineBlock.MACHINE_BLOCK_1, 10, "EnergizedSmelter", 16, (Supplier<TileEntity>)TileEntityEnergizedSmelter::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        TELEPORTER(MachineBlock.MACHINE_BLOCK_1, 11, "Teleporter", 13, (Supplier<TileEntity>)TileEntityTeleporter::new, true, false, false, BlockStateUtils.NO_ROTATION, false), 
        ELECTRIC_PUMP(MachineBlock.MACHINE_BLOCK_1, 12, "ElectricPump", 17, (Supplier<TileEntity>)TileEntityElectricPump::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        PERSONAL_CHEST(MachineBlock.MACHINE_BLOCK_1, 13, "PersonalChest", 19, (Supplier<TileEntity>)TileEntityPersonalChest::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        CHARGEPAD(MachineBlock.MACHINE_BLOCK_1, 14, "Chargepad", -1, (Supplier<TileEntity>)TileEntityChargepad::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        LOGISTICAL_SORTER(MachineBlock.MACHINE_BLOCK_1, 15, "LogisticalSorter", 59, (Supplier<TileEntity>)TileEntityLogisticalSorter::new, false, true, false, BlockStateUtils.ALL_FACINGS, true), 
        ROTARY_CONDENSENTRATOR(MachineBlock.MACHINE_BLOCK_2, 0, "RotaryCondensentrator", 7, (Supplier<TileEntity>)TileEntityRotaryCondensentrator::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, false), 
        CHEMICAL_OXIDIZER(MachineBlock.MACHINE_BLOCK_2, 1, "ChemicalOxidizer", 29, (Supplier<TileEntity>)TileEntityChemicalOxidizer::new, true, true, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        CHEMICAL_INFUSER(MachineBlock.MACHINE_BLOCK_2, 2, "ChemicalInfuser", 30, (Supplier<TileEntity>)TileEntityChemicalInfuser::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        CHEMICAL_INJECTION_CHAMBER(MachineBlock.MACHINE_BLOCK_2, 3, "ChemicalInjectionChamber", 31, (Supplier<TileEntity>)TileEntityChemicalInjectionChamber::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        ELECTROLYTIC_SEPARATOR(MachineBlock.MACHINE_BLOCK_2, 4, "ElectrolyticSeparator", 32, (Supplier<TileEntity>)TileEntityElectrolyticSeparator::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        PRECISION_SAWMILL(MachineBlock.MACHINE_BLOCK_2, 5, "PrecisionSawmill", 34, (Supplier<TileEntity>)TileEntityPrecisionSawmill::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        CHEMICAL_DISSOLUTION_CHAMBER(MachineBlock.MACHINE_BLOCK_2, 6, "ChemicalDissolutionChamber", 35, (Supplier<TileEntity>)TileEntityChemicalDissolutionChamber::new, true, true, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        CHEMICAL_WASHER(MachineBlock.MACHINE_BLOCK_2, 7, "ChemicalWasher", 36, (Supplier<TileEntity>)TileEntityChemicalWasher::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        CHEMICAL_CRYSTALLIZER(MachineBlock.MACHINE_BLOCK_2, 8, "ChemicalCrystallizer", 37, (Supplier<TileEntity>)TileEntityChemicalCrystallizer::new, true, true, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        SEISMIC_VIBRATOR(MachineBlock.MACHINE_BLOCK_2, 9, "SeismicVibrator", 39, (Supplier<TileEntity>)TileEntitySeismicVibrator::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        PRESSURIZED_REACTION_CHAMBER(MachineBlock.MACHINE_BLOCK_2, 10, "PressurizedReactionChamber", 40, (Supplier<TileEntity>)TileEntityPRC::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        FLUID_TANK(MachineBlock.MACHINE_BLOCK_2, 11, "FluidTank", 41, (Supplier<TileEntity>)TileEntityFluidTank::new, false, true, false, BlockStateUtils.NO_ROTATION, true), 
        FLUIDIC_PLENISHER(MachineBlock.MACHINE_BLOCK_2, 12, "FluidicPlenisher", 42, (Supplier<TileEntity>)TileEntityFluidicPlenisher::new, true, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        LASER(MachineBlock.MACHINE_BLOCK_2, 13, "Laser", -1, (Supplier<TileEntity>)TileEntityLaser::new, true, true, false, BlockStateUtils.ALL_FACINGS, false), 
        LASER_AMPLIFIER(MachineBlock.MACHINE_BLOCK_2, 14, "LaserAmplifier", 44, (Supplier<TileEntity>)TileEntityLaserAmplifier::new, false, true, false, BlockStateUtils.ALL_FACINGS, true), 
        LASER_TRACTOR_BEAM(MachineBlock.MACHINE_BLOCK_2, 15, "LaserTractorBeam", 45, (Supplier<TileEntity>)TileEntityLaserTractorBeam::new, false, true, false, BlockStateUtils.ALL_FACINGS, true), 
        QUANTUM_ENTANGLOPORTER(MachineBlock.MACHINE_BLOCK_3, 0, "QuantumEntangloporter", 46, (Supplier<TileEntity>)TileEntityQuantumEntangloporter::new, true, false, false, BlockStateUtils.ALL_FACINGS, false), 
        SOLAR_NEUTRON_ACTIVATOR(MachineBlock.MACHINE_BLOCK_3, 1, "SolarNeutronActivator", 47, (Supplier<TileEntity>)TileEntitySolarNeutronActivator::new, false, true, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        AMBIENT_ACCUMULATOR(MachineBlock.MACHINE_BLOCK_3, 2, "AmbientAccumulator", 48, (Supplier<TileEntity>)TileEntityAmbientAccumulator::new, true, false, false, BlockStateUtils.NO_ROTATION, true), 
        OREDICTIONIFICATOR(MachineBlock.MACHINE_BLOCK_3, 3, "Oredictionificator", 52, (Supplier<TileEntity>)TileEntityOredictionificator::new, false, false, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        RESISTIVE_HEATER(MachineBlock.MACHINE_BLOCK_3, 4, "ResistiveHeater", 53, (Supplier<TileEntity>)TileEntityResistiveHeater::new, true, false, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        FORMULAIC_ASSEMBLICATOR(MachineBlock.MACHINE_BLOCK_3, 5, "FormulaicAssemblicator", 56, (Supplier<TileEntity>)TileEntityFormulaicAssemblicator::new, true, false, true, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true), 
        FUELWOOD_HEATER(MachineBlock.MACHINE_BLOCK_3, 6, "FuelwoodHeater", 58, (Supplier<TileEntity>)TileEntityFuelwoodHeater::new, false, false, false, (Predicate<EnumFacing>)EnumFacing.Plane.HORIZONTAL, true);
        
        public MachineBlock typeBlock;
        public int meta;
        public String blockName;
        public int guiId;
        public Supplier<TileEntity> tileEntitySupplier;
        public boolean isElectric;
        public boolean hasModel;
        public boolean supportsUpgrades;
        public Predicate<EnumFacing> facingPredicate;
        public boolean activable;
        public FactoryTier factoryTier;
        private static final List<MachineType> VALID_MACHINES;
        
        private MachineType(final MachineBlock block, final int m, final String name, final int gui, final Supplier<TileEntity> tileClass, final boolean electric, final boolean model, final boolean upgrades, final Predicate<EnumFacing> predicate, final boolean hasActiveTexture) {
            this(block, m, name, gui, tileClass, electric, model, upgrades, predicate, hasActiveTexture, null);
        }
        
        private MachineType(final MachineBlock block, final int m, final String name, final int gui, final Supplier<TileEntity> tileClass, final boolean electric, final boolean model, final boolean upgrades, final Predicate<EnumFacing> predicate, final boolean hasActiveTexture, final FactoryTier factoryTier) {
            this.typeBlock = block;
            this.meta = m;
            this.blockName = name;
            this.guiId = gui;
            this.tileEntitySupplier = tileClass;
            this.isElectric = electric;
            this.hasModel = model;
            this.supportsUpgrades = upgrades;
            this.facingPredicate = predicate;
            this.activable = hasActiveTexture;
            this.factoryTier = factoryTier;
        }
        
        public static List<MachineType> getValidMachines() {
            return MachineType.VALID_MACHINES;
        }
        
        public static MachineType get(final Block block, final int meta) {
            if (block instanceof BlockMachine) {
                return get(((BlockMachine)block).getMachineBlock(), meta);
            }
            return null;
        }
        
        public static MachineType get(final MachineBlock block, final int meta) {
            for (final MachineType type : values()) {
                if (type.meta == meta && type.typeBlock == block) {
                    return type;
                }
            }
            return null;
        }
        
        public static MachineType get(final ItemStack stack) {
            return get(Block.func_149634_a(stack.func_77973_b()), stack.func_77952_i());
        }
        
        public String getBlockName() {
            return this.blockName;
        }
        
        public boolean isEnabled() {
            return MekanismConfig.current().general.machinesManager.isEnabled(this);
        }
        
        public boolean isValidMachine() {
            return this != MachineType.AMBIENT_ACCUMULATOR;
        }
        
        public TileEntity create() {
            return (this.tileEntitySupplier != null) ? this.tileEntitySupplier.get() : null;
        }
        
        public double getUsage() {
            switch (this) {
                case ENRICHMENT_CHAMBER: {
                    return MekanismConfig.current().usage.enrichmentChamber.val();
                }
                case OSMIUM_COMPRESSOR: {
                    return MekanismConfig.current().usage.osmiumCompressor.val();
                }
                case COMBINER: {
                    return MekanismConfig.current().usage.combiner.val();
                }
                case CRUSHER: {
                    return MekanismConfig.current().usage.crusher.val();
                }
                case DIGITAL_MINER: {
                    return MekanismConfig.current().usage.digitalMiner.val();
                }
                case METALLURGIC_INFUSER: {
                    return MekanismConfig.current().usage.metallurgicInfuser.val();
                }
                case PURIFICATION_CHAMBER: {
                    return MekanismConfig.current().usage.purificationChamber.val();
                }
                case ENERGIZED_SMELTER: {
                    return MekanismConfig.current().usage.energizedSmelter.val();
                }
                case TELEPORTER: {
                    return 12500.0;
                }
                case ELECTRIC_PUMP: {
                    return MekanismConfig.current().usage.electricPump.val();
                }
                case PERSONAL_CHEST: {
                    return 30.0;
                }
                case CHARGEPAD: {
                    return 25.0;
                }
                case LOGISTICAL_SORTER: {
                    return 0.0;
                }
                case ROTARY_CONDENSENTRATOR: {
                    return MekanismConfig.current().usage.rotaryCondensentrator.val();
                }
                case CHEMICAL_OXIDIZER: {
                    return MekanismConfig.current().usage.oxidationChamber.val();
                }
                case CHEMICAL_INFUSER: {
                    return MekanismConfig.current().usage.chemicalInfuser.val();
                }
                case CHEMICAL_INJECTION_CHAMBER: {
                    return MekanismConfig.current().usage.chemicalInjectionChamber.val();
                }
                case ELECTROLYTIC_SEPARATOR: {
                    return MekanismConfig.current().general.FROM_H2.val() * 2.0;
                }
                case PRECISION_SAWMILL: {
                    return MekanismConfig.current().usage.precisionSawmill.val();
                }
                case CHEMICAL_DISSOLUTION_CHAMBER: {
                    return MekanismConfig.current().usage.chemicalDissolutionChamber.val();
                }
                case CHEMICAL_WASHER: {
                    return MekanismConfig.current().usage.chemicalWasher.val();
                }
                case CHEMICAL_CRYSTALLIZER: {
                    return MekanismConfig.current().usage.chemicalCrystallizer.val();
                }
                case SEISMIC_VIBRATOR: {
                    return MekanismConfig.current().usage.seismicVibrator.val();
                }
                case PRESSURIZED_REACTION_CHAMBER: {
                    return MekanismConfig.current().usage.pressurizedReactionBase.val();
                }
                case FLUID_TANK: {
                    return 0.0;
                }
                case FLUIDIC_PLENISHER: {
                    return MekanismConfig.current().usage.fluidicPlenisher.val();
                }
                case LASER: {
                    return MekanismConfig.current().usage.laser.val();
                }
                case LASER_AMPLIFIER: {
                    return 0.0;
                }
                case LASER_TRACTOR_BEAM: {
                    return 0.0;
                }
                case QUANTUM_ENTANGLOPORTER: {
                    return 0.0;
                }
                case SOLAR_NEUTRON_ACTIVATOR: {
                    return 0.0;
                }
                case AMBIENT_ACCUMULATOR: {
                    return 0.0;
                }
                case RESISTIVE_HEATER: {
                    return 100.0;
                }
                case FORMULAIC_ASSEMBLICATOR: {
                    return MekanismConfig.current().usage.formulaicAssemblicator.val();
                }
                default: {
                    return 0.0;
                }
            }
        }
        
        private double getConfigStorage() {
            switch (this) {
                case ENRICHMENT_CHAMBER: {
                    return MekanismConfig.current().storage.enrichmentChamber.val();
                }
                case OSMIUM_COMPRESSOR: {
                    return MekanismConfig.current().storage.osmiumCompressor.val();
                }
                case COMBINER: {
                    return MekanismConfig.current().storage.combiner.val();
                }
                case CRUSHER: {
                    return MekanismConfig.current().storage.crusher.val();
                }
                case DIGITAL_MINER: {
                    return MekanismConfig.current().storage.digitalMiner.val();
                }
                case METALLURGIC_INFUSER: {
                    return MekanismConfig.current().storage.metallurgicInfuser.val();
                }
                case PURIFICATION_CHAMBER: {
                    return MekanismConfig.current().storage.purificationChamber.val();
                }
                case ENERGIZED_SMELTER: {
                    return MekanismConfig.current().storage.energizedSmelter.val();
                }
                case TELEPORTER: {
                    return MekanismConfig.current().storage.teleporter.val();
                }
                case ELECTRIC_PUMP: {
                    return MekanismConfig.current().storage.electricPump.val();
                }
                case CHARGEPAD: {
                    return MekanismConfig.current().storage.chargePad.val();
                }
                case ROTARY_CONDENSENTRATOR: {
                    return MekanismConfig.current().storage.rotaryCondensentrator.val();
                }
                case CHEMICAL_OXIDIZER: {
                    return MekanismConfig.current().storage.oxidationChamber.val();
                }
                case CHEMICAL_INFUSER: {
                    return MekanismConfig.current().storage.chemicalInfuser.val();
                }
                case CHEMICAL_INJECTION_CHAMBER: {
                    return MekanismConfig.current().storage.chemicalInjectionChamber.val();
                }
                case ELECTROLYTIC_SEPARATOR: {
                    return MekanismConfig.current().storage.electrolyticSeparator.val();
                }
                case PRECISION_SAWMILL: {
                    return MekanismConfig.current().storage.precisionSawmill.val();
                }
                case CHEMICAL_DISSOLUTION_CHAMBER: {
                    return MekanismConfig.current().storage.chemicalDissolutionChamber.val();
                }
                case CHEMICAL_WASHER: {
                    return MekanismConfig.current().storage.chemicalWasher.val();
                }
                case CHEMICAL_CRYSTALLIZER: {
                    return MekanismConfig.current().storage.chemicalCrystallizer.val();
                }
                case SEISMIC_VIBRATOR: {
                    return MekanismConfig.current().storage.seismicVibrator.val();
                }
                case PRESSURIZED_REACTION_CHAMBER: {
                    return MekanismConfig.current().storage.pressurizedReactionBase.val();
                }
                case FLUIDIC_PLENISHER: {
                    return MekanismConfig.current().storage.fluidicPlenisher.val();
                }
                case LASER: {
                    return MekanismConfig.current().storage.laser.val();
                }
                case FORMULAIC_ASSEMBLICATOR: {
                    return MekanismConfig.current().storage.formulaicAssemblicator.val();
                }
                default: {
                    return 400.0 * this.getUsage();
                }
            }
        }
        
        public double getStorage() {
            return Math.max(this.getConfigStorage(), this.getUsage());
        }
        
        public String getDescription() {
            return LangUtils.localize("tooltip." + this.blockName);
        }
        
        public ItemStack getStack() {
            return new ItemStack(this.typeBlock.getBlock(), 1, this.meta);
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Override
        public String toString() {
            return this.func_176610_l();
        }
        
        public boolean canRotateTo(final EnumFacing side) {
            return this.facingPredicate.test(side);
        }
        
        public boolean hasRotations() {
            return !this.facingPredicate.equals(BlockStateUtils.NO_ROTATION);
        }
        
        public boolean hasActiveTexture() {
            return this.activable;
        }
        
        public boolean isFactory() {
            return this.factoryTier != null;
        }
        
        static {
            VALID_MACHINES = new ArrayList<MachineType>();
            Arrays.stream(values()).filter(MachineType::isValidMachine).forEach(MachineType.VALID_MACHINES::add);
        }
    }
    
    public static class MachineBlockStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            final BlockMachine block = (BlockMachine)state.func_177230_c();
            final MachineType type = (MachineType)state.func_177229_b((IProperty)block.getTypeProperty());
            final StringBuilder builder = new StringBuilder();
            String nameOverride = null;
            if (type.hasActiveTexture()) {
                builder.append(BlockStateMachine.activeProperty.func_177701_a());
                builder.append("=");
                builder.append(state.func_177229_b((IProperty)BlockStateMachine.activeProperty));
            }
            if (type.hasRotations()) {
                EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockStateFacing.facingProperty);
                if (!type.canRotateTo(facing)) {
                    facing = EnumFacing.NORTH;
                }
                if (builder.length() > 0) {
                    builder.append(",");
                }
                builder.append(BlockStateFacing.facingProperty.func_177701_a());
                builder.append("=");
                builder.append(facing.func_176610_l());
            }
            if (type == MachineType.BASIC_FACTORY || type == MachineType.ADVANCED_FACTORY || type == MachineType.ELITE_FACTORY) {
                final IFactory.RecipeType recipe = (IFactory.RecipeType)state.func_177229_b((IProperty)BlockStateMachine.recipeProperty);
                nameOverride = type.func_176610_l() + "_" + recipe.func_176610_l();
            }
            if (builder.length() == 0) {
                builder.append("normal");
            }
            final ResourceLocation baseLocation = new ResourceLocation("mekanism", (nameOverride != null) ? nameOverride : type.func_176610_l());
            return new ModelResourceLocation(baseLocation, builder.toString());
        }
    }
}
