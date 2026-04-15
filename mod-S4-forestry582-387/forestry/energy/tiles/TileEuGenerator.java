// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.tiles;

import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.fluids.ITankManager;
import forestry.energy.gui.ContainerGenerator;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.energy.gui.GuiGenerator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.render.TankRenderInfo;
import forestry.api.core.IErrorLogic;
import forestry.api.fuels.GeneratorFuel;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import forestry.modules.ModuleHelper;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.api.fuels.FuelManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.energy.inventory.InventoryGenerator;
import javax.annotation.Nullable;
import ic2.api.energy.prefab.BasicSource;
import forestry.core.fluids.FilteredTank;
import forestry.core.fluids.TankManager;
import forestry.core.network.IStreamableGui;
import forestry.core.tiles.IRenderableTile;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TileBase;

public class TileEuGenerator extends TileBase implements ISidedInventory, ILiquidTankTile, IRenderableTile, IStreamableGui
{
    private static final int maxEnergy = 30000;
    private final TankManager tankManager;
    private final FilteredTank resourceTank;
    private int tickCount;
    @Nullable
    private BasicSource ic2EnergySource;
    
    public TileEuGenerator() {
        this.tickCount = 0;
        this.setInternalInventory(new InventoryGenerator(this));
        (this.resourceTank = new FilteredTank(10000)).setFilters(FuelManager.generatorFuel.keySet());
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
        if (ModuleHelper.isModuleEnabled("forestry_compat", "industrialcraft2")) {
            this.ic2EnergySource = new BasicSource((TileEntity)this, 30000.0, 1);
        }
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        if (this.ic2EnergySource != null) {
            this.ic2EnergySource.writeToNBT(nbttagcompound);
        }
        this.tankManager.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        if (this.ic2EnergySource != null) {
            this.ic2EnergySource.readFromNBT(nbttagcompound);
        }
        this.tankManager.readFromNBT(nbttagcompound);
    }
    
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        this.tankManager.writeData(data);
    }
    
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.tankManager.readData(data);
    }
    
    public void onChunkUnload() {
        if (this.ic2EnergySource != null) {
            this.ic2EnergySource.onChunkUnload();
        }
        super.onChunkUnload();
    }
    
    public void func_145843_s() {
        if (this.ic2EnergySource != null) {
            this.ic2EnergySource.invalidate();
        }
        super.func_145843_s();
    }
    
    public void updateServerSide() {
        if (this.updateOnInterval(20)) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 0);
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        if (errorLogic.setCondition(this.ic2EnergySource == null, EnumErrorCode.NO_ENERGY_NET)) {
            return;
        }
        this.ic2EnergySource.update();
        if (this.resourceTank.getFluidAmount() > 0) {
            final GeneratorFuel fuel = FuelManager.generatorFuel.get(this.resourceTank.getFluid().getFluid());
            if (this.resourceTank.canDrainFluidType(fuel.getFuelConsumed()) && this.ic2EnergySource.getFreeCapacity() >= fuel.getEu()) {
                this.ic2EnergySource.addEnergy((double)fuel.getEu());
                ++this.tickCount;
                if (this.tickCount >= fuel.getRate()) {
                    this.tickCount = 0;
                    this.resourceTank.drain(fuel.getFuelConsumed().amount, true);
                }
            }
        }
        final boolean hasFuel = this.resourceTank.getFluidAmount() > 0;
        errorLogic.setCondition(!hasFuel, EnumErrorCode.NO_FUEL);
    }
    
    public boolean isWorking() {
        return this.resourceTank.getFluidAmount() > 0;
    }
    
    public int getResourceScaled(final int i) {
        return this.resourceTank.getFluidAmount() * i / 10000;
    }
    
    public int getStoredScaled(final int i) {
        if (this.ic2EnergySource == null) {
            return 0;
        }
        return (int)(this.ic2EnergySource.getEnergyStored() * i) / 30000;
    }
    
    public TankRenderInfo getResourceTankInfo() {
        return new TankRenderInfo((IFluidTank)this.resourceTank);
    }
    
    public TankRenderInfo getProductTankInfo() {
        return TankRenderInfo.EMPTY;
    }
    
    public void writeGuiData(final PacketBufferForestry data) {
        if (this.ic2EnergySource != null) {
            data.writeDouble(this.ic2EnergySource.getEnergyStored());
        }
    }
    
    public void readGuiData(final PacketBufferForestry data) {
        if (this.ic2EnergySource != null) {
            this.ic2EnergySource.setEnergyStored(data.readDouble());
        }
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiGenerator(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerGenerator(player.field_71071_by, this);
    }
    
    @Nonnull
    public ITankManager getTankManager() {
        return this.tankManager;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return super.hasCapability(capability, facing) || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY;
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (super.hasCapability(capability, facing)) {
            return super.getCapability(capability, facing);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        return null;
    }
}
