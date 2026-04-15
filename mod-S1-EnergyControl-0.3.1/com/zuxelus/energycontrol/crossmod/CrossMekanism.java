// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import com.zuxelus.energycontrol.hooks.MekanismHooks;
import net.minecraft.util.text.translation.I18n;
import mekanism.common.FluidSlot;
import mekanism.api.infuse.InfuseType;
import mekanism.common.tile.prefab.TileEntityMachine;
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;
import mekanism.common.recipe.inputs.FluidInput;
import mekanism.common.tile.TileEntityPRC;
import mekanism.common.tile.TileEntityFluidicPlenisher;
import mekanism.common.tile.TileEntityFuelwoodHeater;
import mekanism.common.tile.TileEntityFormulaicAssemblicator;
import mekanism.common.config.MekanismConfig;
import mekanism.common.util.UnitDisplayUtils;
import mekanism.common.tile.TileEntityLaser;
import mekanism.common.tile.TileEntityResistiveHeater;
import mekanism.common.tile.TileEntitySeismicVibrator;
import mekanism.common.tile.TileEntityPrecisionSawmill;
import mekanism.common.tile.TileEntityChargepad;
import mekanism.common.tile.TileEntityElectricPump;
import mekanism.common.tile.TileEntityTeleporter;
import mekanism.common.tile.TileEntityCombiner;
import mekanism.common.tile.prefab.TileEntityElectricMachine;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.tile.TileEntityEnergyCube;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import mekanism.common.InfuseStorage;
import net.minecraftforge.fluids.Fluid;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.GasTank;
import mekanism.common.tile.TileEntityThermalEvaporationController;
import mekanism.common.tile.TileEntitySolarNeutronActivator;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import mekanism.common.tile.TileEntityBoilerCasing;
import mekanism.common.tile.TileEntityChemicalCrystallizer;
import mekanism.common.tile.TileEntityChemicalWasher;
import mekanism.common.tile.TileEntityChemicalDissolutionChamber;
import mekanism.common.tile.TileEntityElectrolyticSeparator;
import mekanism.common.tile.TileEntityChemicalInfuser;
import mekanism.common.tile.TileEntityChemicalOxidizer;
import mekanism.common.tile.TileEntityRotaryCondensentrator;
import mekanism.common.tile.TileEntityMetallurgicInfuser;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;
import net.minecraftforge.fluids.IFluidTank;
import mekanism.common.tile.TileEntityFluidTank;
import java.util.ArrayList;
import com.zuxelus.energycontrol.utils.FluidInfo;
import java.util.List;
import mekanism.common.tile.TileEntityLaserAmplifier;
import mekanism.common.content.matrix.SynchronizedMatrixData;
import mekanism.common.tile.TileEntityInductionCasing;
import mekanism.common.tile.prefab.TileEntityElectricBlock;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tile.TileEntityInductionCell;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class CrossMekanism extends CrossModBase
{
    @Override
    public NBTTagCompound getEnergyData(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74778_a("euType", getEUType());
        if (te instanceof TileEntityInductionCell) {
            tag.func_74780_a("energy", MekanismUtils.convertToDisplay(((TileEntityInductionCell)te).getEnergy()));
            tag.func_74780_a("capacity", MekanismUtils.convertToDisplay(((TileEntityInductionCell)te).getMaxEnergy()));
            return tag;
        }
        if (te instanceof TileEntityElectricBlock) {
            return setStorage(te);
        }
        if (te instanceof TileEntityInductionCasing) {
            final SynchronizedMatrixData matrix = (SynchronizedMatrixData)((TileEntityInductionCasing)te).getSynchronizedData();
            if (matrix == null) {
                return null;
            }
            tag.func_74780_a("energy", MekanismUtils.convertToDisplay(matrix.getEnergy()));
            tag.func_74780_a("capacity", MekanismUtils.convertToDisplay(matrix.getStorageCap()));
            return tag;
        }
        else {
            if (te instanceof TileEntityLaserAmplifier) {
                tag.func_74780_a("energy", MekanismUtils.convertToDisplay(((TileEntityLaserAmplifier)te).getEnergy()));
                tag.func_74780_a("capacity", MekanismUtils.convertToDisplay(((TileEntityLaserAmplifier)te).getMaxEnergy()));
                return tag;
            }
            return null;
        }
    }
    
    @Override
    public List<FluidInfo> getAllTanks(final TileEntity te) {
        final List<FluidInfo> result = new ArrayList<FluidInfo>();
        if (te instanceof TileEntityFluidTank) {
            result.add(new FluidInfo((IFluidTank)((TileEntityFluidTank)te).fluidTank));
            return result;
        }
        if (te instanceof TileEntityAdvancedElectricMachine) {
            result.add(toFluidInfo(((TileEntityAdvancedElectricMachine)te).gasTank));
            return result;
        }
        if (te instanceof TileEntityMetallurgicInfuser) {
            result.add(toFluidInfo(((TileEntityMetallurgicInfuser)te).infuseStored, ((TileEntityMetallurgicInfuser)te).MAX_INFUSE));
            return result;
        }
        if (te instanceof TileEntityRotaryCondensentrator) {
            result.add(toFluidInfo(((TileEntityRotaryCondensentrator)te).gasTank));
            result.add(new FluidInfo((IFluidTank)((TileEntityRotaryCondensentrator)te).fluidTank));
            return result;
        }
        if (te instanceof TileEntityChemicalOxidizer) {
            result.add(toFluidInfo(((TileEntityChemicalOxidizer)te).gasTank));
            return result;
        }
        if (te instanceof TileEntityChemicalInfuser) {
            result.add(toFluidInfo(((TileEntityChemicalInfuser)te).leftTank));
            result.add(toFluidInfo(((TileEntityChemicalInfuser)te).rightTank));
            result.add(toFluidInfo(((TileEntityChemicalInfuser)te).centerTank));
            return result;
        }
        if (te instanceof TileEntityElectrolyticSeparator) {
            result.add(new FluidInfo((IFluidTank)((TileEntityElectrolyticSeparator)te).fluidTank));
            result.add(toFluidInfo(((TileEntityElectrolyticSeparator)te).leftTank));
            result.add(toFluidInfo(((TileEntityElectrolyticSeparator)te).rightTank));
            return result;
        }
        if (te instanceof TileEntityChemicalDissolutionChamber) {
            result.add(toFluidInfo(((TileEntityChemicalDissolutionChamber)te).injectTank));
            result.add(toFluidInfo(((TileEntityChemicalDissolutionChamber)te).outputTank));
            return result;
        }
        if (te instanceof TileEntityChemicalWasher) {
            result.add(new FluidInfo((IFluidTank)((TileEntityChemicalWasher)te).fluidTank));
            result.add(toFluidInfo(((TileEntityChemicalWasher)te).inputTank));
            result.add(toFluidInfo(((TileEntityChemicalWasher)te).outputTank));
            return result;
        }
        if (te instanceof TileEntityChemicalCrystallizer) {
            result.add(toFluidInfo(((TileEntityChemicalCrystallizer)te).inputTank));
            return result;
        }
        if (te instanceof TileEntityBoilerCasing) {
            final SynchronizedBoilerData boiler = (SynchronizedBoilerData)((TileEntityBoilerCasing)te).getSynchronizedData();
            if (boiler == null) {
                return null;
            }
            result.add(new FluidInfo(boiler.waterStored, boiler.waterVolume * 16000));
            result.add(new FluidInfo(boiler.steamStored, boiler.steamVolume * 160000));
            return result;
        }
        else {
            if (te instanceof TileEntitySolarNeutronActivator) {
                result.add(toFluidInfo(((TileEntitySolarNeutronActivator)te).inputTank));
                result.add(toFluidInfo(((TileEntitySolarNeutronActivator)te).outputTank));
                return result;
            }
            if (te instanceof TileEntityThermalEvaporationController) {
                result.add(new FluidInfo((IFluidTank)((TileEntityThermalEvaporationController)te).inputTank));
                result.add(new FluidInfo((IFluidTank)((TileEntityThermalEvaporationController)te).outputTank));
            }
            return null;
        }
    }
    
    public static FluidInfo toFluidInfo(final GasTank tank) {
        final GasStack stack = tank.getGas();
        if (stack == null) {
            return new FluidInfo("", null, 0L, tank.getMaxGas());
        }
        final Fluid fluid = stack.getGas().getFluid();
        if (fluid != null) {
            return new FluidInfo(fluid, stack.getGas().getLocalizedName(), stack.amount, tank.getMaxGas());
        }
        return new FluidInfo(stack.getGas().getLocalizedName(), stack.getGas().getIcon().toString(), stack.amount, tank.getMaxGas());
    }
    
    public static FluidInfo toFluidInfo(final InfuseStorage tank, final int capacity) {
        if (tank.getType() == null) {
            return new FluidInfo("", null, tank.getAmount(), capacity);
        }
        return new FluidInfo(tank.getType().unlocalizedName, null, tank.getAmount(), capacity);
    }
    
    @Override
    public NBTTagCompound getCardData(final World world, final BlockPos pos) {
        final TileEntity te = world.func_175625_s(pos);
        if (te instanceof TileEntityEnergyCube) {
            final NBTTagCompound tag = setStorage(te);
            final ArrayList values = this.getHookValues(te);
            if (values != null) {
                tag.func_74780_a("diff", MekanismUtils.convertToDisplay((values.get(0) - values.get(20)) / 20.0));
            }
            return tag;
        }
        if (te instanceof TileEntityFactory) {
            final NBTTagCompound tag = setStorage(te);
            tag.func_74780_a("usage", MekanismUtils.convertToDisplay(((TileEntityFactory)te).lastUsage));
            tag.func_74757_a("active", ((TileEntityFactory)te).lastUsage > 0.0);
            return tag;
        }
        if (te instanceof TileEntityElectricMachine) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            return tag;
        }
        if (te instanceof TileEntityAdvancedElectricMachine) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            addTank("tank", tag, ((TileEntityAdvancedElectricMachine)te).gasTank);
            return tag;
        }
        if (te instanceof TileEntityCombiner) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            return tag;
        }
        if (te instanceof TileEntityMetallurgicInfuser) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            addTank("tank", tag, ((TileEntityMetallurgicInfuser)te).infuseStored);
            return tag;
        }
        if (te instanceof TileEntityTeleporter) {
            final NBTTagCompound tag = setStorage(te);
            return tag;
        }
        if (te instanceof TileEntityElectricPump) {
            final NBTTagCompound tag = setStorage(te);
            FluidInfo.addTank("tank", tag, ((TileEntityElectricPump)te).fluidTank);
            return tag;
        }
        if (te instanceof TileEntityChargepad) {
            final NBTTagCompound tag = setStorage(te);
            tag.func_74757_a("active", ((TileEntityChargepad)te).getActive());
            return tag;
        }
        if (te instanceof TileEntityRotaryCondensentrator) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            addTank("tank", tag, ((TileEntityRotaryCondensentrator)te).gasTank);
            FluidInfo.addTank("tank2", tag, ((TileEntityRotaryCondensentrator)te).fluidTank);
            return tag;
        }
        if (te instanceof TileEntityChemicalOxidizer) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            addTank("tank", tag, ((TileEntityChemicalOxidizer)te).gasTank);
            return tag;
        }
        if (te instanceof TileEntityChemicalInfuser) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            addTank("tank", tag, ((TileEntityChemicalInfuser)te).leftTank);
            addTank("tank2", tag, ((TileEntityChemicalInfuser)te).rightTank);
            addTank("tank3", tag, ((TileEntityChemicalInfuser)te).centerTank);
            return tag;
        }
        if (te instanceof TileEntityElectrolyticSeparator) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            FluidInfo.addTank("tank", tag, ((TileEntityElectrolyticSeparator)te).fluidTank);
            addTank("tank2", tag, ((TileEntityElectrolyticSeparator)te).leftTank);
            addTank("tank3", tag, ((TileEntityElectrolyticSeparator)te).rightTank);
            return tag;
        }
        if (te instanceof TileEntityPrecisionSawmill) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            return tag;
        }
        if (te instanceof TileEntityChemicalDissolutionChamber) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            addTank("tank", tag, ((TileEntityChemicalDissolutionChamber)te).injectTank);
            addTank("tank2", tag, ((TileEntityChemicalDissolutionChamber)te).outputTank);
            return tag;
        }
        if (te instanceof TileEntityChemicalWasher) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            FluidInfo.addTank("tank", tag, ((TileEntityChemicalWasher)te).fluidTank);
            addTank("tank2", tag, ((TileEntityChemicalWasher)te).inputTank);
            addTank("tank3", tag, ((TileEntityChemicalWasher)te).outputTank);
            return tag;
        }
        if (te instanceof TileEntityChemicalCrystallizer) {
            final NBTTagCompound tag = setStorage(te);
            addUsage(tag, te);
            addTank("tank", tag, ((TileEntityChemicalCrystallizer)te).inputTank);
            return tag;
        }
        if (te instanceof TileEntitySeismicVibrator) {
            final NBTTagCompound tag = setStorage(te);
            return tag;
        }
        if (te instanceof TileEntityResistiveHeater) {
            final NBTTagCompound tag = setStorage(te);
            if (((TileEntityResistiveHeater)te).getActive()) {
                tag.func_74780_a("usage", MekanismUtils.convertToDisplay(((TileEntityResistiveHeater)te).energyUsage));
                tag.func_74757_a("active", true);
            }
            else {
                tag.func_74780_a("usage", 0.0);
                tag.func_74757_a("active", false);
            }
            tag.func_74778_a("temp", getTempString(((TileEntityResistiveHeater)te).temperature + 300.0));
            return tag;
        }
        if (te instanceof TileEntityLaser) {
            final NBTTagCompound tag = setStorage(te);
            return tag;
        }
        if (te instanceof TileEntityLaserAmplifier) {
            final NBTTagCompound tag = new NBTTagCompound();
            final UnitDisplayUtils.EnergyType euType = (UnitDisplayUtils.EnergyType)MekanismConfig.current().general.energyUnit.val();
            tag.func_74778_a("euType", euType.name());
            tag.func_74780_a("energy", MekanismUtils.convertToDisplay(((TileEntityLaserAmplifier)te).getEnergy()));
            tag.func_74780_a("capacity", MekanismUtils.convertToDisplay(((TileEntityLaserAmplifier)te).getMaxEnergy()));
            return tag;
        }
        if (te instanceof TileEntityBoilerCasing) {
            final SynchronizedBoilerData boiler = (SynchronizedBoilerData)((TileEntityBoilerCasing)te).getSynchronizedData();
            if (boiler == null) {
                return null;
            }
            final NBTTagCompound tag2 = setStorage(te);
            tag2.func_74780_a("boil_rate", (double)boiler.lastBoilRate);
            tag2.func_74778_a("temp", getTempString(boiler.getTemp() + 300.0));
            FluidInfo.addTank("tank", tag2, boiler.waterStored);
            FluidInfo.addTank("tank2", tag2, boiler.steamStored);
            return tag2;
        }
        else if (te instanceof TileEntityInductionCasing) {
            final SynchronizedMatrixData matrix = (SynchronizedMatrixData)((TileEntityInductionCasing)te).getSynchronizedData();
            if (matrix == null) {
                return null;
            }
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74778_a("euType", getEUType());
            tag2.func_74780_a("energy", MekanismUtils.convertToDisplay(matrix.getEnergy()));
            tag2.func_74780_a("capacity", MekanismUtils.convertToDisplay(matrix.getStorageCap()));
            tag2.func_74780_a("input", MekanismUtils.convertToDisplay(matrix.getLastInput()));
            tag2.func_74780_a("output", MekanismUtils.convertToDisplay(matrix.getLastOutput()));
            return tag2;
        }
        else {
            if (te instanceof TileEntityFormulaicAssemblicator) {
                final NBTTagCompound tag = setStorage(te);
                return tag;
            }
            if (te instanceof TileEntitySolarNeutronActivator) {
                final NBTTagCompound tag = new NBTTagCompound();
                addTank("tank", tag, ((TileEntitySolarNeutronActivator)te).inputTank);
                addTank("tank2", tag, ((TileEntitySolarNeutronActivator)te).outputTank);
                return tag;
            }
            if (te instanceof TileEntityFuelwoodHeater) {
                final NBTTagCompound tag = new NBTTagCompound();
                tag.func_74757_a("active", ((TileEntityFuelwoodHeater)te).getActive());
                tag.func_74778_a("temp", getTempString(((TileEntityFuelwoodHeater)te).temperature + 300.0));
                return tag;
            }
            if (te instanceof TileEntityFluidicPlenisher) {
                final NBTTagCompound tag = setStorage(te);
                tag.func_74780_a("usage", MekanismUtils.convertToDisplay(((TileEntityFluidicPlenisher)te).energyPerTick));
                FluidInfo.addTank("tank", tag, ((TileEntityFluidicPlenisher)te).fluidTank);
                return tag;
            }
            if (te instanceof TileEntityPRC) {
                final NBTTagCompound tag = setStorage(te);
                addUsage(tag, te);
                FluidInfo.addTank("tank", tag, ((TileEntityPRC)te).inputFluidTank);
                addTank("tank2", tag, ((TileEntityPRC)te).inputGasTank);
                addTank("tank3", tag, ((TileEntityPRC)te).outputGasTank);
                return tag;
            }
            if (te instanceof TileEntityThermalEvaporationController) {
                final TileEntityThermalEvaporationController controller = (TileEntityThermalEvaporationController)te;
                final NBTTagCompound tag2 = new NBTTagCompound();
                tag2.func_74778_a("temp", getTempString(controller.temperature + 300.0f));
                tag2.func_74768_a("height", controller.height);
                final ThermalEvaporationRecipe recipe = controller.getRecipe();
                if (recipe != null) {
                    tag2.func_74780_a("consumptionmB", (double)(controller.lastGain * ((FluidInput)recipe.recipeInput).ingredient.amount));
                }
                tag2.func_74780_a("outputmb", (double)controller.lastGain);
                FluidInfo.addTank("tank", tag2, controller.inputTank);
                FluidInfo.addTank("tank2", tag2, controller.outputTank);
                return tag2;
            }
            return null;
        }
    }
    
    private static void addUsage(final NBTTagCompound tag, final TileEntity te) {
        if (!(te instanceof TileEntityMachine)) {
            return;
        }
        if (((TileEntityMachine)te).getActive()) {
            tag.func_74780_a("usage", MekanismUtils.convertToDisplay(((TileEntityMachine)te).energyPerTick));
            tag.func_74757_a("active", true);
        }
        else {
            tag.func_74780_a("usage", 0.0);
            tag.func_74757_a("active", false);
        }
    }
    
    public static void addTank(final String name, final NBTTagCompound tag, final GasTank tank) {
        final GasStack stack = tank.getGas();
        if (stack == null) {
            tag.func_74778_a(name, "N/A");
        }
        else {
            tag.func_74778_a(name, String.format("%s: %s mB", stack.getGas().getLocalizedName(), stack.amount));
        }
    }
    
    public static void addTank(final String name, final NBTTagCompound tag, final InfuseStorage tank) {
        final InfuseType type = tank.getType();
        if (type == null) {
            tag.func_74778_a(name, "N/A");
        }
        else {
            tag.func_74778_a(name, String.format("%s: %s mB", type.getLocalizedName(), tank.getAmount()));
        }
    }
    
    public static void addTank(final String name, final NBTTagCompound tag, final FluidSlot tank, final String fluid) {
        if (tank.fluidStored == 0) {
            tag.func_74778_a(name, "N/A");
        }
        else {
            tag.func_74778_a(name, String.format("%s: %s mB", I18n.func_74838_a("gui.bioGenerator.bioFuel"), tank.fluidStored));
        }
    }
    
    public static NBTTagCompound setStorage(final TileEntity te) {
        final NBTTagCompound tag = new NBTTagCompound();
        if (!(te instanceof TileEntityElectricBlock)) {
            return tag;
        }
        final TileEntityElectricBlock tile = (TileEntityElectricBlock)te;
        tag.func_74778_a("euType", getEUType());
        tag.func_74780_a("energy", MekanismUtils.convertToDisplay(tile.getEnergy()));
        tag.func_74780_a("capacity", MekanismUtils.convertToDisplay(tile.getMaxEnergy()));
        return tag;
    }
    
    public static String getTempString(final double temp) {
        switch ((UnitDisplayUtils.TempType)MekanismConfig.current().general.tempUnit.val()) {
            case K: {
                return formatTemp(UnitDisplayUtils.TemperatureUnit.KELVIN, temp);
            }
            case C: {
                return formatTemp(UnitDisplayUtils.TemperatureUnit.CELSIUS, temp);
            }
            case R: {
                return formatTemp(UnitDisplayUtils.TemperatureUnit.RANKINE, temp);
            }
            case F: {
                return formatTemp(UnitDisplayUtils.TemperatureUnit.FAHRENHEIT, temp);
            }
            case STP: {
                return formatTemp(UnitDisplayUtils.TemperatureUnit.AMBIENT, temp);
            }
            default: {
                return "";
            }
        }
    }
    
    private static String formatTemp(final UnitDisplayUtils.TemperatureUnit unit, final double temp) {
        return String.format("%.3f %s", unit.convertFromK(temp, true), unit.symbol);
    }
    
    public static String getEUType() {
        return ((UnitDisplayUtils.EnergyType)MekanismConfig.current().general.energyUnit.val()).name();
    }
    
    @Override
    public ArrayList getHookValues(final TileEntity te) {
        final ArrayList values = MekanismHooks.map.get(te);
        if (values == null) {
            MekanismHooks.map.put(te, null);
        }
        return values;
    }
}
