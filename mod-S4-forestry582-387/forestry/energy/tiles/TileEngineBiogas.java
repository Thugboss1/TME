// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.tiles;

import forestry.core.fluids.ITankManager;
import forestry.energy.gui.ContainerEngineBiogas;
import net.minecraft.inventory.Container;
import forestry.energy.gui.GuiEngineBiogas;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.api.fuels.EngineBronzeFuel;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.api.fuels.FuelManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.energy.inventory.InventoryEngineBiogas;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.StandardTank;
import forestry.core.fluids.FilteredTank;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TileEngine;

public class TileEngineBiogas extends TileEngine implements ISidedInventory, ILiquidTankTile
{
    private final FilteredTank fuelTank;
    private final FilteredTank heatingTank;
    private final StandardTank burnTank;
    private final TankManager tankManager;
    private boolean shutdown;
    
    public TileEngineBiogas() {
        super("engine.bronze", 10000, 300000);
        this.setInternalInventory(new InventoryEngineBiogas(this));
        this.fuelTank = new FilteredTank(10000).setFilters(FuelManager.bronzeEngineFuel.keySet());
        this.heatingTank = new FilteredTank(10000, true, false).setFilters(FluidRegistry.LAVA);
        this.burnTank = new StandardTank(1000, false, false);
        this.tankManager = new TankManager(this, new StandardTank[] { this.fuelTank, this.heatingTank, this.burnTank });
    }
    
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    @Nullable
    public Fluid getBurnTankFluidType() {
        return this.burnTank.getFluidType();
    }
    
    public void updateServerSide() {
        super.updateServerSide();
        if (!this.updateOnInterval(20)) {
            return;
        }
        FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 0);
        final IErrorLogic errorLogic = this.getErrorLogic();
        final boolean hasHeat = this.getHeatLevel() > 0.2 || this.heatingTank.getFluidAmount() > 0;
        errorLogic.setCondition(!hasHeat, EnumErrorCode.NO_HEAT);
        final boolean hasFuel = this.burnTank.getFluidAmount() > 0 || this.fuelTank.getFluidAmount() > 0;
        errorLogic.setCondition(!hasFuel, EnumErrorCode.NO_FUEL);
    }
    
    public void burn() {
        this.currentOutput = 0;
        if (this.isRedstoneActivated() && (this.fuelTank.getFluidAmount() >= 1000 || this.burnTank.getFluidAmount() > 0)) {
            final double heatStage = this.getHeatLevel();
            if (heatStage > 0.25 && this.shutdown) {
                this.shutdown(false);
            }
            else if (this.shutdown && this.heatingTank.getFluidAmount() > 0 && this.heatingTank.getFluidType() == FluidRegistry.LAVA) {
                this.addHeat(20);
                this.heatingTank.drainInternal(1, true);
            }
            if (heatStage > 0.2) {
                if (this.burnTank.getFluidAmount() > 0) {
                    final FluidStack drained = this.burnTank.drainInternal(1, true);
                    this.currentOutput = determineFuelValue(drained);
                    this.energyManager.generateEnergy(this.currentOutput);
                    this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                }
                else {
                    final FluidStack fuel = this.fuelTank.drainInternal(1000, true);
                    final int burnTime = determineBurnTime(fuel);
                    if (fuel != null) {
                        fuel.amount = burnTime;
                    }
                    this.burnTank.setCapacity(burnTime);
                    this.burnTank.setFluid(fuel);
                }
            }
            else {
                this.shutdown(true);
            }
        }
    }
    
    private void shutdown(final boolean val) {
        this.shutdown = val;
    }
    
    public int dissipateHeat() {
        if (this.heat <= 0) {
            return 0;
        }
        int loss = 1;
        if (!this.isBurning()) {
            ++loss;
        }
        final double heatStage = this.getHeatLevel();
        if (heatStage > 0.55) {
            ++loss;
        }
        if (this.fuelTank.getFluidAmount() > 0) {
            final FluidStack fuelFluidStack = this.fuelTank.getFluid();
            if (fuelFluidStack != null) {
                final EngineBronzeFuel fuel = FuelManager.bronzeEngineFuel.get(fuelFluidStack.getFluid());
                if (fuel != null) {
                    loss *= fuel.getDissipationMultiplier();
                }
            }
        }
        this.heat -= loss;
        return loss;
    }
    
    public int generateHeat() {
        int generate = 0;
        if (this.isRedstoneActivated() && this.burnTank.getFluidAmount() > 0) {
            final double heatStage = this.getHeatLevel();
            if (heatStage >= 0.75) {
                generate += 3;
            }
            else if (heatStage > 0.24) {
                generate += 2;
            }
            else if (heatStage > 0.2) {
                ++generate;
            }
        }
        this.heat += generate;
        return generate;
    }
    
    private static int determineFuelValue(@Nullable final FluidStack fluidStack) {
        if (fluidStack != null) {
            final Fluid fluid = fluidStack.getFluid();
            if (FuelManager.bronzeEngineFuel.containsKey(fluid)) {
                return FuelManager.bronzeEngineFuel.get(fluid).getPowerPerCycle();
            }
        }
        return 0;
    }
    
    private static int determineBurnTime(@Nullable final FluidStack fluidStack) {
        if (fluidStack != null) {
            final Fluid fluid = fluidStack.getFluid();
            if (FuelManager.bronzeEngineFuel.containsKey(fluid)) {
                return FuelManager.bronzeEngineFuel.get(fluid).getBurnDuration();
            }
        }
        return 0;
    }
    
    @Override
    protected boolean isBurning() {
        return this.mayBurn() && this.burnTank.getFluidAmount() > 0;
    }
    
    @Override
    public int getBurnTimeRemainingScaled(final int i) {
        if (this.burnTank.getCapacity() == 0) {
            return 0;
        }
        return this.burnTank.getFluidAmount() * i / this.burnTank.getCapacity();
    }
    
    public int getOperatingTemperatureScaled(final int i) {
        return (int)Math.round(this.heat * i / (this.maxHeat * 0.2));
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        if (nbt.func_74764_b("shutdown")) {
            this.shutdown = nbt.func_74767_n("shutdown");
        }
        this.tankManager.readFromNBT(nbt);
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbt) {
        nbt = super.func_189515_b(nbt);
        nbt.func_74757_a("shutdown", this.shutdown);
        this.tankManager.writeToNBT(nbt);
        return nbt;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        data.writeBoolean(this.shutdown);
        this.tankManager.writeData(data);
        this.burnTank.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.shutdown = data.readBoolean();
        this.tankManager.readData(data);
        this.burnTank.readData(data);
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        return super.getCapability(capability, facing);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiEngineBiogas(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerEngineBiogas(player.field_71071_by, this);
    }
}
