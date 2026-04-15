// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.api.Chunk3D;
import java.util.HashSet;
import net.minecraft.util.math.ChunkPos;
import java.util.Set;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.util.InventoryUtils;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import mekanism.common.util.HeatUtils;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.common.util.FluidContainerUtils;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.config.MekanismConfig;
import net.minecraft.util.EnumFacing;
import mekanism.api.TileNetworkList;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import mekanism.common.util.MekanismUtils;
import java.util.UUID;
import mekanism.common.Mekanism;
import mekanism.common.frequency.FrequencyManager;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.base.IEnergyWrapper;
import mekanism.common.util.CableUtils;
import mekanism.common.Upgrade;
import mekanism.common.SideData;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.api.transmitters.TransmissionType;
import java.util.ArrayList;
import mekanism.common.tile.component.TileComponentUpgrade;
import mekanism.common.tile.component.TileComponentChunkLoader;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.frequency.Frequency;
import java.util.List;
import mekanism.common.content.entangloporter.InventoryFrequency;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.chunkloading.IChunkLoader;
import mekanism.common.security.ISecurityTile;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.api.IHeatTransfer;
import mekanism.api.gas.IGasHandler;
import mekanism.common.frequency.IFrequencyHandler;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.common.base.ITankManager;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public class TileEntityQuantumEntangloporter extends TileEntityElectricBlock implements ISideConfiguration, ITankManager, IFluidHandlerWrapper, IFrequencyHandler, IGasHandler, IHeatTransfer, IComputerIntegration, ISecurityTile, IChunkLoader, IUpgradeTile
{
    private static final int INV_SIZE = 1;
    private static final String[] methods;
    public InventoryFrequency frequency;
    public double heatToAbsorb;
    public double lastTransferLoss;
    public double lastEnvironmentLoss;
    public List<Frequency> publicCache;
    public List<Frequency> privateCache;
    public TileComponentEjector ejectorComponent;
    public TileComponentConfig configComponent;
    public TileComponentSecurity securityComponent;
    public TileComponentChunkLoader chunkLoaderComponent;
    public TileComponentUpgrade upgradeComponent;
    
    public TileEntityQuantumEntangloporter() {
        super("QuantumEntangloporter", 0.0);
        this.heatToAbsorb = 0.0;
        this.publicCache = new ArrayList<Frequency>();
        this.privateCache = new ArrayList<Frequency>();
        this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.ITEM, TransmissionType.FLUID, TransmissionType.GAS, TransmissionType.ENERGY, TransmissionType.HEAT });
        for (final TransmissionType type : TransmissionType.values()) {
            if (type != TransmissionType.HEAT) {
                this.configComponent.setIOConfig(type);
            }
            else {
                this.configComponent.setInputConfig(type);
            }
        }
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        this.configComponent.getOutputs(TransmissionType.ITEM).get(2).availableSlots = new int[] { 0 };
        this.configComponent.getOutputs(TransmissionType.FLUID).get(2).availableSlots = new int[] { 0 };
        this.configComponent.getOutputs(TransmissionType.GAS).get(2).availableSlots = new int[] { 1 };
        (this.ejectorComponent = new TileComponentEjector(this)).setOutputData(TransmissionType.ITEM, this.configComponent.getOutputs(TransmissionType.ITEM).get(2));
        this.ejectorComponent.setOutputData(TransmissionType.FLUID, this.configComponent.getOutputs(TransmissionType.FLUID).get(2));
        this.ejectorComponent.setOutputData(TransmissionType.GAS, this.configComponent.getOutputs(TransmissionType.GAS).get(2));
        this.securityComponent = new TileComponentSecurity(this);
        this.chunkLoaderComponent = new TileComponentChunkLoader(this);
        (this.upgradeComponent = new TileComponentUpgrade(this, 0)).clearSupportedTypes();
        this.upgradeComponent.setSupported(Upgrade.ANCHOR);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            if (this.configComponent.isEjecting(TransmissionType.ENERGY)) {
                CableUtils.emit(this);
            }
            final double[] loss = this.simulateHeat();
            this.applyTemperatureChange();
            this.lastTransferLoss = loss[0];
            this.lastEnvironmentLoss = loss[1];
            final FrequencyManager manager = this.getManager(this.frequency);
            final Frequency lastFreq = this.frequency;
            if (manager != null) {
                if (this.frequency != null && !this.frequency.valid) {
                    this.frequency = (InventoryFrequency)manager.validateFrequency(this.getSecurity().getOwnerUUID(), Coord4D.get(this), this.frequency);
                    this.func_70296_d();
                }
                if (this.frequency != null) {
                    this.frequency = (InventoryFrequency)manager.update(Coord4D.get(this), this.frequency);
                    if (this.frequency == null) {
                        this.func_70296_d();
                    }
                }
            }
            else {
                this.frequency = null;
                if (lastFreq != null) {
                    this.func_70296_d();
                }
            }
        }
    }
    
    private boolean hasFrequency() {
        return this.frequency != null && this.frequency.valid;
    }
    
    @Override
    public void func_145843_s() {
        super.func_145843_s();
        if (!this.field_145850_b.field_72995_K && this.frequency != null) {
            final FrequencyManager manager = this.getManager(this.frequency);
            if (manager != null) {
                manager.deactivate(Coord4D.get(this));
            }
        }
    }
    
    @Override
    public Frequency getFrequency(final FrequencyManager manager) {
        if (manager == Mekanism.securityFrequencies) {
            return this.getSecurity().getFrequency();
        }
        return this.frequency;
    }
    
    public FrequencyManager getManager(final Frequency freq) {
        if (this.getSecurity().getOwnerUUID() == null || freq == null) {
            return null;
        }
        if (freq.isPublic()) {
            return Mekanism.publicEntangloporters;
        }
        if (!Mekanism.privateEntangloporters.containsKey(this.getSecurity().getOwnerUUID())) {
            final FrequencyManager manager = new FrequencyManager(InventoryFrequency.class, "Entangloporter", this.getSecurity().getOwnerUUID());
            Mekanism.privateEntangloporters.put(this.getSecurity().getOwnerUUID(), manager);
            manager.createOrLoad(this.field_145850_b);
        }
        return Mekanism.privateEntangloporters.get(this.getSecurity().getOwnerUUID());
    }
    
    public void setFrequency(final String name, final boolean publicFreq) {
        final FrequencyManager manager = this.getManager(new InventoryFrequency(name, null).setPublic(publicFreq));
        manager.deactivate(Coord4D.get(this));
        for (final Frequency freq : manager.getFrequencies()) {
            if (freq.name.equals(name)) {
                this.frequency = (InventoryFrequency)freq;
                this.frequency.activeCoords.add(Coord4D.get(this));
                this.func_70296_d();
                return;
            }
        }
        final Frequency freq2 = new InventoryFrequency(name, this.getSecurity().getOwnerUUID()).setPublic(publicFreq);
        freq2.activeCoords.add(Coord4D.get(this));
        manager.addFrequency(freq2);
        this.frequency = (InventoryFrequency)freq2;
        MekanismUtils.saveChunk(this);
        this.func_70296_d();
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("frequency")) {
            this.frequency = new InventoryFrequency(nbtTags.func_74775_l("frequency"));
            this.frequency.valid = false;
        }
        final NBTTagList tagList = nbtTags.func_150295_c("upgradesInv", 10);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a);
        for (int tagCount = 0; tagCount < tagList.func_74745_c(); ++tagCount) {
            final NBTTagCompound tagCompound = tagList.func_150305_b(tagCount);
            final byte slotID = tagCompound.func_74771_c("Slot");
            if (slotID >= 0 && slotID < this.inventory.size()) {
                this.inventory.set((int)slotID, (Object)new ItemStack(tagCompound));
            }
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.frequency != null) {
            final NBTTagCompound frequencyTag = new NBTTagCompound();
            this.frequency.write(frequencyTag);
            nbtTags.func_74782_a("frequency", (NBTBase)frequencyTag);
        }
        final NBTTagList tagList = new NBTTagList();
        for (int slotCount = 0; slotCount < this.inventory.size(); ++slotCount) {
            final ItemStack stackInSlot = (ItemStack)this.inventory.get(slotCount);
            if (!stackInSlot.func_190926_b()) {
                final NBTTagCompound tagCompound = new NBTTagCompound();
                tagCompound.func_74774_a("Slot", (byte)slotCount);
                stackInSlot.func_77955_b(tagCompound);
                tagList.func_74742_a((NBTBase)tagCompound);
            }
        }
        nbtTags.func_74782_a("upgradesInv", (NBTBase)tagList);
        return nbtTags;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                final String name = PacketHandler.readString(dataStream);
                final boolean isPublic = dataStream.readBoolean();
                this.setFrequency(name, isPublic);
            }
            else if (type == 1) {
                final String freq = PacketHandler.readString(dataStream);
                final boolean isPublic = dataStream.readBoolean();
                final FrequencyManager manager = this.getManager(new InventoryFrequency(freq, null).setPublic(isPublic));
                if (manager != null) {
                    manager.remove(freq, this.getSecurity().getOwnerUUID());
                }
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.lastTransferLoss = dataStream.readDouble();
            this.lastEnvironmentLoss = dataStream.readDouble();
            if (dataStream.readBoolean()) {
                this.frequency = new InventoryFrequency(dataStream);
            }
            else {
                this.frequency = null;
            }
            this.publicCache.clear();
            this.privateCache.clear();
            for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                this.publicCache.add(new InventoryFrequency(dataStream));
            }
            for (int amount = dataStream.readInt(), i = 0; i < amount; ++i) {
                this.privateCache.add(new InventoryFrequency(dataStream));
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.lastTransferLoss);
        data.add((Object)this.lastEnvironmentLoss);
        if (this.frequency != null) {
            data.add((Object)true);
            this.frequency.write(data);
        }
        else {
            data.add((Object)false);
        }
        data.add((Object)Mekanism.publicEntangloporters.getFrequencies().size());
        for (final Frequency freq : Mekanism.publicEntangloporters.getFrequencies()) {
            freq.write(data);
        }
        final FrequencyManager manager = this.getManager(new InventoryFrequency(null, null).setPublic(false));
        if (manager != null) {
            data.add((Object)manager.getFrequencies().size());
            for (final Frequency freq2 : manager.getFrequencies()) {
                freq2.write(data);
            }
        }
        else {
            data.add((Object)0);
        }
        return data;
    }
    
    @Override
    public boolean sideIsOutput(final EnumFacing side) {
        return this.hasFrequency() && this.configComponent.hasSideForData(TransmissionType.ENERGY, this.facing, 2, side);
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return this.hasFrequency() && this.configComponent.hasSideForData(TransmissionType.ENERGY, this.facing, 1, side);
    }
    
    @Override
    public double getMaxOutput() {
        return this.hasFrequency() ? MekanismConfig.current().general.quantumEntangloporterEnergyTransfer.val() : 0.0;
    }
    
    @Override
    public double getEnergy() {
        return this.hasFrequency() ? this.frequency.storedEnergy : 0.0;
    }
    
    @Override
    public void setEnergy(final double energy) {
        if (this.hasFrequency()) {
            this.frequency.storedEnergy = Math.min(MekanismConfig.current().general.quantumEntangloporterEnergyTransfer.val(), energy);
        }
    }
    
    @Override
    public double getMaxEnergy() {
        return this.hasFrequency() ? MekanismConfig.current().general.quantumEntangloporterEnergyTransfer.val() : 0.0;
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.frequency.storedFluid.fill(resource, doFill);
    }
    
    @Nullable
    @Override
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return this.frequency.storedFluid.drain(maxDrain, doDrain);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return this.hasFrequency() && this.configComponent.getOutput(TransmissionType.FLUID, from, this.facing).ioState == SideData.IOState.INPUT && FluidContainerUtils.canFill(this.frequency.storedFluid.getFluid(), fluid);
    }
    
    @Override
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return this.hasFrequency() && this.configComponent.getOutput(TransmissionType.FLUID, from, this.facing).ioState == SideData.IOState.OUTPUT && FluidContainerUtils.canDrain(this.frequency.storedFluid.getFluid(), fluid);
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        if (this.hasFrequency() && this.configComponent.getOutput(TransmissionType.FLUID, from, this.facing).ioState != SideData.IOState.OFF) {
            return new FluidTankInfo[] { this.frequency.storedFluid.getInfo() };
        }
        return PipeUtils.EMPTY;
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return this.hasFrequency() ? new FluidTankInfo[] { this.frequency.storedFluid.getInfo() } : PipeUtils.EMPTY;
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        return this.hasFrequency() ? this.frequency.storedGas.receive(stack, doTransfer) : 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return this.hasFrequency() ? this.frequency.storedGas.draw(amount, doTransfer) : null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.hasFrequency() && this.configComponent.getOutput(TransmissionType.GAS, side, this.facing).ioState == SideData.IOState.INPUT && (this.frequency.storedGas.getGasType() == null || type == this.frequency.storedGas.getGasType());
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return this.hasFrequency() && this.configComponent.getOutput(TransmissionType.GAS, side, this.facing).ioState == SideData.IOState.OUTPUT && (this.frequency.storedGas.getGasType() == null || type == this.frequency.storedGas.getGasType());
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return this.hasFrequency() ? new GasTankInfo[] { this.frequency.storedGas } : IGasHandler.NONE;
    }
    
    @Override
    public boolean handleInventory() {
        return false;
    }
    
    public NonNullList<ItemStack> getInventory() {
        return this.hasFrequency() ? this.frequency.inventory : null;
    }
    
    @Override
    public double getTemp() {
        return this.hasFrequency() ? this.frequency.temperature : 0.0;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return 1.0;
    }
    
    @Override
    public double getInsulationCoefficient(final EnumFacing side) {
        return 1000.0;
    }
    
    @Override
    public void transferHeatTo(final double heat) {
        this.heatToAbsorb += heat;
    }
    
    @Override
    public double[] simulateHeat() {
        return HeatUtils.simulate(this);
    }
    
    @Override
    public double applyTemperatureChange() {
        if (this.hasFrequency()) {
            final InventoryFrequency frequency = this.frequency;
            frequency.temperature += this.heatToAbsorb;
        }
        this.heatToAbsorb = 0.0;
        return this.hasFrequency() ? this.frequency.temperature : 0.0;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return this.hasFrequency() && this.configComponent.getOutput(TransmissionType.HEAT, side, this.facing).ioState != SideData.IOState.OFF;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        final TileEntity adj = Coord4D.get(this).offset(side).getTileEntity((IBlockAccess)this.field_145850_b);
        if (this.hasFrequency() && this.configComponent.getOutput(TransmissionType.HEAT, side, this.facing).ioState == SideData.IOState.INPUT && CapabilityUtils.hasCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
            return CapabilityUtils.getCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    @Override
    public boolean func_180462_a(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return this.hasFrequency() && this.configComponent.getOutput(TransmissionType.ITEM, side, this.facing).ioState == SideData.IOState.INPUT;
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (this.hasFrequency() && this.configComponent.getOutput(TransmissionType.ITEM, side, this.facing).ioState != SideData.IOState.OFF) {
            return new int[] { 0 };
        }
        return InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return this.hasFrequency() && this.configComponent.getOutput(TransmissionType.ITEM, side, this.facing).ioState == SideData.IOState.OUTPUT;
    }
    
    @Override
    public Object[] getTanks() {
        if (!this.hasFrequency()) {
            return null;
        }
        return new Object[] { this.frequency.storedFluid, this.frequency.storedGas };
    }
    
    @Override
    public TileComponentConfig getConfig() {
        return this.configComponent;
    }
    
    @Override
    public EnumFacing getOrientation() {
        return this.facing;
    }
    
    @Override
    public TileComponentEjector getEjector() {
        return this.ejectorComponent;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == Capabilities.HEAT_TRANSFER_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            return (T)this;
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (this.configComponent.isCapabilityDisabled(capability, side, this.facing)) {
            return true;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == Capabilities.HEAT_TRANSFER_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return side != null && (!this.hasFrequency() || this.configComponent.isCapabilityDisabled(capability, side, this.facing));
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityQuantumEntangloporter.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        if (method != 0) {
            throw new NoSuchMethodException();
        }
        if (!(arguments[0] instanceof String) || !(arguments[1] instanceof Boolean)) {
            return new Object[] { "Invalid parameters." };
        }
        final String freq = ((String)arguments[0]).trim();
        final boolean isPublic = (boolean)arguments[1];
        this.setFrequency(freq, isPublic);
        return new Object[] { "Frequency set." };
    }
    
    @Override
    public TileComponentChunkLoader getChunkLoader() {
        return this.chunkLoaderComponent;
    }
    
    @Override
    public Set<ChunkPos> getChunkSet() {
        final Set<ChunkPos> ret = new HashSet<ChunkPos>();
        ret.add(new Chunk3D(Coord4D.get(this)).getPos());
        return ret;
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
    }
    
    static {
        methods = new String[] { "setFrequency" };
    }
}
