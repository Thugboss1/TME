// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common;

import mekanism.common.util.UnitDisplayUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import mekanism.common.LaserManager;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import java.util.List;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.AxisAlignedBB;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.config.MekanismConfig;
import mekanism.api.gas.GasStack;
import mekanism.common.MekanismFluids;
import mekanism.generators.common.item.ItemHohlraum;
import net.minecraft.item.ItemStack;
import java.util.HashSet;
import mekanism.api.IHeatTransfer;
import mekanism.generators.common.tile.reactor.TileEntityReactorBlock;
import java.util.Set;
import mekanism.generators.common.tile.reactor.TileEntityReactorController;

public class FusionReactor
{
    public static final int MAX_INJECTION;
    public static double burnTemperature;
    public static double burnRatio;
    public static double plasmaHeatCapacity;
    public static double caseHeatCapacity;
    public static double enthalpyOfVaporization;
    public static double thermocoupleEfficiency;
    public static double steamTransferEfficiency;
    public static double plasmaCaseConductivity;
    public static double caseWaterConductivity;
    public static double caseAirConductivity;
    public TileEntityReactorController controller;
    public Set<TileEntityReactorBlock> reactorBlocks;
    public Set<IHeatTransfer> heatTransfers;
    public double plasmaTemperature;
    public double caseTemperature;
    public double lastPlasmaTemperature;
    public double lastCaseTemperature;
    public double heatToAbsorb;
    public int injectionRate;
    public boolean burning;
    public boolean activelyCooled;
    public boolean updatedThisTick;
    public boolean formed;
    
    public FusionReactor(final TileEntityReactorController c) {
        this.reactorBlocks = new HashSet<TileEntityReactorBlock>();
        this.heatTransfers = new HashSet<IHeatTransfer>();
        this.heatToAbsorb = 0.0;
        this.injectionRate = 0;
        this.burning = false;
        this.activelyCooled = true;
        this.formed = false;
        this.controller = c;
    }
    
    public void addTemperatureFromEnergyInput(final double energyAdded) {
        this.plasmaTemperature += energyAdded / FusionReactor.plasmaHeatCapacity * (this.isBurning() ? 1 : 10);
    }
    
    public boolean hasHohlraum() {
        if (this.controller != null) {
            final ItemStack hohlraum = (ItemStack)this.controller.inventory.get(0);
            if (!hohlraum.func_190926_b() && hohlraum.func_77973_b() instanceof ItemHohlraum) {
                final GasStack gasStack = ((ItemHohlraum)hohlraum.func_77973_b()).getGas(hohlraum);
                return gasStack != null && gasStack.getGas() == MekanismFluids.FusionFuel && gasStack.amount == 10;
            }
        }
        return false;
    }
    
    public void simulate() {
        if (this.controller.func_145831_w().field_72995_K) {
            this.lastPlasmaTemperature = this.plasmaTemperature;
            this.lastCaseTemperature = this.caseTemperature;
            return;
        }
        this.updatedThisTick = false;
        if (this.plasmaTemperature >= FusionReactor.burnTemperature) {
            if (!this.burning && this.hasHohlraum()) {
                this.vaporiseHohlraum();
            }
            if (this.burning) {
                this.injectFuel();
                final int fuelBurned = this.burnFuel();
                if (fuelBurned == 0) {
                    this.burning = false;
                }
            }
        }
        else {
            this.burning = false;
        }
        this.transferHeat();
        if (this.burning) {
            this.kill();
        }
        this.updateTemperatures();
    }
    
    public void updateTemperatures() {
        this.lastPlasmaTemperature = ((this.plasmaTemperature < 0.1) ? 0.0 : this.plasmaTemperature);
        this.lastCaseTemperature = ((this.caseTemperature < 0.1) ? 0.0 : this.caseTemperature);
    }
    
    public void vaporiseHohlraum() {
        this.getFuelTank().receive(((ItemHohlraum)((ItemStack)this.controller.inventory.get(0)).func_77973_b()).getGas((ItemStack)this.controller.inventory.get(0)), true);
        this.lastPlasmaTemperature = this.plasmaTemperature;
        this.controller.inventory.set(0, (Object)ItemStack.field_190927_a);
        this.burning = true;
    }
    
