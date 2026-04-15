// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile;

import mekanism.common.util.ItemDataUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.TileNetworkList;
import mekanism.common.util.TileUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.common.util.GasUtils;
import mekanism.common.FuelHandler;
import mekanism.api.gas.IGasItem;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.config.MekanismConfig;
import mekanism.api.gas.GasTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ISustainedData;
import mekanism.api.gas.IGasHandler;

public class TileEntityGasGenerator extends TileEntityGenerator implements IGasHandler, ISustainedData, IComparatorSupport
{
    private static final String[] methods;
    public int MAX_GAS;
    public GasTank fuelTank;
    public int burnTicks;
    public int maxBurnTicks;
    public double generationRate;
    public int clientUsed;
    private int currentRedstoneLevel;
    
    public TileEntityGasGenerator() {
        super("gas", "GasGenerator", MekanismConfig.current().general.FROM_H2.val() * 100.0, MekanismConfig.current().general.FROM_H2.val() * 2.0);
        this.MAX_GAS = 18000;
        this.burnTicks = 0;
        this.generationRate = 0.0;
        this.inventory = NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
        this.fuelTank = new GasTank(this.MAX_GAS);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.charge(1, (IStrictEnergyStorage)this);
            if (!((ItemStack)this.inventory.get(0)).func_190926_b() && this.fuelTank.getStored() < this.MAX_GAS) {
                Gas gasType = null;
                if (this.fuelTank.getGas() != null) {
                    gasType = this.fuelTank.getGas().getGas();
                }
                else if (!((ItemStack)this.inventory.get(0)).func_190926_b() && ((ItemStack)this.inventory.get(0)).func_77973_b() instanceof IGasItem && ((IGasItem)((ItemStack)this.inventory.get(0)).func_77973_b()).getGas((ItemStack)this.inventory.get(0)) != null) {
                    gasType = ((IGasItem)((ItemStack)this.inventory.get(0)).func_77973_b()).getGas((ItemStack)this.inventory.get(0)).getGas();
                }
                if (gasType != null && FuelHandler.getFuel(gasType) != null) {
                    final GasStack removed = GasUtils.removeGas((ItemStack)this.inventory.get(0), gasType, this.fuelTank.getNeeded());
                    final boolean isTankEmpty = this.fuelTank.getGas() == null;
                    final int fuelReceived = this.fuelTank.receive(removed, true);
                    if (fuelReceived > 0 && isTankEmpty) {
                        this.output = FuelHandler.getFuel(this.fuelTank.getGas().getGas()).energyPerTick * 2.0;
                    }
                }
            }
            final boolean operate = this.canOperate();
            if (operate && this.getEnergy() + this.generationRate < this.getMaxEnergy()) {
                this.setActive(true);
                if (this.fuelTank.getStored() != 0) {
                    final FuelHandler.FuelGas fuel = FuelHandler.getFuel(this.fuelTank.getGas().getGas());
                    this.maxBurnTicks = fuel.burnTicks;
                    this.generationRate = fuel.energyPerTick;
                }
                final int toUse = this.getToUse();
                this.output = Math.max(MekanismConfig.current().general.FROM_H2.val() * 2.0, this.generationRate * this.getToUse() * 2.0);
                int total = this.burnTicks + this.fuelTank.getStored() * this.maxBurnTicks;
                total -= toUse;
                this.setEnergy(this.getEnergy() + this.generationRate * toUse);
                if (this.fuelTank.getStored() > 0) {
                    this.fuelTank.setGas(new GasStack(this.fuelTank.getGasType(), total / this.maxBurnTicks));
                }
                this.burnTicks = total % this.maxBurnTicks;
                this.clientUsed = toUse;
            }
            else {
                if (!operate) {
                    this.reset();
                }
                this.clientUsed = 0;
                this.setActive(false);
            }
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    public void reset() {
        this.burnTicks = 0;
        this.maxBurnTicks = 0;
        this.generationRate = 0.0;
        this.output = MekanismConfig.current().general.FROM_H2.val() * 2.0;
    }
    
    public int getToUse() {
        if (this.generationRate == 0.0 || this.fuelTank.getGas() == null) {
            return 0;
        }
        int max = (int)Math.ceil(this.fuelTank.getStored() / (float)this.fuelTank.getMaxGas() * 256.0f);
        max = Math.min(this.fuelTank.getStored() * this.maxBurnTicks + this.burnTicks, max);
        max = (int)Math.min((this.getMaxEnergy() - this.getEnergy()) / this.generationRate, max);
        return max;
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 1) {
            return ChargeUtils.canBeOutputted(itemstack, true);
        }
        return slotID == 0 && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).getGas(itemstack) == null;
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).getGas(itemstack) != null && FuelHandler.getFuel(((IGasItem)itemstack.func_77973_b()).getGas(itemstack).getGas()) != null;
        }
        return slotID != 1 || ChargeUtils.canBeCharged(itemstack);
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return (side == MekanismUtils.getRight(this.facing)) ? new int[] { 1 } : new int[] { 0 };
    }
    
    @Override
    public boolean canOperate() {
        return (this.fuelTank.getStored() > 0 || this.burnTicks > 0) && MekanismUtils.canFunction((TileEntity)this);
    }
    
    public int getScaledGasLevel(final int i) {
        return this.fuelTank.getStored() * i / this.MAX_GAS;
    }
    
    public String[] getMethods() {
        return TileEntityGasGenerator.methods;
    }
    
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.output };
            }
            case 2: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 3: {
                return new Object[] { this.getMaxEnergy() - this.getEnergy() };
            }
            case 4: {
                return new Object[] { this.fuelTank.getStored() };
            }
            case 5: {
                return new Object[] { this.fuelTank.getNeeded() };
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
            TileUtils.readTankData(dataStream, this.fuelTank);
            this.generationRate = dataStream.readDouble();
            this.output = dataStream.readDouble();
            this.clientUsed = dataStream.readInt();
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        TileUtils.addTankData(data, this.fuelTank);
        data.add((Object)this.generationRate);
        data.add((Object)this.output);
        data.add((Object)this.clientUsed);
        return data;
    }
    
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        final boolean isTankEmpty = this.fuelTank.getGas() == null;
        if (this.canReceiveGas(side, stack.getGas()) && (isTankEmpty || this.fuelTank.getGas().isGasEqual(stack))) {
            final int fuelReceived = this.fuelTank.receive(stack, doTransfer);
            if (doTransfer && isTankEmpty && fuelReceived > 0) {
                this.output = FuelHandler.getFuel(this.fuelTank.getGas().getGas()).energyPerTick * 2.0;
            }
            return fuelReceived;
        }
        return 0;
    }
    
    @Nonnull
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { (GasTankInfo)this.fuelTank };
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.fuelTank.read(nbtTags.func_74775_l("fuelTank"));
        final boolean isTankEmpty = this.fuelTank.getGas() == null;
        final FuelHandler.FuelGas fuel = isTankEmpty ? null : FuelHandler.getFuel(this.fuelTank.getGas().getGas());
        if (fuel != null) {
            this.output = fuel.energyPerTick * 2.0;
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74782_a("fuelTank", (NBTBase)this.fuelTank.write(new NBTTagCompound()));
        return nbtTags;
    }
    
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return FuelHandler.getFuel(type) != null && side != this.facing;
    }
    
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return null;
    }
    
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.GAS_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, side));
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return (T)Capabilities.GAS_HANDLER_CAPABILITY.cast((Object)this);
        }
        return (T)super.getCapability((Capability)capability, side);
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return side == this.facing;
        }
        return super.isCapabilityDisabled((Capability)capability, side);
    }
    
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.fuelTank != null) {
            ItemDataUtils.setCompound(itemStack, "fuelTank", this.fuelTank.write(new NBTTagCompound()));
        }
    }
    
    public void readSustainedData(final ItemStack itemStack) {
        if (ItemDataUtils.hasData(itemStack, "fuelTank")) {
            this.fuelTank.read(ItemDataUtils.getCompound(itemStack, "fuelTank"));
            final boolean isTankEmpty = this.fuelTank.getGas() == null;
            final FuelHandler.FuelGas fuel = isTankEmpty ? null : FuelHandler.getFuel(this.fuelTank.getGas().getGas());
            if (fuel != null) {
                this.output = fuel.energyPerTick * 2.0;
            }
        }
    }
    
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents((double)this.fuelTank.getStored(), (double)this.fuelTank.getMaxGas());
    }
    
    static {
        methods = new String[] { "getEnergy", "getOutput", "getMaxEnergy", "getEnergyNeeded", "getGas", "getGasNeeded" };
    }
}
