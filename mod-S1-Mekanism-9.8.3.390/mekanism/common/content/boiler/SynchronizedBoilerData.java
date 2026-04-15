// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.boiler;

import mekanism.common.util.UnitDisplayUtils;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import mekanism.common.config.MekanismConfig;
import java.util.HashSet;
import mekanism.common.content.tank.SynchronizedTankData;
import java.util.Set;
import mekanism.api.Coord4D;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;
import java.util.Map;
import mekanism.api.IHeatTransfer;
import mekanism.common.multiblock.SynchronizedData;

public class SynchronizedBoilerData extends SynchronizedData<SynchronizedBoilerData> implements IHeatTransfer
{
    public static Map<String, Boolean> clientHotMap;
    public static double CASING_INSULATION_COEFFICIENT;
    public static double CASING_INVERSE_CONDUCTION_COEFFICIENT;
    public static double BASE_BOIL_TEMP;
    public FluidStack waterStored;
    public FluidStack prevWater;
    public FluidStack steamStored;
    public FluidStack prevSteam;
    public double lastEnvironmentLoss;
    public int lastBoilRate;
    public int lastMaxBoil;
    public boolean clientHot;
    public double temperature;
    public double heatToAbsorb;
    public double heatCapacity;
    public int superheatingElements;
    public int waterVolume;
    public int steamVolume;
    public NonNullList<ItemStack> inventory;
    public Coord4D upperRenderLocation;
    public Set<SynchronizedTankData.ValveData> valves;
    
    public SynchronizedBoilerData() {
        this.heatCapacity = 1000.0;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.valves = new HashSet<SynchronizedTankData.ValveData>();
    }
    
    public static double getHeatEnthalpy() {
        return MekanismConfig.current().general.maxEnergyPerSteam.val() / MekanismConfig.current().general.energyPerHeat.val();
    }
    
    public double getHeatAvailable() {
        final double heatAvailable = (this.temperature - SynchronizedBoilerData.BASE_BOIL_TEMP) * this.locations.size();
        return Math.min(heatAvailable, this.superheatingElements * MekanismConfig.current().general.superheatingHeatTransfer.val());
    }
    
    public boolean needsRenderUpdate() {
        return (this.waterStored == null && this.prevWater != null) || (this.waterStored != null && this.prevWater == null) || (this.waterStored != null && (this.waterStored.getFluid() != this.prevWater.getFluid() || this.waterStored.amount != this.prevWater.amount)) || ((this.steamStored == null && this.prevSteam != null) || (this.steamStored != null && this.prevSteam == null)) || (this.steamStored != null && (this.steamStored.getFluid() != this.prevSteam.getFluid() || this.steamStored.amount != this.prevSteam.amount));
    }
    
    @Override
    public NonNullList<ItemStack> getInventory() {
        return this.inventory;
    }
    
    @Override
    public double getTemp() {
        return this.temperature;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return SynchronizedBoilerData.CASING_INVERSE_CONDUCTION_COEFFICIENT * this.locations.size();
    }
    
    @Override
    public double getInsulationCoefficient(final EnumFacing side) {
        return SynchronizedBoilerData.CASING_INSULATION_COEFFICIENT * this.locations.size();
    }
    
    @Override
    public void transferHeatTo(final double heat) {
        this.heatToAbsorb += heat;
    }
    
    @Override
    public double[] simulateHeat() {
        final double invConduction = 10000.0 + (SynchronizedBoilerData.CASING_INSULATION_COEFFICIENT + SynchronizedBoilerData.CASING_INVERSE_CONDUCTION_COEFFICIENT) * this.locations.size();
        final double heatToTransfer = this.temperature / invConduction;
        this.transferHeatTo(-heatToTransfer);
        return new double[] { 0.0, heatToTransfer };
    }
    
    @Override
    public double applyTemperatureChange() {
        this.temperature += this.heatToAbsorb / this.locations.size();
        this.heatToAbsorb = 0.0;
        return this.temperature;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return false;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        return null;
    }
    
    static {
        SynchronizedBoilerData.clientHotMap = new HashMap<String, Boolean>();
        SynchronizedBoilerData.CASING_INSULATION_COEFFICIENT = 1.0;
        SynchronizedBoilerData.CASING_INVERSE_CONDUCTION_COEFFICIENT = 1.0;
        SynchronizedBoilerData.BASE_BOIL_TEMP = 100.0 - (UnitDisplayUtils.TemperatureUnit.AMBIENT.zeroOffset - UnitDisplayUtils.TemperatureUnit.CELSIUS.zeroOffset);
    }
}
