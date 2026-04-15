// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.reactor;

import mekanism.common.Mekanism;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.api.TileNetworkList;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.generators.common.item.ItemHohlraum;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.util.InventoryUtils;
import net.minecraft.world.IBlockAccess;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.util.HeatUtils;
import mekanism.common.base.FluidHandlerWrapper;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import mekanism.common.MekanismFluids;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.FluidRegistry;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import mekanism.common.util.EmitUtils;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import mekanism.common.base.IEnergyWrapper;
import mekanism.common.util.CableUtils;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.api.IConfigurable;
import mekanism.api.IHeatTransfer;
import mekanism.api.gas.IGasHandler;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityReactorPort extends TileEntityReactorBlock implements IFluidHandlerWrapper, IGasHandler, IHeatTransfer, IConfigurable
{
    public boolean fluidEject;
    
    public TileEntityReactorPort() {
        super("name", 1.0);
        this.inventory = NonNullList.func_191197_a(0, (Object)ItemStack.field_190927_a);
    }
    
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.fluidEject = nbtTags.func_74767_n("fluidEject");
    }
    
    @Nonnull
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74757_a("fluidEject", this.fluidEject);
        return nbtTags;
    }
    
    @Override
    public boolean isFrame() {
        return false;
    }
    
    @Override
    public void onUpdate() {
        if (this.changed) {
            this.field_145850_b.func_175685_c(this.func_174877_v(), this.func_145838_q(), true);
        }
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            CableUtils.emit((IEnergyWrapper)this);
            if (this.fluidEject && this.getReactor() != null && this.getReactor().getSteamTank().getFluid() != null) {
                final IFluidTank tank = (IFluidTank)this.getReactor().getSteamTank();
                EmitUtils.forEachSide(this.func_145831_w(), this.func_174877_v(), (Iterable)EnumSet.allOf(EnumFacing.class), (tile, side) -> {
                    if (!(tile instanceof TileEntityReactorPort)) {
                        final IFluidHandler handler = (IFluidHandler)CapabilityUtils.getCapability((ICapabilityProvider)tile, CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side.func_176734_d());
                        if (handler != null && PipeUtils.canFill(handler, tank.getFluid())) {
                            tank.drain(handler.fill(tank.getFluid(), true), true);
                        }
                    }
                });
            }
        }
    }
    
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.getReactor().getWaterTank().fill(resource, doFill);
    }
    
    @Nullable
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return this.getReactor().getSteamTank().drain(maxDrain, doDrain);
    }
    
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return this.getReactor() != null && !this.fluidEject && fluid.getFluid() == FluidRegistry.WATER;
    }
    
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return this.getReactor() != null && (fluid == null || fluid.getFluid() == FluidRegistry.getFluid("steam"));
    }
    
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        if (this.getReactor() == null) {
            return PipeUtils.EMPTY;
        }
        return new FluidTankInfo[] { this.getReactor().getWaterTank().getInfo(), this.getReactor().getSteamTank().getInfo() };
    }
    
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.getReactor() != null) {
            if (stack.getGas() == MekanismFluids.Deuterium) {
                return this.getReactor().getDeuteriumTank().receive(stack, doTransfer);
            }
            if (stack.getGas() == MekanismFluids.Tritium) {
                return this.getReactor().getTritiumTank().receive(stack, doTransfer);
            }
            if (stack.getGas() == MekanismFluids.FusionFuel) {
                return this.getReactor().getFuelTank().receive(stack, doTransfer);
            }
        }
        return 0;
    }
    
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return null;
    }
    
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return type == MekanismFluids.Deuterium || type == MekanismFluids.Tritium || type == MekanismFluids.FusionFuel;
    }
    
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Nonnull
    public GasTankInfo[] getTankInfo() {
        return (this.getReactor() != null) ? new GasTankInfo[] { (GasTankInfo)this.getReactor().getDeuteriumTank(), (GasTankInfo)this.getReactor().getTritiumTank(), (GasTankInfo)this.getReactor().getFuelTank() } : IGasHandler.NONE;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == Capabilities.HEAT_TRANSFER_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || capability == Capabilities.CONFIGURABLE_CAPABILITY || super.hasCapability((Capability)capability, side));
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == Capabilities.HEAT_TRANSFER_CAPABILITY || capability == Capabilities.CONFIGURABLE_CAPABILITY) {
            return (T)this;
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper((IFluidHandlerWrapper)this, side));
        }
        return (T)super.getCapability((Capability)capability, side);
    }
    
    public boolean canOutputEnergy(final EnumFacing side) {
        return true;
    }
    
    public double getEnergy() {
        if (this.getReactor() == null) {
            return 0.0;
        }
        return this.getReactor().getBufferedEnergy();
    }
    
    public void setEnergy(final double energy) {
        if (this.getReactor() != null) {
            this.getReactor().setBufferedEnergy(energy);
        }
    }
    
    public double getMaxEnergy() {
        if (this.getReactor() == null) {
            return 0.0;
        }
        return this.getReactor().getBufferSize();
    }
    
    @Override
    public boolean sideIsOutput(final EnumFacing side) {
        return true;
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return false;
    }
    
    public double getMaxOutput() {
        return 2.147483647E9;
    }
    
    public double getTemp() {
        if (this.getReactor() != null) {
            return this.getReactor().getTemp();
        }
        return 0.0;
    }
    
    public double getInverseConductionCoefficient() {
        return 5.0;
    }
    
    public double getInsulationCoefficient(final EnumFacing side) {
        if (this.getReactor() != null) {
            return this.getReactor().getInsulationCoefficient(side);
        }
        return 0.0;
    }
    
    public void transferHeatTo(final double heat) {
        if (this.getReactor() != null) {
            this.getReactor().transferHeatTo(heat);
        }
    }
    
    public double[] simulateHeat() {
        return HeatUtils.simulate((IHeatTransfer)this);
    }
    
    public double applyTemperatureChange() {
        if (this.getReactor() != null) {
            return this.getReactor().applyTemperatureChange();
        }
        return 0.0;
    }
    
    public boolean canConnectHeat(final EnumFacing side) {
        return this.getReactor() != null;
    }
    
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        final TileEntity adj = Coord4D.get((TileEntity)this).offset(side).getTileEntity((IBlockAccess)this.field_145850_b);
        if (CapabilityUtils.hasCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d()) && !(adj instanceof TileEntityReactorBlock)) {
            return (IHeatTransfer)CapabilityUtils.getCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    @Nonnull
    public ItemStack func_70301_a(final int slotID) {
        return (ItemStack)((this.getReactor() != null && this.getReactor().isFormed()) ? this.getReactor().getInventory().get(slotID) : ItemStack.field_190927_a);
    }
    
    public int func_70302_i_() {
        return (this.getReactor() != null && this.getReactor().isFormed()) ? 1 : 0;
    }
    
    public void func_70299_a(final int slotID, @Nonnull final ItemStack itemstack) {
        if (this.getReactor() != null && this.getReactor().isFormed()) {
            this.getReactor().getInventory().set(slotID, (Object)itemstack);
            if (!itemstack.func_190926_b() && itemstack.func_190916_E() > this.func_70297_j_()) {
                itemstack.func_190920_e(this.func_70297_j_());
            }
        }
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return (this.getReactor() != null && this.getReactor().isFormed()) ? new int[] { 0 } : InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return false;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return this.getReactor() == null;
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (this.getReactor() != null && this.getReactor().isFormed() && itemstack.func_77973_b() instanceof ItemHohlraum) {
            final ItemHohlraum hohlraum = (ItemHohlraum)itemstack.func_77973_b();
            return hohlraum.getGas(itemstack) != null && hohlraum.getGas(itemstack).amount == hohlraum.getMaxGas(itemstack);
        }
        return false;
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (this.getReactor() != null && this.getReactor().isFormed() && itemstack.func_77973_b() instanceof ItemHohlraum) {
            final ItemHohlraum hohlraum = (ItemHohlraum)itemstack.func_77973_b();
            return hohlraum.getGas(itemstack) == null;
        }
        return false;
    }
    
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final boolean prevEject = this.fluidEject;
            this.fluidEject = dataStream.readBoolean();
            if (prevEject != this.fluidEject) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.fluidEject);
        return data;
    }
    
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        if (!this.field_145850_b.field_72995_K) {
            this.fluidEject = !this.fluidEject;
            final String modeText = " " + (this.fluidEject ? EnumColor.DARK_RED : EnumColor.DARK_GREEN) + LangUtils.transOutputInput(this.fluidEject) + ".";
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.GREY + LangUtils.localize("tooltip.configurator.reactorPortEject") + modeText));
            Mekanism.packetHandler.sendUpdatePacket((TileEntity)this);
            this.func_70296_d();
        }
        return EnumActionResult.SUCCESS;
    }
    
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
}
