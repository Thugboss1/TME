// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile;

import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import mekanism.common.util.HeatUtils;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import mekanism.api.TileNetworkList;
import mekanism.common.util.TileUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import mekanism.api.Coord4D;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fluids.FluidUtil;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.util.FluidContainerUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.config.MekanismConfig;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.api.IHeatTransfer;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityHeatGenerator extends TileEntityGenerator implements IFluidHandlerWrapper, ISustainedData, IHeatTransfer, IComparatorSupport
{
    private static final String[] methods;
    public FluidTank lavaTank;
    public double temperature;
    public double thermalEfficiency;
    public double invHeatCapacity;
    public double heatToAbsorb;
    public double producingEnergy;
    public double lastTransferLoss;
    public double lastEnvironmentLoss;
    private int currentRedstoneLevel;
    
    public TileEntityHeatGenerator() {
        super("heat", "HeatGenerator", 160000.0, MekanismConfig.current().generators.heatGeneration.val() * 2.0);
        this.lavaTank = new FluidTank(24000);
        this.temperature = 0.0;
        this.thermalEfficiency = 0.5;
        this.invHeatCapacity = 1.0;
        this.heatToAbsorb = 0.0;
        this.inventory = NonNullList.func_191197_a(2, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.charge(1, (IStrictEnergyStorage)this);
            if (!((ItemStack)this.inventory.get(0)).func_190926_b()) {
                if (FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(0))) {
                    this.lavaTank.fill(FluidContainerUtils.extractFluid(this.lavaTank, (TileEntityContainerBlock)this, 0, FluidContainerUtils.FluidChecker.check(FluidRegistry.LAVA)), true);
                }
                else {
                    final int fuel = this.getFuel((ItemStack)this.inventory.get(0));
                    if (fuel > 0) {
                        final int fuelNeeded = this.lavaTank.getCapacity() - ((this.lavaTank.getFluid() != null) ? this.lavaTank.getFluid().amount : 0);
                        if (fuel <= fuelNeeded) {
                            this.lavaTank.fill(new FluidStack(FluidRegistry.LAVA, fuel), true);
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
            final double prev = this.getEnergy();
            this.transferHeatTo(this.getBoost());
            if (this.canOperate()) {
                this.setActive(true);
                this.lavaTank.drain(10, true);
                this.transferHeatTo(MekanismConfig.current().generators.heatGeneration.val());
            }
            else {
                this.setActive(false);
            }
            final double[] loss = this.simulateHeat();
            this.applyTemperatureChange();
            this.lastTransferLoss = loss[0];
            this.lastEnvironmentLoss = loss[1];
            this.producingEnergy = this.getEnergy() - prev;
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
        final FluidStack fluidContained = FluidUtil.getFluidContained(itemstack);
        return fluidContained != null && fluidContained.getFluid() == FluidRegistry.LAVA;
    }
    
    @Override
    public boolean canOperate() {
        return this.electricityStored < this.BASE_MAX_ENERGY && this.lavaTank.getFluid() != null && this.lavaTank.getFluid().amount >= 10 && MekanismUtils.canFunction((TileEntity)this);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("lavaTank")) {
            this.lavaTank.readFromNBT(nbtTags.func_74775_l("lavaTank"));
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.lavaTank.getFluid() != null) {
            nbtTags.func_74782_a("lavaTank", (NBTBase)this.lavaTank.writeToNBT(new NBTTagCompound()));
        }
        return nbtTags;
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 1) {
            return ChargeUtils.canBeOutputted(itemstack, true);
        }
        return slotID == 0 && FluidUtil.getFluidContained(itemstack) == null;
    }
    
    public double getBoost() {
        int lavaBoost = 0;
        double netherBoost = 0.0;
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            final Coord4D coord = Coord4D.get((TileEntity)this).offset(side);
            if (this.isLava(coord.getPos())) {
                ++lavaBoost;
            }
        }
        if (this.field_145850_b.field_73011_w.getDimension() == -1) {
            netherBoost = MekanismConfig.current().generators.heatGenerationNether.val();
        }
        return MekanismConfig.current().generators.heatGenerationLava.val() * lavaBoost + netherBoost;
    }
    
    private boolean isLava(final BlockPos pos) {
        return this.field_145850_b.func_180495_p(pos).func_177230_c() == Blocks.field_150353_l;
    }
    
    public int getFuel(final ItemStack itemstack) {
        return TileEntityFurnace.func_145952_a(itemstack) / 2;
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return (side == MekanismUtils.getRight(this.facing)) ? new int[] { 1 } : new int[] { 0 };
    }
    
    public int getScaledFuelLevel(final int i) {
        return ((this.lavaTank.getFluid() != null) ? this.lavaTank.getFluid().amount : 0) * i / this.lavaTank.getCapacity();
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.producingEnergy = dataStream.readDouble();
            this.lastTransferLoss = dataStream.readDouble();
            this.lastEnvironmentLoss = dataStream.readDouble();
            TileUtils.readTankData(dataStream, this.lavaTank);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.producingEnergy);
        data.add((Object)this.lastTransferLoss);
        data.add((Object)this.lastEnvironmentLoss);
        TileUtils.addTankData(data, this.lavaTank);
        return data;
    }
    
    public String[] getMethods() {
        return TileEntityHeatGenerator.methods;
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
                return new Object[] { (this.lavaTank.getFluid() != null) ? this.lavaTank.getFluid().amount : 0 };
            }
            case 5: {
                return new Object[] { this.lavaTank.getCapacity() - ((this.lavaTank.getFluid() != null) ? this.lavaTank.getFluid().amount : 0) };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.lavaTank.fill(resource, doFill);
    }
    
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return fluid.getFluid().equals(FluidRegistry.LAVA) && from != this.facing;
    }
    
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        if (from == this.facing) {
            return PipeUtils.EMPTY;
        }
        return new FluidTankInfo[] { this.lavaTank.getInfo() };
    }
    
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.lavaTank.getFluid() != null) {
            ItemDataUtils.setCompound(itemStack, "lavaTank", this.lavaTank.getFluid().writeToNBT(new NBTTagCompound()));
        }
    }
    
    public void readSustainedData(final ItemStack itemStack) {
        this.lavaTank.setFluid(FluidStack.loadFluidStackFromNBT(ItemDataUtils.getCompound(itemStack, "lavaTank")));
    }
    
    public double getTemp() {
        return this.temperature;
    }
    
    public double getInverseConductionCoefficient() {
        return 1.0;
    }
    
    public double getInsulationCoefficient(final EnumFacing side) {
        return this.canConnectHeat(side) ? 0.0 : 10000.0;
    }
    
    public void transferHeatTo(final double heat) {
        this.heatToAbsorb += heat;
    }
    
    public double[] simulateHeat() {
        if (this.getTemp() > 0.0) {
            final double carnotEfficiency = this.getTemp() / (this.getTemp() + 300.0);
            final double heatLost = this.thermalEfficiency * this.getTemp();
            final double workDone = heatLost * carnotEfficiency;
            this.transferHeatTo(-heatLost);
            this.setEnergy(this.getEnergy() + workDone);
        }
        return HeatUtils.simulate((IHeatTransfer)this);
    }
    
    public double applyTemperatureChange() {
        this.temperature += this.invHeatCapacity * this.heatToAbsorb;
        this.heatToAbsorb = 0.0;
        return this.temperature;
    }
    
    public boolean canConnectHeat(final EnumFacing side) {
        return side == EnumFacing.DOWN;
    }
    
    public IHeatTransfer getAdjacent(final EnumFacing side) {
        if (this.canConnectHeat(side)) {
            final TileEntity adj = Coord4D.get((TileEntity)this).offset(side).getTileEntity((IBlockAccess)this.field_145850_b);
            if (CapabilityUtils.hasCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d())) {
                return (IHeatTransfer)CapabilityUtils.getCapability((ICapabilityProvider)adj, Capabilities.HEAT_TRANSFER_CAPABILITY, side.func_176734_d());
            }
        }
        return null;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.HEAT_TRANSFER_CAPABILITY || (side != this.facing && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability((Capability)capability, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.HEAT_TRANSFER_CAPABILITY) {
            return (T)Capabilities.HEAT_TRANSFER_CAPABILITY.cast((Object)this);
        }
        if (side != this.facing && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper((IFluidHandlerWrapper)this, side));
        }
        return (T)super.getCapability((Capability)capability, side);
    }
    
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents((double)this.lavaTank.getFluidAmount(), (double)this.lavaTank.getCapacity());
    }
    
    static {
        methods = new String[] { "getEnergy", "getOutput", "getMaxEnergy", "getEnergyNeeded", "getFuel", "getFuelNeeded" };
    }
}
