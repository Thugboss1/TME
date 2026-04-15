// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.util.PipeUtils;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumFacing;
import mekanism.common.MekanismItems;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.config.MekanismConfig;
import mekanism.common.FluidSlot;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityBioGenerator extends TileEntityGenerator implements IFluidHandlerWrapper, ISustainedData, IComparatorSupport
{
    private static final String[] methods;
    private static FluidTankInfo[] ALL_TANKS;
    public FluidSlot bioFuelSlot;
    private int currentRedstoneLevel;
    
    public TileEntityBioGenerator() {
        super("bio", "BioGenerator", 160000.0, MekanismConfig.current().generators.bioGeneration.val() * 2.0);
        this.bioFuelSlot = new FluidSlot(24000, -1);
        this.inventory = NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!((ItemStack)this.inventory.get(0)).func_190926_b()) {
            ChargeUtils.charge(1, (IStrictEnergyStorage)this);
            final FluidStack fluid = FluidUtil.getFluidContained((ItemStack)this.inventory.get(0));
            if (fluid != null && FluidRegistry.isFluidRegistered("bioethanol")) {
                if (fluid.getFluid() == FluidRegistry.getFluid("bioethanol")) {
                    final IFluidHandler handler = (IFluidHandler)FluidUtil.getFluidHandler((ItemStack)this.inventory.get(0));
                    final FluidStack drained = handler.drain(this.bioFuelSlot.MAX_FLUID - this.bioFuelSlot.fluidStored, true);
                    if (drained != null) {
                        final FluidSlot bioFuelSlot = this.bioFuelSlot;
                        bioFuelSlot.fluidStored += drained.amount;
                    }
                }
            }
            else {
                final int fuel = this.getFuel((ItemStack)this.inventory.get(0));
                if (fuel > 0) {
                    final int fuelNeeded = this.bioFuelSlot.MAX_FLUID - this.bioFuelSlot.fluidStored;
                    if (fuel <= fuelNeeded) {
                        final FluidSlot bioFuelSlot2 = this.bioFuelSlot;
                        bioFuelSlot2.fluidStored += fuel;
                        if (!((ItemStack)this.inventory.get(0)).func_77973_b().getContainerItem((ItemStack)this.inventory.get(0)).func_190926_b()) {
                            this.inventory.set(0, (Object)((ItemStack)this.inventory.get(0)).func_77973_b().getContainerItem((ItemStack)this.inventory.get(0)));
                        }
                        else {
                            ((ItemStack)this.inventory.get(0)).func_190918_g(1);
                        }
                    }
                }
            }
        }
        if (this.canOperate()) {
            if (!this.field_145850_b.field_72995_K) {
                this.setActive(true);
            }
            this.bioFuelSlot.setFluid(this.bioFuelSlot.fluidStored - 1);
            this.setEnergy(this.electricityStored + MekanismConfig.current().generators.bioGeneration.val());
        }
        else if (!this.field_145850_b.field_72995_K) {
            this.setActive(false);
        }
        if (!this.field_145850_b.field_72995_K) {
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID != 0) {
            return slotID != 1 || ChargeUtils.canBeCharged(itemstack);
        }
        if (this.getFuel(itemstack) > 0) {
            return true;
        }
        if (FluidRegistry.isFluidRegistered("bioethanol")) {
            final FluidStack fluidContained = FluidUtil.getFluidContained(itemstack);
            if (fluidContained != null) {
                return fluidContained.getFluid() == FluidRegistry.getFluid("bioethanol");
            }
        }
        return false;
    }
    
    @Override
    public boolean canOperate() {
        return this.electricityStored < this.BASE_MAX_ENERGY && this.bioFuelSlot.fluidStored > 0 && MekanismUtils.canFunction((TileEntity)this);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.bioFuelSlot.fluidStored = nbtTags.func_74762_e("bioFuelStored");
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("bioFuelStored", this.bioFuelSlot.fluidStored);
        return nbtTags;
    }
    
    public int getFuel(final ItemStack itemstack) {
        return (itemstack.func_77973_b() == MekanismItems.BioFuel) ? 200 : 0;
    }
    
    public int getScaledFuelLevel(final int i) {
        return this.bioFuelSlot.fluidStored * i / this.bioFuelSlot.MAX_FLUID;
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return (side == MekanismUtils.getRight(this.facing)) ? new int[] { 1 } : new int[] { 0 };
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.bioFuelSlot.fluidStored = dataStream.readInt();
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.bioFuelSlot.fluidStored);
        return data;
    }
    
    public String[] getMethods() {
        return TileEntityBioGenerator.methods;
    }
    
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.electricityStored };
            }
            case 1: {
                return new Object[] { this.output };
            }
            case 2: {
                return new Object[] { this.BASE_MAX_ENERGY };
            }
            case 3: {
                return new Object[] { this.BASE_MAX_ENERGY - this.electricityStored };
            }
            case 4: {
                return new Object[] { this.bioFuelSlot.fluidStored };
            }
            case 5: {
                return new Object[] { this.bioFuelSlot.MAX_FLUID - this.bioFuelSlot.fluidStored };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        final int fuelNeeded = this.bioFuelSlot.MAX_FLUID - this.bioFuelSlot.fluidStored;
        final int fuelTransfer = Math.min(resource.amount, fuelNeeded);
        if (doFill) {
            this.bioFuelSlot.setFluid(this.bioFuelSlot.fluidStored + fuelTransfer);
        }
        return fuelTransfer;
    }
    
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return from != this.facing && fluid.getFluid() == FluidRegistry.getFluid("bioethanol");
    }
    
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        return PipeUtils.EMPTY;
    }
    
    public void writeSustainedData(final ItemStack itemStack) {
        ItemDataUtils.setInt(itemStack, "fluidStored", this.bioFuelSlot.fluidStored);
    }
    
    public void readSustainedData(final ItemStack itemStack) {
        this.bioFuelSlot.setFluid(ItemDataUtils.getInt(itemStack, "fluidStored"));
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return (side != this.facing && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability((Capability)capability, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (side != this.facing && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper((IFluidHandlerWrapper)this, side));
        }
        return (T)super.getCapability((Capability)capability, side);
    }
    
    public FluidTankInfo[] getAllTanks() {
        return TileEntityBioGenerator.ALL_TANKS;
    }
    
    public int getRedstoneLevel() {
        return Container.func_94526_b((IInventory)this);
    }
    
    static {
        methods = new String[] { "getEnergy", "getOutput", "getMaxEnergy", "getEnergyNeeded", "getBioFuel", "getBioFuelNeeded" };
        TileEntityBioGenerator.ALL_TANKS = new FluidTankInfo[0];
    }
}
