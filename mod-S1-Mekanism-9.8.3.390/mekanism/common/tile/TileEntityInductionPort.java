// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.util.ChargeUtils;
import net.minecraft.item.ItemStack;
import mekanism.common.util.InventoryUtils;
import net.minecraftforge.energy.CapabilityEnergy;
import mekanism.common.Mekanism;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import ic2.api.energy.tile.IEnergyConductor;
import ic2.api.energy.tile.IEnergyAcceptor;
import ic2.api.energy.tile.IEnergyEmitter;
import mekanism.common.integration.ic2.IC2Integration;
import mekanism.common.integration.redstoneflux.RFIntegration;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.event.EnergyTileUnloadEvent;
import net.minecraftforge.common.MinecraftForge;
import ic2.api.energy.EnergyNet;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.content.matrix.SynchronizedMatrixData;
import net.minecraft.util.EnumFacing;
import mekanism.common.util.CableUtils;
import mekanism.common.util.MekanismUtils;
import mekanism.common.integration.forgeenergy.ForgeEnergyIntegration;
import mekanism.common.integration.tesla.TeslaIntegration;
import mekanism.common.capabilities.CapabilityWrapperManager;
import net.minecraftforge.fml.common.Optional;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.IActiveState;
import mekanism.api.IConfigurable;
import mekanism.common.base.IEnergyWrapper;

@Optional.InterfaceList({ @Optional.Interface(iface = "ic2.api.energy.tile.IEnergySink", modid = "ic2"), @Optional.Interface(iface = "ic2.api.energy.tile.IEnergySource", modid = "ic2"), @Optional.Interface(iface = "ic2.api.tile.IEnergyStorage", modid = "ic2") })
public class TileEntityInductionPort extends TileEntityInductionCasing implements IEnergyWrapper, IConfigurable, IActiveState, IComparatorSupport
{
    private boolean ic2Registered;
    private int currentRedstoneLevel;
    public boolean mode;
    private CapabilityWrapperManager<IEnergyWrapper, TeslaIntegration> teslaManager;
    private CapabilityWrapperManager<IEnergyWrapper, ForgeEnergyIntegration> forgeEnergyManager;
    
    public TileEntityInductionPort() {
        super("InductionPort");
        this.ic2Registered = false;
        this.teslaManager = new CapabilityWrapperManager<IEnergyWrapper, TeslaIntegration>(IEnergyWrapper.class, TeslaIntegration.class);
        this.forgeEnergyManager = new CapabilityWrapperManager<IEnergyWrapper, ForgeEnergyIntegration>(IEnergyWrapper.class, ForgeEnergyIntegration.class);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.ic2Registered && MekanismUtils.useIC2()) {
            this.register();
        }
        if (!this.field_145850_b.field_72995_K) {
            if (this.structure != null && this.mode) {
                CableUtils.emit(this);
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    @Override
    public boolean sideIsOutput(final EnumFacing side) {
        return this.structure != null && this.mode && !((SynchronizedMatrixData)this.structure).locations.contains(Coord4D.get(this).offset(side));
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return this.structure != null && !this.mode;
    }
    
    @Optional.Method(modid = "ic2")
    public void register() {
        if (!this.field_145850_b.field_72995_K) {
            final IEnergyTile registered = EnergyNet.instance.getTile(this.field_145850_b, this.func_174877_v());
            if (registered != this) {
                if (registered != null && this.ic2Registered) {
                    MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent(registered));
                    this.ic2Registered = false;
                }
                else {
                    MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent((IEnergyTile)this));
                    this.ic2Registered = true;
                }
            }
        }
    }
    
    @Optional.Method(modid = "ic2")
    public void deregister() {
        if (!this.field_145850_b.field_72995_K) {
            final IEnergyTile registered = EnergyNet.instance.getTile(this.field_145850_b, this.func_174877_v());
            if (registered != null && this.ic2Registered) {
                MinecraftForge.EVENT_BUS.post((Event)new EnergyTileUnloadEvent(registered));
                this.ic2Registered = false;
            }
        }
    }
    
