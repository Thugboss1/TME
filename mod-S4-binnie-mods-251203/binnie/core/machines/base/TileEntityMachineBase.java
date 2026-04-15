// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.base;

import net.minecraftforge.fluids.capability.IFluidHandler;
import binnie.core.machines.power.PowerInterface;
import buildcraft.api.mj.IMjRedstoneReceiver;
import buildcraft.api.mj.IMjReceiver;
import buildcraft.api.mj.IMjReadable;
import buildcraft.api.mj.IMjPassiveProvider;
import binnie.core.util.MjHelper;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import buildcraft.api.mj.IMjConnector;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraft.util.ResourceLocation;
import binnie.core.machines.inventory.TankSlot;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.power.TankInfo;
import binnie.core.machines.power.PowerInfo;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import binnie.core.machines.Machine;
import net.minecraftforge.fml.common.Optional;
import ic2.api.energy.tile.IEnergySink;
import net.minecraft.util.ITickable;
import binnie.core.machines.power.IPoweredMachine;
import binnie.core.machines.power.ITankMachine;
import binnie.core.machines.inventory.IInventoryMachine;
import net.minecraft.tileentity.TileEntity;

@Optional.Interface(iface = "ic2.api.energy.tile.IEnergySink", modid = "ic2")
public class TileEntityMachineBase extends TileEntity implements IInventoryMachine, ITankMachine, IPoweredMachine, ITickable, IEnergySink
{
    public IInventoryMachine getInventory() {
        final IInventoryMachine inv = Machine.getInterface(IInventoryMachine.class, this);
        return (inv == null || inv == this) ? new DefaultMachineInventory() : inv;
    }
    
    public ITankMachine getTankContainer() {
        final ITankMachine inv = Machine.getInterface(ITankMachine.class, this);
        return (inv == null || inv == this) ? DefaultTankContainer.INSTANCE : inv;
    }
    
    public IPoweredMachine getPower() {
        final IPoweredMachine inv = Machine.getInterface(IPoweredMachine.class, this);
        return (inv == null || inv == this) ? DefaultPower.INSTANCE : inv;
    }
    
    public ItemStack func_70304_b(final int index) {
        return this.getInventory().func_70304_b(index);
    }
    
    public boolean func_70300_a(final EntityPlayer entityplayer) {
        return !this.func_145837_r() && this.func_145831_w().func_175625_s(this.func_174877_v()) == this && entityplayer.func_174831_c(this.func_174877_v()) <= 64.0 && this.getInventory().func_70300_a(entityplayer);
    }
    
    public void func_70296_d() {
        super.func_70296_d();
        this.getInventory().func_70296_d();
    }
    
    public int[] func_180463_a(final EnumFacing side) {
        return this.getInventory().func_180463_a(side);
    }
    
    public boolean func_180462_a(final int i, final ItemStack itemstack, final EnumFacing j) {
        return this.getInventory().func_180462_a(i, itemstack, j);
    }
    
    public boolean func_180461_b(final int i, final ItemStack itemstack, final EnumFacing j) {
        return this.getInventory().func_180461_b(i, itemstack, j);
    }
    
    public PowerInfo getPowerInfo() {
        return this.getPower().getPowerInfo();
    }
    
    public TankInfo[] getTankInfos() {
        return this.getTankContainer().getTankInfos();
    }
    
    public boolean isTankReadOnly(final int index) {
        return this.getTankContainer().isTankReadOnly(index);
    }
    
    public boolean isLiquidValidForTank(final FluidStack liquid, final int index) {
        return this.getTankContainer().isLiquidValidForTank(liquid, index);
    }
    
    public TankSlot addTank(final int index, final String name, final int capacity) {
        return this.getTankContainer().addTank(index, name, capacity);
    }
    
    public TankSlot addTank(final int index, final ResourceLocation name, final int capacity) {
        return this.getTankContainer().addTank(index, name, capacity);
    }
    
