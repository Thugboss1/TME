// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.api.gas.IGasItem;
import mekanism.common.base.IUpgradeTile;
import java.util.List;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import javax.annotation.Nullable;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.network.PacketTileEntity;
import mekanism.common.Mekanism;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.Fluid;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.GasRegistry;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.util.TileUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ITankManager;
import mekanism.common.Upgrade;
import mekanism.api.gas.IGasHandler;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.common.base.ISustainedData;
import mekanism.common.tile.prefab.TileEntityMachine;

public class TileEntityRotaryCondensentrator extends TileEntityMachine implements ISustainedData, IFluidHandlerWrapper, IGasHandler, Upgrade.IUpgradeInfoHandler, ITankManager, IComparatorSupport
{
    private static final int[] GAS_SLOTS;
    private static final int[] LIQUID_SLOTS;
    private static final int[] ENERGY_SLOT;
    public static final int MAX_FLUID = 10000;
    public GasTank gasTank;
    public FluidTank fluidTank;
    public int mode;
    public int gasOutput;
    public double clientEnergyUsed;
    private int currentRedstoneLevel;
    
    public TileEntityRotaryCondensentrator() {
        super("machine.rotarycondensentrator", BlockStateMachine.MachineType.ROTARY_CONDENSENTRATOR, 5);
        this.gasTank = new GasTank(10000);
        this.fluidTank = new FluidTank(10000);
        this.gasOutput = 256;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(6, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(4, this);
            if (this.mode == 0) {
                TileUtils.receiveGas((ItemStack)this.inventory.get(1), this.gasTank);
                if (FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(2))) {
                    FluidContainerUtils.handleContainerItemFill(this, this.fluidTank, 2, 3);
                }
                if (this.getEnergy() >= this.energyPerTick && MekanismUtils.canFunction(this) && this.isValidGas(this.gasTank.getGas()) && (this.fluidTank.getFluid() == null || (this.fluidTank.getFluid().amount < 10000 && this.gasEquals(this.gasTank.getGas(), this.fluidTank.getFluid())))) {
                    final int operations = this.getUpgradedUsage();
                    final double prev = this.getEnergy();
                    this.setActive(true);
                    this.fluidTank.fill(new FluidStack(this.gasTank.getGas().getGas().getFluid(), operations), true);
                    this.gasTank.draw(operations, true);
                    this.setEnergy(this.getEnergy() - this.energyPerTick * operations);
                    this.clientEnergyUsed = prev - this.getEnergy();
                }
                else if (this.prevEnergy >= this.getEnergy()) {
                    this.setActive(false);
                }
            }
            else if (this.mode == 1) {
                TileUtils.drawGas((ItemStack)this.inventory.get(0), this.gasTank);
                TileUtils.emitGas(this, this.gasTank, this.gasOutput, MekanismUtils.getLeft(this.facing));
                if (FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(2))) {
                    FluidContainerUtils.handleContainerItemEmpty(this, this.fluidTank, 2, 3);
                }
                if (this.getEnergy() >= this.energyPerTick && MekanismUtils.canFunction(this) && this.isValidFluid(this.fluidTank.getFluid()) && (this.gasTank.getGas() == null || (this.gasTank.getStored() < 10000 && this.gasEquals(this.gasTank.getGas(), this.fluidTank.getFluid())))) {
                    final int operations = this.getUpgradedUsage();
                    final double prev = this.getEnergy();
                    this.setActive(true);
                    this.gasTank.receive(new GasStack(GasRegistry.getGas(this.fluidTank.getFluid().getFluid()), operations), true);
                    this.fluidTank.drain(operations, true);
                    this.setEnergy(this.getEnergy() - this.energyPerTick * operations);
                    this.clientEnergyUsed = prev - this.getEnergy();
                }
                else if (this.prevEnergy >= this.getEnergy()) {
                    this.setActive(false);
                }
            }
            this.prevEnergy = this.getEnergy();
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    public int getUpgradedUsage() {
        int possibleProcess = (int)Math.pow(2.0, this.upgradeComponent.getUpgrades(Upgrade.SPEED));
        if (this.mode == 0) {
            possibleProcess = Math.min(Math.min(this.gasTank.getStored(), this.fluidTank.getCapacity() - this.fluidTank.getFluidAmount()), possibleProcess);
        }
        else {
            possibleProcess = Math.min(Math.min(this.fluidTank.getFluidAmount(), this.gasTank.getNeeded()), possibleProcess);
        }
        possibleProcess = Math.min((int)(this.getEnergy() / this.energyPerTick), possibleProcess);
        return possibleProcess;
    }
    
    public boolean isValidGas(final GasStack g) {
        return g != null && g.getGas().hasFluid();
    }
    
    public boolean gasEquals(final GasStack gas, final FluidStack fluid) {
        return fluid != null && gas != null && gas.getGas().hasFluid() && gas.getGas().getFluid() == fluid.getFluid();
    }
    