    @Override
    public double getMaxOutput() {
        return (this.structure != null) ? ((SynchronizedMatrixData)this.structure).getRemainingOutput() : 0.0;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final boolean prevMode = this.mode;
            this.mode = dataStream.readBoolean();
            if (prevMode != this.mode) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.mode);
        return data;
    }
    
    public void onAdded() {
        super.onAdded();
        if (MekanismUtils.useIC2()) {
            this.register();
        }
    }
    
    public void onChunkUnload() {
        if (MekanismUtils.useIC2()) {
            this.deregister();
        }
        super.onChunkUnload();
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        if (MekanismUtils.useIC2()) {
            this.deregister();
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.mode = nbtTags.func_74767_n("mode");
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74757_a("mode", this.mode);
        return nbtTags;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        if (this.sideIsConsumer(from)) {
            final double received = this.addEnergy(RFIntegration.fromRF(maxReceive), simulate);
            return RFIntegration.toRF(received);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        if (this.sideIsOutput(from)) {
            final double sent = this.removeEnergy(RFIntegration.fromRF(maxExtract), simulate);
            return RFIntegration.toRF(sent);
        }
        return 0;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public boolean canConnectEnergy(final EnumFacing from) {
        return this.structure != null;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getEnergyStored(final EnumFacing from) {
        return RFIntegration.toRF(this.getEnergy());
    }
    
    @Optional.Method(modid = "redstoneflux")
    public int getMaxEnergyStored(final EnumFacing from) {
        return RFIntegration.toRF(this.getMaxEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public int getSinkTier() {
        return 4;
    }
    
    @Optional.Method(modid = "ic2")
    public int getSourceTier() {
        return 4;
    }
    
    @Optional.Method(modid = "ic2")
    public int addEnergy(final int amount) {
        this.addEnergy(IC2Integration.fromEU(amount), false);
        return IC2Integration.toEUAsInt(this.getEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public boolean isTeleporterCompatible(final EnumFacing side) {
        return this.canOutputEnergy(side);
    }
    
    public boolean canOutputEnergy(final EnumFacing side) {
        return this.sideIsOutput(side);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing direction) {
        return this.sideIsConsumer(direction);
    }
    
    @Optional.Method(modid = "ic2")
    public boolean emitsEnergyTo(final IEnergyAcceptor receiver, final EnumFacing direction) {
        return this.sideIsOutput(direction) && receiver instanceof IEnergyConductor;
    }
    
    @Optional.Method(modid = "ic2")
    public int getStored() {
        return IC2Integration.toEUAsInt(this.getEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public void setStored(final int energy) {
        this.setEnergy(IC2Integration.fromEU(energy));
    }
    
    @Optional.Method(modid = "ic2")
    public int getCapacity() {
        return IC2Integration.toEUAsInt(this.getMaxEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public int getOutput() {
        return IC2Integration.toEUAsInt(this.getMaxOutput());
    }
    
    @Optional.Method(modid = "ic2")
    public double getDemandedEnergy() {
        return IC2Integration.toEU(this.getMaxEnergy() - this.getEnergy());
    }
    
    @Optional.Method(modid = "ic2")
    public double getOfferedEnergy() {
        return IC2Integration.toEU(Math.min(this.getEnergy(), this.getMaxOutput()));
    }
    
    public boolean canReceiveEnergy(final EnumFacing side) {
        return this.sideIsConsumer(side);
    }
    
    @Optional.Method(modid = "ic2")
    public double getOutputEnergyUnitsPerTick() {
        return IC2Integration.toEU(this.getMaxOutput());
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing direction, final double amount, final double voltage) {
        final TileEntity tile = MekanismUtils.getTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(direction));
        if (tile == null || CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, direction.func_176734_d())) {
            return amount;
        }
        return amount - IC2Integration.toEU(this.acceptEnergy(direction, IC2Integration.fromEU(amount), false));
    }
    
    @Optional.Method(modid = "ic2")
    public void drawEnergy(final double amount) {
        this.removeEnergy(IC2Integration.fromEU(amount), false);
    }
    
    public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        return (side == null || this.sideIsConsumer(side)) ? this.addEnergy(amount, simulate) : 0.0;
    }
    
    public double pullEnergy(final EnumFacing side, final double amount, final boolean simulate) {
        return (side == null || this.sideIsOutput(side)) ? this.removeEnergy(amount, simulate) : 0.0;
    }
    
    @Override
    public EnumActionResult onSneakRightClick(final EntityPlayer player, final EnumFacing side) {
        if (!this.field_145850_b.field_72995_K) {
            this.mode = !this.mode;
            final String modeText = " " + (this.mode ? EnumColor.DARK_RED : EnumColor.DARK_GREEN) + LangUtils.transOutputInput(this.mode) + ".";
            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.GREY + LangUtils.localize("tooltip.configurator.inductionPortMode") + modeText));
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.func_70296_d();
        }
        return EnumActionResult.SUCCESS;
    }
    
    @Override
    public EnumActionResult onRightClick(final EntityPlayer player, final EnumFacing side) {
        return EnumActionResult.PASS;
    }
    
    @Override
    public boolean getActive() {
        return this.mode;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.mode = active;
    }
    
    @Override
    public boolean renderUpdate() {
        return true;
    }
    
    @Override
    public boolean lightUpdate() {
        return false;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_ACCEPTOR_CAPABILITY || capability == Capabilities.ENERGY_OUTPUTTER_CAPABILITY || capability == Capabilities.CONFIGURABLE_CAPABILITY || capability == CapabilityEnergy.ENERGY || this.isTesla(capability, facing) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == Capabilities.ENERGY_STORAGE_CAPABILITY || capability == Capabilities.ENERGY_ACCEPTOR_CAPABILITY || capability == Capabilities.ENERGY_OUTPUTTER_CAPABILITY || capability == Capabilities.CONFIGURABLE_CAPABILITY) {
            return (T)this;
        }
        if (this.isTesla(capability, facing)) {
            return (T)this.teslaManager.getWrapper(this, facing);
        }
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)CapabilityEnergy.ENERGY.cast((Object)this.forgeEnergyManager.getWrapper(this, facing));
        }
        return super.getCapability(capability, facing);
    }
    
    private boolean isTesla(@Nonnull final Capability capability, final EnumFacing side) {
        return capability == Capabilities.TESLA_HOLDER_CAPABILITY || (capability == Capabilities.TESLA_CONSUMER_CAPABILITY && this.sideIsConsumer(side)) || (capability == Capabilities.TESLA_PRODUCER_CAPABILITY && this.sideIsOutput(side));
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) ? (this.mode ? TileEntityInductionPort.CHARGE_SLOT : TileEntityInductionPort.DISCHARGE_SLOT) : InventoryUtils.EMPTY;
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        if (slot == 0) {
            return ChargeUtils.canBeCharged(stack);
        }
        return slot == 1 && ChargeUtils.canBeDischarged(stack);
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.field_145850_b.field_72995_K ? (!this.clientHasStructure) : (this.structure == null);
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.getEnergy(), this.getMaxEnergy());
    }
}