    public IFluidTank getTank(final int index) {
        return this.getTankContainer().getTank(index);
    }
    
    public TankSlot getTankSlot(final int index) {
        return this.getTankContainer().getTankSlot(index);
    }
    
    public IFluidTank[] getTanks() {
        return this.getTankContainer().getTanks();
    }
    
    @Optional.Method(modid = "ic2")
    public double getDemandedEnergy() {
        return this.getPower().getDemandedEnergy();
    }
    
    @Optional.Method(modid = "ic2")
    public int getSinkTier() {
        return this.getPower().getSinkTier();
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        return this.getPower().injectEnergy(directionFrom, amount, voltage);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing direction) {
        return this.getPower().acceptsEnergyFrom(emitter, direction);
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return this.getPower().receiveEnergy(maxReceive, simulate);
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return this.getPower().extractEnergy(maxExtract, simulate);
    }
    
    public int getEnergyStored() {
        return this.getPower().getEnergyStored();
    }
    
    public int getMaxEnergyStored() {
        return this.getPower().getMaxEnergyStored();
    }
    
    public boolean canExtract() {
        return this.getPower().canExtract();
    }
    
    public boolean canReceive() {
        return this.getPower().canReceive();
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long extractPower(final long min, final long max, final boolean simulate) {
        return this.getPower().extractPower(min, max, simulate);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getStored() {
        return this.getPower().getStored();
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getCapacity() {
        return this.getPower().getCapacity();
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getPowerRequested() {
        return this.getPower().getPowerRequested();
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long receivePower(final long microJoules, final boolean simulate) {
        return this.getPower().receivePower(microJoules, simulate);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public boolean canConnect(@Nonnull final IMjConnector other) {
        return this.getPower().canConnect(other);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityEnergy.ENERGY && (this.canExtract() || this.canReceive())) || capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.getTankContainer() != DefaultTankContainer.INSTANCE) || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this);
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            if (facing != null) {
                final SidedInvWrapper sidedInvWrapper = new SidedInvWrapper((ISidedInventory)this.getInventory(), facing);
                return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)sidedInvWrapper);
            }
            final InvWrapper invWrapper = new InvWrapper((IInventory)this.getInventory());
            return (T)CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast((Object)invWrapper);
        }
        else {
            if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
                return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.getHandler(facing));
            }
            if (MjHelper.isMjCapability(capability)) {
                final Capability<IMjConnector> mjConnector = MjHelper.CAP_CONNECTOR;
                final Capability<IMjPassiveProvider> mjPassiveProvider = MjHelper.CAP_PASSIVE_PROVIDER;
                final Capability<IMjReadable> mjReadable = MjHelper.CAP_READABLE;
                final Capability<IMjReceiver> mjReceiver = MjHelper.CAP_RECEIVER;
                final Capability<IMjRedstoneReceiver> mjRedstoneReceiver = MjHelper.CAP_REDSTONE_RECEIVER;
                if (capability == mjPassiveProvider) {
                    return (T)mjPassiveProvider.cast((Object)this);
                }
                if (capability == mjReceiver) {
                    return (T)mjReceiver.cast((Object)this);
                }
                if (capability == mjRedstoneReceiver) {
                    return (T)mjRedstoneReceiver.cast((Object)this);
                }
                if (capability == mjReadable) {
                    return (T)mjReadable.cast((Object)this);
                }
                if (capability == mjConnector) {
                    return (T)mjConnector.cast((Object)this);
                }
            }
            return (T)super.getCapability((Capability)capability, facing);
        }
    }
    
    public PowerInterface getInterface() {
        return this.getPower().getInterface();
    }
    
    public void func_73660_a() {
    }
    
    @Nullable
    public IFluidHandler getHandler(@Nullable final EnumFacing from) {
        return this.getTankContainer().getHandler(from);
    }
    
    @Nullable
    public IFluidHandler getHandler(final int[] targetTanks) {
        return this.getTankContainer().getHandler(targetTanks);
    }
}
