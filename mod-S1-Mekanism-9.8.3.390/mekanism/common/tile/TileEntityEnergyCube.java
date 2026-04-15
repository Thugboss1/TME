// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import mekanism.common.util.LangUtils;
import mekanism.common.tier.BaseTier;
import mekanism.common.Mekanism;
import mekanism.common.base.IEnergyWrapper;
import mekanism.common.util.CableUtils;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.SideData;
import mekanism.common.util.InventoryUtils;
import mekanism.api.EnumColor;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tier.EnergyCubeTier;
import mekanism.common.base.IComparatorSupport;
import mekanism.api.IConfigCardAccess;
import mekanism.common.base.ITierUpgradeable;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

public class TileEntityEnergyCube extends TileEntityElectricBlock implements IComputerIntegration, IRedstoneControl, ISideConfiguration, ISecurityTile, ITierUpgradeable, IConfigCardAccess, IComparatorSupport
{
    private static final String[] methods;
    public EnergyCubeTier tier;
    public int currentRedstoneLevel;
    public RedstoneControl controlType;
    public int prevScale;
    public TileComponentEjector ejectorComponent;
    public TileComponentConfig configComponent;
    public TileComponentSecurity securityComponent;
    
    public TileEntityEnergyCube() {
        super("EnergyCube", 0.0);
        this.tier = EnergyCubeTier.BASIC;
        (this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.ENERGY, TransmissionType.ITEM })).addOutput(TransmissionType.ITEM, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Charge", EnumColor.DARK_BLUE, new int[] { 0 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Discharge", EnumColor.DARK_RED, new int[] { 1 }));
        this.configComponent.setConfig(TransmissionType.ITEM, new byte[] { 0, 0, 0, 0, 2, 1 });
        this.configComponent.setCanEject(TransmissionType.ITEM, false);
        this.configComponent.setIOConfig(TransmissionType.ENERGY);
        this.configComponent.setEjecting(TransmissionType.ENERGY, true);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.controlType = RedstoneControl.DISABLED;
        this.ejectorComponent = new TileComponentEjector(this);
        this.securityComponent = new TileComponentSecurity(this);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.charge(0, this);
            ChargeUtils.discharge(1, this);
            if (MekanismUtils.canFunction(this) && this.configComponent.isEjecting(TransmissionType.ENERGY)) {
                CableUtils.emit(this);
            }
            final int newScale = this.getScaledEnergyLevel(20);
            if (newScale != this.prevScale) {
                Mekanism.packetHandler.sendUpdatePacket(this);
            }
            this.prevScale = newScale;
        }
    }
    
    @Override
    public boolean upgrade(final BaseTier upgradeTier) {
        if (upgradeTier.ordinal() != this.tier.ordinal() + 1) {
            return false;
        }
        this.tier = EnergyCubeTier.values()[upgradeTier.ordinal()];
        Mekanism.packetHandler.sendUpdatePacket(this);
        this.func_70296_d();
        return true;
    }
    
    @Nonnull
    @Override
    public String func_70005_c_() {
        return LangUtils.localize("tile.EnergyCube" + this.tier.getBaseTier().getSimpleName() + ".name");
    }
    
    @Override
    public double getMaxOutput() {
        return this.tier.getOutput();
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return ChargeUtils.canBeCharged(itemstack);
        }
        return slotID != 1 || ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Override
    public boolean sideIsConsumer(final EnumFacing side) {
        return this.configComponent.hasSideForData(TransmissionType.ENERGY, this.facing, 1, side);
    }
    
    @Override
    public boolean sideIsOutput(final EnumFacing side) {
        return this.configComponent.hasSideForData(TransmissionType.ENERGY, this.facing, 2, side);
    }
    
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return true;
    }
    
    @Override
    public double getMaxEnergy() {
        return this.tier.getMaxEnergy();
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return this.configComponent.getOutput(TransmissionType.ITEM, side, this.facing).availableSlots;
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 1) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        return slotID == 0 && ChargeUtils.canBeOutputted(itemstack, true);
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityEnergyCube.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.tier.getOutput() };
            }
            case 2: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 3: {
                return new Object[] { this.getMaxEnergy() - this.getEnergy() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final EnergyCubeTier prevTier = this.tier;
            this.tier = EnergyCubeTier.values()[dataStream.readInt()];
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            if (prevTier != this.tier) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.tier.ordinal());
        data.add((Object)this.controlType.ordinal());
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.tier = EnergyCubeTier.values()[nbtTags.func_74762_e("tier")];
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        return nbtTags;
    }
    
    @Override
    public void setEnergy(final double energy) {
        if (this.tier == EnergyCubeTier.CREATIVE && energy != Double.MAX_VALUE) {
            return;
        }
        super.setEnergy(energy);
        final int newRedstoneLevel = this.getRedstoneLevel();
        if (newRedstoneLevel != this.currentRedstoneLevel) {
            this.func_70296_d();
            this.currentRedstoneLevel = newRedstoneLevel;
        }
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.getEnergy(), this.getMaxEnergy());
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
    public TileComponentEjector getEjector() {
        return this.ejectorComponent;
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
    public TileComponentSecurity getSecurity() {
        return this.securityComponent;
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.CONFIG_CARD_CAPABILITY || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.CONFIG_CARD_CAPABILITY) {
            return (T)Capabilities.CONFIG_CARD_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    static {
        methods = new String[] { "getEnergy", "getOutput", "getMaxEnergy", "getEnergyNeeded" };
    }
}