    public void injectFuel() {
        final int amountNeeded = this.getFuelTank().getNeeded();
        final int amountAvailable = 2 * Math.min(this.getDeuteriumTank().getStored(), this.getTritiumTank().getStored());
        int amountToInject = Math.min(amountNeeded, Math.min(amountAvailable, this.injectionRate));
        amountToInject -= amountToInject % 2;
        this.getDeuteriumTank().draw(amountToInject / 2, true);
        this.getTritiumTank().draw(amountToInject / 2, true);
        this.getFuelTank().receive(new GasStack(MekanismFluids.FusionFuel, amountToInject), true);
    }
    
    public int burnFuel() {
        final int fuelBurned = (int)Math.min(this.getFuelTank().getStored(), Math.max(0.0, this.lastPlasmaTemperature - FusionReactor.burnTemperature) * FusionReactor.burnRatio);
        this.getFuelTank().draw(fuelBurned, true);
        this.plasmaTemperature += MekanismConfig.current().generators.energyPerFusionFuel.val() * fuelBurned / FusionReactor.plasmaHeatCapacity;
        return fuelBurned;
    }
    
    public void transferHeat() {
        final double plasmaCaseHeat = FusionReactor.plasmaCaseConductivity * (this.lastPlasmaTemperature - this.lastCaseTemperature);
        this.plasmaTemperature -= plasmaCaseHeat / FusionReactor.plasmaHeatCapacity;
        this.caseTemperature += plasmaCaseHeat / FusionReactor.caseHeatCapacity;
        if (this.activelyCooled) {
            double caseWaterHeat = FusionReactor.caseWaterConductivity * this.lastCaseTemperature;
            int waterToVaporize = (int)(FusionReactor.steamTransferEfficiency * caseWaterHeat / FusionReactor.enthalpyOfVaporization);
            waterToVaporize = Math.min(waterToVaporize, Math.min(this.getWaterTank().getFluidAmount(), this.getSteamTank().getCapacity() - this.getSteamTank().getFluidAmount()));
            if (waterToVaporize > 0) {
                this.getWaterTank().drain(waterToVaporize, true);
                this.getSteamTank().fill(new FluidStack(FluidRegistry.getFluid("steam"), waterToVaporize), true);
            }
            caseWaterHeat = waterToVaporize * FusionReactor.enthalpyOfVaporization / FusionReactor.steamTransferEfficiency;
            this.caseTemperature -= caseWaterHeat / FusionReactor.caseHeatCapacity;
            for (final IHeatTransfer source : this.heatTransfers) {
                source.simulateHeat();
            }
            this.applyTemperatureChange();
        }
        final double caseAirHeat = FusionReactor.caseAirConductivity * this.lastCaseTemperature;
        this.caseTemperature -= caseAirHeat / FusionReactor.caseHeatCapacity;
        this.setBufferedEnergy(this.getBufferedEnergy() + caseAirHeat * FusionReactor.thermocoupleEfficiency);
    }
    
    public FluidTank getWaterTank() {
        return (this.controller != null) ? this.controller.waterTank : null;
    }
    
    public FluidTank getSteamTank() {
        return this.controller.steamTank;
    }
    
    public GasTank getDeuteriumTank() {
        return this.controller.deuteriumTank;
    }
    
    public GasTank getTritiumTank() {
        return this.controller.tritiumTank;
    }
    
    public GasTank getFuelTank() {
        return this.controller.fuelTank;
    }
    
    public double getBufferedEnergy() {
        return this.controller.getEnergy();
    }
    
    public void setBufferedEnergy(final double energy) {
        this.controller.setEnergy(energy);
    }
    
    public double getPlasmaTemp() {
        return this.lastPlasmaTemperature;
    }
    
    public void setPlasmaTemp(final double temp) {
        this.plasmaTemperature = temp;
    }
    
