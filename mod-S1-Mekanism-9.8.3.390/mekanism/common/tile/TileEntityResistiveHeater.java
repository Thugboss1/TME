// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import mekanism.common.util.HeatUtils;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import mekanism.common.Mekanism;
import mekanism.common.config.MekanismConfig;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.api.IHeatTransfer;
import mekanism.common.tile.prefab.TileEntityEffectsBlock;

public class TileEntityResistiveHeater extends TileEntityEffectsBlock implements IHeatTransfer, IComputerIntegration, IRedstoneControl, ISecurityTile
{
    private static final int[] SLOTS;
    private static final String[] methods;
    public double energyUsage;
    public double temperature;
    public double heatToAbsorb;
    public boolean isActive;
    public boolean clientActive;
    public int updateDelay;
    public float soundScale;
    public double lastEnvironmentLoss;
    public RedstoneControl controlType;
    public TileComponentSecurity securityComponent;
    
    public TileEntityResistiveHeater() {
        super("machine.resistiveheater", "ResistiveHeater", BlockStateMachine.MachineType.RESISTIVE_HEATER.getStorage());
        this.energyUsage = 100.0;
        this.heatToAbsorb = 0.0;
        this.soundScale = 1.0f;
        this.controlType = RedstoneControl.DISABLED;
        this.securityComponent = new TileComponentSecurity(this);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(TileEntityResistiveHeater.SLOTS.length, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.field_145850_b.field_72995_K && this.updateDelay > 0) {
            --this.updateDelay;
            if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
        if (!this.field_145850_b.field_72995_K) {
            boolean packet = false;
            if (this.updateDelay > 0) {
                --this.updateDelay;
                if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                    packet = true;
                }
            }
            ChargeUtils.discharge(0, this);
            double toUse = 0.0;
            if (MekanismUtils.canFunction(this)) {
                toUse = Math.min(this.getEnergy(), this.energyUsage);
                this.heatToAbsorb += toUse / MekanismConfig.current().general.energyPerHeat.val();
                this.setEnergy(this.getEnergy() - toUse);
            }
            this.setActive(toUse > 0.0);
            final double[] loss = this.simulateHeat();
            this.applyTemperatureChange();
            this.lastEnvironmentLoss = loss[1];
            final float newSoundScale = (float)Math.max(0.0, toUse / 100000.0);
            if (Math.abs(newSoundScale - this.soundScale) > 0.01) {
                packet = true;
            }
            this.soundScale = newSoundScale;
            if (packet) {
                Mekanism.packetHandler.sendUpdatePacket(this);
            }
        }
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return side == MekanismUtils.getLeft(this.facing) || side == MekanismUtils.getRight(this.facing);
    }
    
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.energyUsage = nbtTags.func_74769_h("energyUsage");
        this.temperature = nbtTags.func_74769_h("temperature");
        final boolean func_74767_n = nbtTags.func_74767_n("isActive");
        this.isActive = func_74767_n;
        this.clientActive = func_74767_n;
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
        this.maxEnergy = this.energyUsage * 400.0;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74780_a("energyUsage", this.energyUsage);
        nbtTags.func_74780_a("temperature", this.temperature);
        nbtTags.func_74757_a("isActive", this.isActive);
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        return nbtTags;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            this.energyUsage = MekanismUtils.convertToJoules(dataStream.readInt());
            this.maxEnergy = this.energyUsage * 400.0;
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.energyUsage = dataStream.readDouble();
            this.temperature = dataStream.readDouble();
            this.clientActive = dataStream.readBoolean();
            this.maxEnergy = dataStream.readDouble();
            this.soundScale = dataStream.readFloat();
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            this.lastEnvironmentLoss = dataStream.readDouble();
            if (this.updateDelay == 0 && this.clientActive != this.isActive) {
                this.updateDelay = MekanismConfig.current().general.UPDATE_DELAY.val();
                this.isActive = this.clientActive;
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.energyUsage);
        data.add((Object)this.temperature);
        data.add((Object)this.isActive);
        data.add((Object)this.maxEnergy);
        data.add((Object)this.soundScale);
        data.add((Object)this.controlType.ordinal());
        data.add((Object)this.lastEnvironmentLoss);
        return data;
    }
    
    @Override
    public double getTemp() {
        return this.temperature;
    }
    
    @Override
    public double getInverseConductionCoefficient() {
        return 5.0;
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
        this.temperature += this.heatToAbsorb;
        this.heatToAbsorb = 0.0;
        return this.temperature;
    }
    
    @Override
    public boolean canConnectHeat(final EnumFacing side) {
        return true;
    }
    
    @Override
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        final TileEntity adj = Coord4D.get(this).offset(side).getTileEntity((IBlockAccess)this.field_145850_b);
        if (CapabilityUtils.hasCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
            return CapabilityUtils.getCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
        }
        return null;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.HEAT_TRANSFER_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            return (T)Capabilities.HEAT_TRANSFER_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public boolean getActive() {
        return this.isActive;
    }
    
    @Override
    public void setActive(final boolean active) {
        this.isActive = active;
        if (this.clientActive != active && this.updateDelay == 0) {
            Mekanism.packetHandler.sendUpdatePacket(this);
            this.updateDelay = 10;
            this.clientActive = active;
        }
    }
    
    @Override
    public boolean renderUpdate() {
        return false;
    }
    
    @Override
    public boolean lightUpdate() {
        return true;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityResistiveHeater.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 2: {
                return new Object[] { this.temperature };
            }
            case 3: {
                if (arguments.length == 1 && arguments[0] instanceof Double) {
                    this.energyUsage = (double)arguments[0];
                    return new Object[] { "Set energy usage." };
                }
                return new Object[] { "Invalid parameters." };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public RedstoneControl getControlType() {
        return this.controlType;
    }
    
    @Override
    public void setControlType(final RedstoneControl type) {
        this.controlType = type;
    }
    
    @Override
    public boolean canPulse() {
        return false;
    }
    
    @Override
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return TileEntityResistiveHeater.SLOTS;
    }
    
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        return ChargeUtils.canBeDischarged(stack);
    }
    
    static {
        SLOTS = new int[] { 0 };
        methods = new String[] { "getEnergy", "getMaxEnergy", "getTemperature", "setEnergyUsage" };
    }
}