    public boolean isValidFluid(@Nonnull final Fluid f) {
        return GasRegistry.getGas(f) != null;
    }
    
    public boolean isValidFluid(final FluidStack f) {
        return f != null && this.isValidFluid(f.getFluid());
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int type = dataStream.readInt();
            if (type == 0) {
                this.mode = ((this.mode == 0) ? 1 : 0);
            }
            for (final EntityPlayer player : this.playersUsing) {
                Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage((TILE)this), (EntityPlayerMP)player);
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.mode = dataStream.readInt();
            this.clientEnergyUsed = dataStream.readDouble();
            TileUtils.readTankData(dataStream, this.fluidTank);
            TileUtils.readTankData(dataStream, this.gasTank);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.mode);
        data.add((Object)this.clientEnergyUsed);
        TileUtils.addTankData(data, this.fluidTank);
        TileUtils.addTankData(data, this.gasTank);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.mode = nbtTags.func_74762_e("mode");
        this.gasTank.read(nbtTags.func_74775_l("gasTank"));
        if (nbtTags.func_74764_b("fluidTank")) {
            this.fluidTank.readFromNBT(nbtTags.func_74775_l("fluidTank"));
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("mode", this.mode);
        nbtTags.func_74782_a("gasTank", (NBTBase)this.gasTank.write(new NBTTagCompound()));
        if (this.fluidTank.getFluid() != null) {
            nbtTags.func_74782_a("fluidTank", (NBTBase)this.fluidTank.writeToNBT(new NBTTagCompound()));
        }
        return nbtTags;
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        return this.gasTank.receive(stack, doTransfer);
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return this.gasTank.draw(amount, doTransfer);
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return this.mode == 1 && side == MekanismUtils.getLeft(this.facing) && this.gasTank.canDraw(type);
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.mode == 0 && side == MekanismUtils.getLeft(this.facing) && this.gasTank.canReceive(type);
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.gasTank };
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, side));
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return (T)Capabilities.GAS_HANDLER_CAPABILITY.cast((Object)this);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return side != null && side != MekanismUtils.getLeft(this.facing);
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.fluidTank.getFluid() != null) {
            ItemDataUtils.setCompound(itemStack, "fluidTank", this.fluidTank.getFluid().writeToNBT(new NBTTagCompound()));
        }
        if (this.gasTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "gasTank", this.gasTank.getGas().write(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.fluidTank.setFluid(FluidStack.loadFluidStackFromNBT(ItemDataUtils.getCompound(itemStack, "fluidTank")));
        this.gasTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "gasTank")));
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.fluidTank.fill(resource, doFill);
    }
    
    @Nullable
    @Override
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return this.fluidTank.drain(maxDrain, doDrain);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return this.mode == 1 && from == MekanismUtils.getRight(this.facing) && ((this.fluidTank.getFluid() != null) ? this.fluidTank.getFluid().isFluidEqual(fluid) : this.isValidFluid(fluid));
    }
    
    @Override
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return this.mode == 0 && from == MekanismUtils.getRight(this.facing) && FluidContainerUtils.canDrain(this.fluidTank.getFluid(), fluid);
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        if (from == MekanismUtils.getRight(this.facing)) {
            return new FluidTankInfo[] { this.fluidTank.getInfo() };
        }
        return PipeUtils.EMPTY;
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return new FluidTankInfo[] { this.fluidTank.getInfo() };
    }
    
    @Override
    public List<String> getInfo(final Upgrade upgrade) {
        return (upgrade == Upgrade.SPEED) ? upgrade.getExpScaledInfo(this) : upgrade.getMultScaledInfo(this);
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.gasTank, this.fluidTank };
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return TileEntityRotaryCondensentrator.GAS_SLOTS;
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return TileEntityRotaryCondensentrator.LIQUID_SLOTS;
        }
        return TileEntityRotaryCondensentrator.ENERGY_SLOT;
    }
    
    @Override
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        if (slot == 0) {
            return stack.func_77973_b() instanceof IGasItem;
        }
        if (slot == 2) {
            return FluidContainerUtils.isFluidContainer(stack);
        }
        return slot == 4 && ChargeUtils.canBeDischarged(stack);
    }
    
    @Override
    public int getRedstoneLevel() {
        if (this.mode == 0) {
            return MekanismUtils.redstoneLevelFromContents(this.gasTank.getStored(), this.gasTank.getMaxGas());
        }
        return MekanismUtils.redstoneLevelFromContents(this.fluidTank.getFluidAmount(), this.fluidTank.getCapacity());
    }
    
    static {
        GAS_SLOTS = new int[] { 0, 1 };
        LIQUID_SLOTS = new int[] { 2, 3 };
        ENERGY_SLOT = new int[] { 4 };
    }
}