    public double getCaseTemp() {
        return this.lastCaseTemperature;
    }
    
    public void setCaseTemp(final double temp) {
        this.caseTemperature = temp;
    }
    
    public double getBufferSize() {
        return this.controller.getMaxEnergy();
    }
    
    public void kill() {
        final AxisAlignedBB death_zone = new AxisAlignedBB((double)(this.controller.func_174877_v().func_177958_n() - 1), (double)(this.controller.func_174877_v().func_177956_o() - 3), (double)(this.controller.func_174877_v().func_177952_p() - 1), (double)(this.controller.func_174877_v().func_177958_n() + 2), (double)this.controller.func_174877_v().func_177956_o(), (double)(this.controller.func_174877_v().func_177952_p() + 2));
        final List<Entity> entitiesToDie = this.controller.func_145831_w().func_72872_a((Class)Entity.class, death_zone);
        for (final Entity entity : entitiesToDie) {
            entity.func_70097_a(DamageSource.field_76376_m, 50000.0f);
        }
    }
    
    public void unformMultiblock(final boolean keepBurning) {
        for (final TileEntityReactorBlock block : this.reactorBlocks) {
            block.setReactor((FusionReactor)null);
        }
        this.controller.setReactor(this);
        this.reactorBlocks.clear();
        this.formed = false;
        this.burning = (this.burning && keepBurning);
        if (!this.controller.func_145831_w().field_72995_K) {
            Mekanism.packetHandler.sendToDimension((IMessage)new PacketTileEntity.TileEntityMessage((TILE)this.controller), this.controller.func_145831_w().field_73011_w.getDimension());
        }
    }
    
    public void formMultiblock(final boolean keepBurning) {
        this.updatedThisTick = true;
        final Coord4D controllerPosition = Coord4D.get((TileEntity)this.controller);
        final Coord4D centreOfReactor = controllerPosition.offset(EnumFacing.DOWN, 2);
        this.unformMultiblock(true);
        this.reactorBlocks.add((TileEntityReactorBlock)this.controller);
        if (!this.createFrame(centreOfReactor) || !this.addSides(centreOfReactor) || !this.centreIsClear(centreOfReactor)) {
            this.unformMultiblock(keepBurning);
            return;
        }
        this.formed = true;
        if (!this.controller.func_145831_w().field_72995_K) {
            Mekanism.packetHandler.sendToDimension((IMessage)new PacketTileEntity.TileEntityMessage((TILE)this.controller), this.controller.func_145831_w().field_73011_w.getDimension());
        }
    }
    
    public boolean createFrame(final Coord4D centre) {
        final int[][] array;
        final int[][] positions = array = new int[][] { { 2, 2, 0 }, { 2, 1, 1 }, { 2, 0, 2 }, { 2, -1, 1 }, { 2, -2, 0 }, { 2, -1, -1 }, { 2, 0, -2 }, { 2, 1, -1 }, { 1, 2, 1 }, { 1, 1, 2 }, { 1, -1, 2 }, { 1, -2, 1 }, { 1, -2, -1 }, { 1, -1, -2 }, { 1, 1, -2 }, { 1, 2, -1 }, { 0, 2, 2 }, { 0, -2, 2 }, { 0, -2, -2 }, { 0, 2, -2 }, { -1, 2, 1 }, { -1, 1, 2 }, { -1, -1, 2 }, { -1, -2, 1 }, { -1, -2, -1 }, { -1, -1, -2 }, { -1, 1, -2 }, { -1, 2, -1 }, { -2, 2, 0 }, { -2, 1, 1 }, { -2, 0, 2 }, { -2, -1, 1 }, { -2, -2, 0 }, { -2, -1, -1 }, { -2, 0, -2 }, { -2, 1, -1 } };
        for (final int[] coords : array) {
            final TileEntity tile = centre.clone().translate(coords[0], coords[1], coords[2]).getTileEntity((IBlockAccess)this.controller.func_145831_w());
            if (!(tile instanceof TileEntityReactorBlock) || !((TileEntityReactorBlock)tile).isFrame()) {
                return false;
            }
            this.reactorBlocks.add((TileEntityReactorBlock)tile);
            ((TileEntityReactorBlock)tile).setReactor(this);
        }
        return true;
    }
    
