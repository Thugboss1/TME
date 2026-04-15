// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.base.IUpgradeTile;
import java.util.List;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.InventoryUtils;
import mekanism.api.gas.IGasItem;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.Gas;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.GasInput;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.TileUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.WasherRecipe;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ITankManager;
import mekanism.common.Upgrade;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.api.gas.IGasHandler;
import mekanism.common.tile.prefab.TileEntityMachine;

public class TileEntityChemicalWasher extends TileEntityMachine implements IGasHandler, IFluidHandlerWrapper, ISustainedData, Upgrade.IUpgradeInfoHandler, ITankManager, IComparatorSupport
{
    public static final int MAX_GAS = 10000;
    public static final int MAX_FLUID = 10000;
    public static int WATER_USAGE;
    public FluidTank fluidTank;
    public GasTank inputTank;
    public GasTank outputTank;
    public int gasOutput;
    public WasherRecipe cachedRecipe;
    private int currentRedstoneLevel;
    public double clientEnergyUsed;
    
    public TileEntityChemicalWasher() {
        super("machine.washer", BlockStateMachine.MachineType.CHEMICAL_WASHER, 4);
        this.fluidTank = new FluidTank(10000);
        this.inputTank = new GasTank(10000);
        this.outputTank = new GasTank(10000);
        this.gasOutput = 256;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(5, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(3, this);
            this.manageBuckets();
            TileUtils.drawGas((ItemStack)this.inventory.get(2), this.outputTank);
            final WasherRecipe recipe = this.getRecipe();
            if (this.canOperate(recipe) && this.getEnergy() >= this.energyPerTick && MekanismUtils.canFunction(this)) {
                this.setActive(true);
                final int operations = this.operate(recipe);
                final double prev = this.getEnergy();
                this.setEnergy(this.getEnergy() - this.energyPerTick * operations);
                this.clientEnergyUsed = prev - this.getEnergy();
            }
            else if (this.prevEnergy >= this.getEnergy()) {
                this.setActive(false);
            }
            TileUtils.emitGas(this, this.outputTank, this.gasOutput, MekanismUtils.getRight(this.facing));
            this.prevEnergy = this.getEnergy();
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    public WasherRecipe getRecipe() {
        final GasInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<GasInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getChemicalWasherRecipe(this.getInput());
        }
        return this.cachedRecipe;
    }
    
    public GasInput getInput() {
        return new GasInput(this.inputTank.getGas());
    }
    
    public boolean canOperate(final WasherRecipe recipe) {
        return recipe != null && recipe.canOperate(this.inputTank, this.fluidTank, this.outputTank);
    }
    
    public int operate(final WasherRecipe recipe) {
        final int operations = this.getUpgradedUsage();
        recipe.operate(this.inputTank, this.fluidTank, this.outputTank, operations);
        return operations;
    }
    
    private void manageBuckets() {
        if (FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(0))) {
            FluidContainerUtils.handleContainerItemEmpty(this, this.fluidTank, 0, 1, FluidContainerUtils.FluidChecker.check(FluidRegistry.WATER));
        }
    }
    
    public int getUpgradedUsage() {
        int possibleProcess = (int)Math.pow(2.0, this.upgradeComponent.getUpgrades(Upgrade.SPEED));
        possibleProcess = Math.min(Math.min(this.inputTank.getStored(), this.outputTank.getNeeded()), possibleProcess);
        possibleProcess = Math.min((int)(this.getEnergy() / this.energyPerTick), possibleProcess);
        return Math.min(this.fluidTank.getFluidAmount() / TileEntityChemicalWasher.WATER_USAGE, possibleProcess);
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.clientEnergyUsed = dataStream.readDouble();
            TileUtils.readTankData(dataStream, this.fluidTank);
            TileUtils.readTankData(dataStream, this.inputTank);
            TileUtils.readTankData(dataStream, this.outputTank);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.clientEnergyUsed);
        TileUtils.addTankData(data, this.fluidTank);
        TileUtils.addTankData(data, this.inputTank);
        TileUtils.addTankData(data, this.outputTank);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.fluidTank.readFromNBT(nbtTags.func_74775_l("leftTank"));
        this.inputTank.read(nbtTags.func_74775_l("rightTank"));
        this.outputTank.read(nbtTags.func_74775_l("centerTank"));
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74782_a("leftTank", (NBTBase)this.fluidTank.writeToNBT(new NBTTagCompound()));
        nbtTags.func_74782_a("rightTank", (NBTBase)this.inputTank.write(new NBTTagCompound()));
        nbtTags.func_74782_a("centerTank", (NBTBase)this.outputTank.write(new NBTTagCompound()));
        return nbtTags;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    public GasTank getTank(final EnumFacing side) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return this.inputTank;
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return this.outputTank;
        }
        return null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.getTank(side) == this.inputTank && this.getTank(side).canReceive(type) && RecipeHandler.Recipe.CHEMICAL_WASHER.containsRecipe(type);
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.canReceiveGas(side, (stack != null) ? stack.getGas() : null)) {
            return this.getTank(side).receive(stack, doTransfer);
        }
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        if (this.canDrawGas(side, null)) {
            return this.getTank(side).draw(amount, doTransfer);
        }
        return null;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return this.getTank(side) == this.outputTank && this.getTank(side).canDraw(type);
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.inputTank, this.outputTank };
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return FluidUtil.getFluidContained(itemstack) != null && FluidUtil.getFluidContained(itemstack).getFluid() == FluidRegistry.WATER;
        }
        return slotID == 2 && ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 1) {
            return !itemstack.func_190926_b() && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).canProvideGas(itemstack, null);
        }
        return slotID == 2 && ChargeUtils.canBeOutputted(itemstack, false);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return new int[] { 0 };
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return new int[] { 1 };
        }
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            return new int[2];
        }
        return InventoryUtils.EMPTY;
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
            return side != null && this.getTank(side) == null;
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side == this.facing || side == this.facing.func_176734_d();
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.fluidTank.fill(resource, doFill);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return from == EnumFacing.UP && fluid.getFluid().equals(FluidRegistry.WATER);
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        if (from == EnumFacing.UP) {
            return new FluidTankInfo[] { this.fluidTank.getInfo() };
        }
        return PipeUtils.EMPTY;
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return new FluidTankInfo[] { this.fluidTank.getInfo() };
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.fluidTank.getFluid() != null) {
            ItemDataUtils.setCompound(itemStack, "fluidTank", this.fluidTank.getFluid().writeToNBT(new NBTTagCompound()));
        }
        if (this.inputTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "inputTank", this.inputTank.getGas().write(new NBTTagCompound()));
        }
        if (this.outputTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "outputTank", this.outputTank.getGas().write(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.fluidTank.setFluid(FluidStack.loadFluidStackFromNBT(ItemDataUtils.getCompound(itemStack, "fluidTank")));
        this.inputTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "inputTank")));
        this.outputTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "outputTank")));
    }
    
    @Override
    public List<String> getInfo(final Upgrade upgrade) {
        return (upgrade == Upgrade.SPEED) ? upgrade.getExpScaledInfo(this) : upgrade.getMultScaledInfo(this);
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.fluidTank, this.inputTank, this.outputTank };
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.inputTank.getStored(), this.inputTank.getMaxGas());
    }
    
    static {
        TileEntityChemicalWasher.WATER_USAGE = 5;
    }
}
