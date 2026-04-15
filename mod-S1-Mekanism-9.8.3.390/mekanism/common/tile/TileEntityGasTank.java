// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.network.PacketTileEntity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import mekanism.api.gas.IGasItem;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import mekanism.common.util.LangUtils;
import mekanism.common.Mekanism;
import mekanism.common.tier.BaseTier;
import mekanism.common.util.GasUtils;
import mekanism.api.gas.GasStack;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.TileUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.SideData;
import mekanism.common.util.InventoryUtils;
import mekanism.api.EnumColor;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.tier.GasTankTier;
import mekanism.api.gas.GasTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.base.ITierUpgradeable;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.base.IRedstoneControl;
import mekanism.api.gas.IGasHandler;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public class TileEntityGasTank extends TileEntityContainerBlock implements IGasHandler, IRedstoneControl, ISideConfiguration, ISecurityTile, ITierUpgradeable, IComputerIntegration, IComparatorSupport
{
    private static final String[] methods;
    public GasTank gasTank;
    public GasTankTier tier;
    public GasMode dumping;
    public int currentGasAmount;
    public int currentRedstoneLevel;
    public RedstoneControl controlType;
    public TileComponentEjector ejectorComponent;
    public TileComponentConfig configComponent;
    public TileComponentSecurity securityComponent;
    
    public TileEntityGasTank() {
        super("GasTank");
        this.tier = GasTankTier.BASIC;
        (this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.GAS, TransmissionType.ITEM })).addOutput(TransmissionType.ITEM, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Fill", EnumColor.DARK_BLUE, new int[] { 0 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Empty", EnumColor.DARK_RED, new int[] { 1 }));
        this.configComponent.setConfig(TransmissionType.ITEM, new byte[] { 2, 1, 0, 0, 0, 0 });
        this.configComponent.setCanEject(TransmissionType.ITEM, false);
        this.configComponent.setIOConfig(TransmissionType.GAS);
        this.configComponent.setEjecting(TransmissionType.GAS, true);
        this.gasTank = new GasTank(this.tier.getStorage());
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.dumping = GasMode.IDLE;
        this.controlType = RedstoneControl.DISABLED;
        this.ejectorComponent = new TileComponentEjector(this);
        this.securityComponent = new TileComponentSecurity(this);
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            TileUtils.drawGas((ItemStack)this.inventory.get(0), this.gasTank, this.tier != GasTankTier.CREATIVE);
            if (TileUtils.receiveGas((ItemStack)this.inventory.get(1), this.gasTank) && this.tier == GasTankTier.CREATIVE && this.gasTank.getGas() != null) {
                this.gasTank.getGas().amount = Integer.MAX_VALUE;
            }
            if (this.gasTank.getGas() != null && MekanismUtils.canFunction(this) && (this.tier == GasTankTier.CREATIVE || this.dumping != GasMode.DUMPING) && this.configComponent.isEjecting(TransmissionType.GAS)) {
                final GasStack toSend = new GasStack(this.gasTank.getGas().getGas(), Math.min(this.gasTank.getStored(), this.tier.getOutput()));
                this.gasTank.draw(GasUtils.emit(toSend, this, this.configComponent.getSidesForData(TransmissionType.GAS, this.facing, 2)), this.tier != GasTankTier.CREATIVE);
            }
            if (this.tier != GasTankTier.CREATIVE) {
                if (this.dumping == GasMode.DUMPING) {
                    this.gasTank.draw(this.tier.getStorage() / 400, true);
                }
                if (this.dumping == GasMode.DUMPING_EXCESS && this.gasTank.getNeeded() < this.tier.getOutput()) {
                    this.gasTank.draw(this.tier.getOutput() - this.gasTank.getNeeded(), true);
                }
            }
            final int newGasAmount = this.gasTank.getStored();
            if (newGasAmount != this.currentGasAmount) {
                MekanismUtils.saveChunk(this);
            }
            this.currentGasAmount = newGasAmount;
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.func_70296_d();
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    @Override
    public boolean upgrade(final BaseTier upgradeTier) {
        if (upgradeTier.ordinal() != this.tier.ordinal() + 1) {
            return false;
        }
        this.tier = GasTankTier.values()[upgradeTier.ordinal()];
        this.gasTank.setMaxGas(this.tier.getStorage());
        Mekanism.packetHandler.sendUpdatePacket(this);
        this.func_70296_d();
        return true;
    }
    
    @Nonnull
    @Override
    public String func_70005_c_() {
        return LangUtils.localize("tile.GasTank" + this.tier.getBaseTier().getSimpleName() + ".name");
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 1) {
            return itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).getGas(itemstack) == null;
        }
        return slotID == 0 && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).getGas(itemstack) != null && ((IGasItem)itemstack.func_77973_b()).getGas(itemstack).amount == ((IGasItem)itemstack.func_77973_b()).getMaxGas(itemstack);
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return itemstack.func_77973_b() instanceof IGasItem && (this.gasTank.getGas() == null || ((IGasItem)itemstack.func_77973_b()).canReceiveGas(itemstack, this.gasTank.getGas().getGas()));
        }
        return slotID == 1 && itemstack.func_77973_b() instanceof IGasItem && (this.gasTank.getGas() == null || ((IGasItem)itemstack.func_77973_b()).canProvideGas(itemstack, this.gasTank.getGas().getGas()));
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return this.configComponent.getOutput(TransmissionType.ITEM, side, this.facing).availableSlots;
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.tier == GasTankTier.CREATIVE) {
            return (stack != null) ? stack.amount : 0;
        }
        return this.gasTank.receive(stack, doTransfer);
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        if (this.canDrawGas(side, null)) {
            return this.gasTank.draw(amount, doTransfer && this.tier != GasTankTier.CREATIVE);
        }
        return null;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return this.configComponent.hasSideForData(TransmissionType.GAS, this.facing, 2, side) && this.gasTank.canDraw(type);
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.configComponent.hasSideForData(TransmissionType.GAS, this.facing, 1, side) && this.gasTank.canReceive(type);
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.gasTank };
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.GAS_HANDLER_CAPABILITY || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return (T)Capabilities.GAS_HANDLER_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return this.configComponent.isCapabilityDisabled(capability, side, this.facing) || super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                final int index = (this.dumping.ordinal() + 1) % GasMode.values().length;
                this.dumping = GasMode.values()[index];
            }
            for (final EntityPlayer player : this.playersUsing) {
                Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage((TILE)this), (EntityPlayerMP)player);
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final GasTankTier prevTier = this.tier;
            this.tier = GasTankTier.values()[dataStream.readInt()];
            this.gasTank.setMaxGas(this.tier.getStorage());
            TileUtils.readTankData(dataStream, this.gasTank);
            this.dumping = GasMode.values()[dataStream.readInt()];
            this.controlType = RedstoneControl.values()[dataStream.readInt()];
            if (prevTier != this.tier) {
                MekanismUtils.updateBlock(this.field_145850_b, this.func_174877_v());
            }
        }
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.tier = GasTankTier.values()[nbtTags.func_74762_e("tier")];
        this.gasTank.read(nbtTags.func_74775_l("gasTank"));
        this.dumping = GasMode.values()[nbtTags.func_74762_e("dumping")];
        this.controlType = RedstoneControl.values()[nbtTags.func_74762_e("controlType")];
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("tier", this.tier.ordinal());
        nbtTags.func_74782_a("gasTank", (NBTBase)this.gasTank.write(new NBTTagCompound()));
        nbtTags.func_74768_a("dumping", this.dumping.ordinal());
        nbtTags.func_74768_a("controlType", this.controlType.ordinal());
        return nbtTags;
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.tier.ordinal());
        TileUtils.addTankData(data, this.gasTank);
        data.add((Object)this.dumping.ordinal());
        data.add((Object)this.controlType.ordinal());
        return data;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.gasTank.getStored(), this.gasTank.getMaxGas());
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
    public String[] getMethods() {
        return TileEntityGasTank.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.gasTank.getMaxGas() };
            }
            case 1: {
                return new Object[] { this.gasTank.getStored() };
            }
            case 2: {
                return new Object[] { this.gasTank.getGas() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    static {
        methods = new String[] { "getMaxGas", "getStoredGas", "getGas" };
    }
    
    public enum GasMode
    {
        IDLE("gui.idle"), 
        DUMPING_EXCESS("gui.dumping_excess"), 
        DUMPING("gui.dumping");
        
        private final String langKey;
        
        private GasMode(final String langKey) {
            this.langKey = langKey;
        }
        
        public String getLangKey() {
            return this.langKey;
        }
        
        public static <T> T chooseByMode(final GasMode dumping, final T idleOption, final T dumpingOption, final T dumpingExcessOption) {
            switch (dumping) {
                case IDLE: {
                    return idleOption;
                }
                case DUMPING: {
                    return dumpingOption;
                }
                case DUMPING_EXCESS: {
                    return dumpingExcessOption;
                }
                default: {
                    return idleOption;
                }
            }
        }
    }
}