    public boolean addSides(final Coord4D centre) {
        final int[][] array;
        final int[][] positions = array = new int[][] { { 2, 0, 0 }, { 2, 1, 0 }, { 2, 0, 1 }, { 2, -1, 0 }, { 2, 0, -1 }, { -2, 0, 0 }, { -2, 1, 0 }, { -2, 0, 1 }, { -2, -1, 0 }, { -2, 0, -1 }, { 0, 2, 0 }, { 1, 2, 0 }, { 0, 2, 1 }, { -1, 2, 0 }, { 0, 2, -1 }, { 0, -2, 0 }, { 1, -2, 0 }, { 0, -2, 1 }, { -1, -2, 0 }, { 0, -2, -1 }, { 0, 0, 2 }, { 1, 0, 2 }, { 0, 1, 2 }, { -1, 0, 2 }, { 0, -1, 2 }, { 0, 0, -2 }, { 1, 0, -2 }, { 0, 1, -2 }, { -1, 0, -2 }, { 0, -1, -2 } };
        for (final int[] coords : array) {
            final TileEntity tile = centre.clone().translate(coords[0], coords[1], coords[2]).getTileEntity((IBlockAccess)this.controller.func_145831_w());
            if (LaserManager.isReceptor(tile, null) && (coords[1] != 0 || (coords[0] != 0 && coords[2] != 0))) {
                return false;
            }
            if (!(tile instanceof TileEntityReactorBlock)) {
                return false;
            }
            this.reactorBlocks.add((TileEntityReactorBlock)tile);
            ((TileEntityReactorBlock)tile).setReactor(this);
            if (tile instanceof IHeatTransfer) {
                this.heatTransfers.add((IHeatTransfer)tile);
            }
        }
        return true;
    }
    
    public boolean centreIsClear(final Coord4D centre) {
        for (int x = -1; x <= 1; ++x) {
            for (int y = -1; y <= 1; ++y) {
                for (int z = -1; z <= 1; ++z) {
                    final Coord4D trans = centre.translate(x, y, z);
                    final IBlockState state = trans.getBlockState((IBlockAccess)this.controller.func_145831_w());
                    final Block tile = state.func_177230_c();
                    if (!tile.isAir(state, (IBlockAccess)this.controller.func_145831_w(), trans.getPos())) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean isFormed() {
        return this.formed;
    }
    
    public int getInjectionRate() {
        return this.injectionRate;
    }
    
    public void setInjectionRate(final int rate) {
        this.injectionRate = Math.min(rate, FusionReactor.MAX_INJECTION);
        int capRate = Math.min(Math.max(1, rate), FusionReactor.MAX_INJECTION);
        capRate -= capRate % 2;
        this.controller.waterTank.setCapacity(100000 * capRate);
        this.controller.steamTank.setCapacity(10000000 * capRate);
        if (this.controller.waterTank.getFluid() != null) {
            this.controller.waterTank.getFluid().amount = Math.min(this.controller.waterTank.getFluid().amount, this.controller.waterTank.getCapacity());
        }
        if (this.controller.steamTank.getFluid() != null) {
            this.controller.steamTank.getFluid().amount = Math.min(this.controller.steamTank.getFluid().amount, this.controller.steamTank.getCapacity());
        }
    }
    
    public boolean isBurning() {
        return this.burning;
    }
    
    public void setBurning(final boolean burn) {
        this.burning = burn;
    }
    
    public int getMinInjectionRate(final boolean active) {
        final double k = active ? FusionReactor.caseWaterConductivity : 0.0;
        final double aMin = FusionReactor.burnTemperature * FusionReactor.burnRatio * FusionReactor.plasmaCaseConductivity * (k + FusionReactor.caseAirConductivity) / (MekanismConfig.current().generators.energyPerFusionFuel.val() * FusionReactor.burnRatio * (FusionReactor.plasmaCaseConductivity + k + FusionReactor.caseAirConductivity) - FusionReactor.plasmaCaseConductivity * (k + FusionReactor.caseAirConductivity));
        return (int)(2.0 * Math.ceil(aMin / 2.0));
    }
    
    public double getMaxPlasmaTemperature(final boolean active) {
        final double k = active ? FusionReactor.caseWaterConductivity : 0.0;
        return this.injectionRate * MekanismConfig.current().generators.energyPerFusionFuel.val() / FusionReactor.plasmaCaseConductivity * (FusionReactor.plasmaCaseConductivity + k + FusionReactor.caseAirConductivity) / (k + FusionReactor.caseAirConductivity);
    }
    
    public double getMaxCasingTemperature(final boolean active) {
        final double k = active ? FusionReactor.caseWaterConductivity : 0.0;
        return this.injectionRate * MekanismConfig.current().generators.energyPerFusionFuel.val() / (k + FusionReactor.caseAirConductivity);
    }
    
    public double getIgnitionTemperature(final boolean active) {
        final double k = active ? FusionReactor.caseWaterConductivity : 0.0;
        return FusionReactor.burnTemperature * MekanismConfig.current().generators.energyPerFusionFuel.val() * FusionReactor.burnRatio * (FusionReactor.plasmaCaseConductivity + k + FusionReactor.caseAirConductivity) / (MekanismConfig.current().generators.energyPerFusionFuel.val() * FusionReactor.burnRatio * (FusionReactor.plasmaCaseConductivity + k + FusionReactor.caseAirConductivity) - FusionReactor.plasmaCaseConductivity * (k + FusionReactor.caseAirConductivity));
    }
    
    public double getPassiveGeneration(final boolean active, final boolean current) {
        final double temperature = current ? this.caseTemperature : this.getMaxCasingTemperature(active);
        return FusionReactor.thermocoupleEfficiency * FusionReactor.caseAirConductivity * temperature;
    }
    
    public int getSteamPerTick(final boolean current) {
        final double temperature = current ? this.caseTemperature : this.getMaxCasingTemperature(true);
        return (int)(FusionReactor.steamTransferEfficiency * FusionReactor.caseWaterConductivity * temperature / FusionReactor.enthalpyOfVaporization);
    }
    
    public double getTemp() {
        return this.lastCaseTemperature;
    }
    
    public double getInverseConductionCoefficient() {
        return 1.0 / FusionReactor.caseAirConductivity;
    }
    
    public double getInsulationCoefficient(final EnumFacing side) {
        return 100000.0;
    }
    
    public void transferHeatTo(final double heat) {
        this.heatToAbsorb += heat;
    }
    
    public double[] simulateHeat() {
        return null;
    }
    
    public double applyTemperatureChange() {
        this.caseTemperature += this.heatToAbsorb / FusionReactor.caseHeatCapacity;
        this.heatToAbsorb = 0.0;
        return this.caseTemperature;
    }
    
    public boolean canConnectHeat(final EnumFacing side) {
        return false;
    }
    
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        return null;
    }
    
    public NonNullList<ItemStack> getInventory() {
        return (NonNullList<ItemStack>)(this.isFormed() ? this.controller.inventory : null);
    }
    
    static {
        MAX_INJECTION = MekanismConfig.current().general.maxInjectionFusionReactor.val();
        FusionReactor.burnTemperature = UnitDisplayUtils.TemperatureUnit.AMBIENT.convertFromK(1.0E8, true);
        FusionReactor.burnRatio = 1.0;
        FusionReactor.plasmaHeatCapacity = 100.0;
        FusionReactor.caseHeatCapacity = 1.0;
        FusionReactor.enthalpyOfVaporization = 10.0;
        FusionReactor.thermocoupleEfficiency = 0.05;
        FusionReactor.steamTransferEfficiency = 0.1;
        FusionReactor.plasmaCaseConductivity = 0.2;
        FusionReactor.caseWaterConductivity = 0.3;
        FusionReactor.caseAirConductivity = 0.1;
    }
}
