// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.base.IUpgradeTile;
import java.util.List;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.Gas;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import mekanism.common.util.TileUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.InventoryUtils;
import mekanism.common.MekanismFluids;
import mekanism.api.gas.IGasItem;
import net.minecraftforge.fluids.FluidUtil;
import javax.annotation.Nonnull;
import mekanism.common.recipe.inputs.FluidInput;
import mekanism.common.recipe.outputs.ChemicalPairOutput;
import java.util.Set;
import java.util.EnumSet;
import mekanism.api.gas.GasStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.GasUtils;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.recipe.RecipeHandler;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.base.IRedstoneControl;
import mekanism.common.tile.component.TileComponentSecurity;
import mekanism.common.recipe.machines.SeparatorRecipe;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ITankManager;
import mekanism.common.Upgrade;
import mekanism.api.gas.IGasHandler;
import mekanism.common.base.ISustainedData;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.base.IFluidHandlerWrapper;
import mekanism.common.tile.prefab.TileEntityMachine;

public class TileEntityElectrolyticSeparator extends TileEntityMachine implements IFluidHandlerWrapper, IComputerIntegration, ISustainedData, IGasHandler, Upgrade.IUpgradeInfoHandler, ITankManager, IComparatorSupport
{
    private static final String[] methods;
    public FluidTank fluidTank;
    public int MAX_GAS;
    public GasTank leftTank;
    public GasTank rightTank;
    public int output;
    public TileEntityGasTank.GasMode dumpLeft;
    public TileEntityGasTank.GasMode dumpRight;
    public SeparatorRecipe cachedRecipe;
    public double clientEnergyUsed;
    public TileComponentSecurity securityComponent;
    public IRedstoneControl.RedstoneControl controlType;
    private int currentRedstoneLevel;
    
    public TileEntityElectrolyticSeparator() {
        super("machine.electrolyticseparator", BlockStateMachine.MachineType.ELECTROLYTIC_SEPARATOR, 4);
        this.fluidTank = new FluidTank(24000);
        this.MAX_GAS = 2400;
        this.leftTank = new GasTank(this.MAX_GAS);
        this.rightTank = new GasTank(this.MAX_GAS);
        this.output = 512;
        this.dumpLeft = TileEntityGasTank.GasMode.IDLE;
        this.dumpRight = TileEntityGasTank.GasMode.IDLE;
        this.securityComponent = new TileComponentSecurity(this);
        this.controlType = IRedstoneControl.RedstoneControl.DISABLED;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(5, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(3, this);
            if (!((ItemStack)this.inventory.get(0)).func_190926_b() && RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR.containsRecipe((ItemStack)this.inventory.get(0)) && FluidContainerUtils.isFluidContainer((ItemStack)this.inventory.get(0))) {
                this.fluidTank.fill(FluidContainerUtils.extractFluid(this.fluidTank, this, 0), true);
            }
            if (!((ItemStack)this.inventory.get(1)).func_190926_b() && this.leftTank.getStored() > 0) {
                this.leftTank.draw(GasUtils.addGas((ItemStack)this.inventory.get(1), this.leftTank.getGas()), true);
                MekanismUtils.saveChunk(this);
            }
            if (!((ItemStack)this.inventory.get(2)).func_190926_b() && this.rightTank.getStored() > 0) {
                this.rightTank.draw(GasUtils.addGas((ItemStack)this.inventory.get(2), this.rightTank.getGas()), true);
                MekanismUtils.saveChunk(this);
            }
            final SeparatorRecipe recipe = this.getRecipe();
            if (this.canOperate(recipe) && this.getEnergy() >= this.energyPerTick && MekanismUtils.canFunction(this)) {
                this.setActive(true);
                final boolean update = this.BASE_ENERGY_PER_TICK != recipe.energyUsage;
                this.BASE_ENERGY_PER_TICK = recipe.energyUsage;
                if (update) {
                    this.recalculateUpgradables(Upgrade.ENERGY);
                }
                final int operations = this.operate(recipe);
                final double prev = this.getEnergy();
                this.setEnergy(this.getEnergy() - this.energyPerTick * operations);
                this.clientEnergyUsed = prev - this.getEnergy();
            }
            else if (this.prevEnergy >= this.getEnergy()) {
                this.setActive(false);
            }
            final int dumpAmount = 8 * (int)Math.pow(2.0, this.upgradeComponent.getUpgrades(Upgrade.SPEED));
            this.handleTank(this.leftTank, this.dumpLeft, MekanismUtils.getLeft(this.facing), dumpAmount);
            this.handleTank(this.rightTank, this.dumpRight, MekanismUtils.getRight(this.facing), dumpAmount);
            this.prevEnergy = this.getEnergy();
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    private void handleTank(final GasTank tank, final TileEntityGasTank.GasMode mode, final EnumFacing side, final int dumpAmount) {
        if (tank.getGas() != null) {
            if (mode != TileEntityGasTank.GasMode.DUMPING) {
                final GasStack toSend = new GasStack(tank.getGas().getGas(), Math.min(tank.getStored(), this.output));
                tank.draw(GasUtils.emit(toSend, this, EnumSet.of(side)), true);
            }
            else {
                tank.draw(dumpAmount, true);
            }
            if (mode == TileEntityGasTank.GasMode.DUMPING_EXCESS && tank.getNeeded() < this.output) {
                tank.draw(this.output - tank.getNeeded(), true);
            }
        }
    }
    
    public int getUpgradedUsage(final SeparatorRecipe recipe) {
        int possibleProcess;
        if (this.leftTank.getGasType() == ((ChemicalPairOutput)recipe.recipeOutput).leftGas.getGas()) {
            possibleProcess = this.leftTank.getNeeded() / ((ChemicalPairOutput)recipe.recipeOutput).leftGas.amount;
            possibleProcess = Math.min(this.rightTank.getNeeded() / ((ChemicalPairOutput)recipe.recipeOutput).rightGas.amount, possibleProcess);
        }
        else {
            possibleProcess = this.leftTank.getNeeded() / ((ChemicalPairOutput)recipe.recipeOutput).rightGas.amount;
            possibleProcess = Math.min(this.rightTank.getNeeded() / ((ChemicalPairOutput)recipe.recipeOutput).leftGas.amount, possibleProcess);
        }
        possibleProcess = Math.min((int)Math.pow(2.0, this.upgradeComponent.getUpgrades(Upgrade.SPEED)), possibleProcess);
        possibleProcess = Math.min((int)(this.getEnergy() / this.energyPerTick), possibleProcess);
        return Math.min(this.fluidTank.getFluidAmount() / ((FluidInput)recipe.recipeInput).ingredient.amount, possibleProcess);
    }
    
    public SeparatorRecipe getRecipe() {
        final FluidInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<FluidInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getElectrolyticSeparatorRecipe(this.getInput());
        }
        return this.cachedRecipe;
    }
    
    public FluidInput getInput() {
        return new FluidInput(this.fluidTank.getFluid());
    }
    
    public boolean canOperate(final SeparatorRecipe recipe) {
        return recipe != null && recipe.canOperate(this.fluidTank, this.leftTank, this.rightTank);
    }
    
    public int operate(final SeparatorRecipe recipe) {
        final int operations = this.getUpgradedUsage(recipe);
        recipe.operate(this.fluidTank, this.leftTank, this.rightTank, operations);
        return operations;
    }
    
    public boolean canFill(final ChemicalPairOutput gases) {
        return this.leftTank.canReceive(gases.leftGas.getGas()) && this.leftTank.getNeeded() >= gases.leftGas.amount && this.rightTank.canReceive(gases.rightGas.getGas()) && this.rightTank.getNeeded() >= gases.rightGas.amount;
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 3) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        if (slotID == 0) {
            return FluidUtil.getFluidContained(itemstack) == null;
        }
        return (slotID == 1 || slotID == 2) && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).getGas(itemstack) != null && ((IGasItem)itemstack.func_77973_b()).getGas(itemstack).amount == ((IGasItem)itemstack.func_77973_b()).getMaxGas(itemstack);
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR.containsRecipe(itemstack);
        }
        if (slotID == 1) {
            return itemstack.func_77973_b() instanceof IGasItem && (((IGasItem)itemstack.func_77973_b()).getGas(itemstack) == null || ((IGasItem)itemstack.func_77973_b()).getGas(itemstack).getGas() == MekanismFluids.Hydrogen);
        }
        if (slotID == 2) {
            return itemstack.func_77973_b() instanceof IGasItem && (((IGasItem)itemstack.func_77973_b()).getGas(itemstack) == null || ((IGasItem)itemstack.func_77973_b()).getGas(itemstack).getGas() == MekanismFluids.Oxygen);
        }
        return slotID != 3 || ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == MekanismUtils.getRight(this.facing)) {
            return new int[] { 3 };
        }
        if (side == this.facing || side == this.facing.func_176734_d()) {
            return new int[] { 1, 2 };
        }
        return InventoryUtils.EMPTY;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final byte type = dataStream.readByte();
            if (type == 0) {
                this.dumpLeft = TileEntityGasTank.GasMode.values()[(this.dumpLeft.ordinal() == TileEntityGasTank.GasMode.values().length - 1) ? 0 : (this.dumpLeft.ordinal() + 1)];
            }
            else if (type == 1) {
                this.dumpRight = TileEntityGasTank.GasMode.values()[(this.dumpRight.ordinal() == TileEntityGasTank.GasMode.values().length - 1) ? 0 : (this.dumpRight.ordinal() + 1)];
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            TileUtils.readTankData(dataStream, this.fluidTank);
            TileUtils.readTankData(dataStream, this.leftTank);
            TileUtils.readTankData(dataStream, this.rightTank);
            this.dumpLeft = TileEntityGasTank.GasMode.values()[dataStream.readInt()];
            this.dumpRight = TileEntityGasTank.GasMode.values()[dataStream.readInt()];
            this.clientEnergyUsed = dataStream.readDouble();
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        TileUtils.addTankData(data, this.fluidTank);
        TileUtils.addTankData(data, this.leftTank);
        TileUtils.addTankData(data, this.rightTank);
        data.add((Object)this.dumpLeft.ordinal());
        data.add((Object)this.dumpRight.ordinal());
        data.add((Object)this.clientEnergyUsed);
        return data;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        if (nbtTags.func_74764_b("fluidTank")) {
            this.fluidTank.readFromNBT(nbtTags.func_74775_l("fluidTank"));
        }
        this.leftTank.read(nbtTags.func_74775_l("leftTank"));
        this.rightTank.read(nbtTags.func_74775_l("rightTank"));
        this.dumpLeft = TileEntityGasTank.GasMode.values()[nbtTags.func_74762_e("dumpLeft")];
        this.dumpRight = TileEntityGasTank.GasMode.values()[nbtTags.func_74762_e("dumpRight")];
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.fluidTank.getFluid() != null) {
            nbtTags.func_74782_a("fluidTank", (NBTBase)this.fluidTank.writeToNBT(new NBTTagCompound()));
        }
        nbtTags.func_74782_a("leftTank", (NBTBase)this.leftTank.write(new NBTTagCompound()));
        nbtTags.func_74782_a("rightTank", (NBTBase)this.rightTank.write(new NBTTagCompound()));
        nbtTags.func_74768_a("dumpLeft", this.dumpLeft.ordinal());
        nbtTags.func_74768_a("dumpRight", this.dumpRight.ordinal());
        return nbtTags;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityElectrolyticSeparator.methods;
    }
    
    @Override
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
                return new Object[] { (this.fluidTank.getFluid() != null) ? this.fluidTank.getFluid().amount : 0 };
            }
            case 5: {
                return new Object[] { (this.fluidTank.getFluid() != null) ? (this.fluidTank.getCapacity() - this.fluidTank.getFluid().amount) : 0 };
            }
            case 6: {
                return new Object[] { this.leftTank.getStored() };
            }
            case 7: {
                return new Object[] { this.leftTank.getNeeded() };
            }
            case 8: {
                return new Object[] { this.rightTank.getStored() };
            }
            case 9: {
                return new Object[] { this.rightTank.getNeeded() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.fluidTank.getFluid() != null) {
            ItemDataUtils.setCompound(itemStack, "fluidTank", this.fluidTank.getFluid().writeToNBT(new NBTTagCompound()));
        }
        if (this.leftTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "leftTank", this.leftTank.getGas().write(new NBTTagCompound()));
        }
        if (this.rightTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "rightTank", this.rightTank.getGas().write(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.fluidTank.setFluid(FluidStack.loadFluidStackFromNBT(ItemDataUtils.getCompound(itemStack, "fluidTank")));
        this.leftTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "leftTank")));
        this.rightTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "rightTank")));
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return RecipeHandler.Recipe.ELECTROLYTIC_SEPARATOR.containsRecipe(fluid.getFluid());
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.fluidTank.fill(resource, doFill);
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        return new FluidTankInfo[] { this.fluidTank.getInfo() };
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return this.leftTank.draw(amount, doTransfer);
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return this.rightTank.draw(amount, doTransfer);
        }
        return null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return this.leftTank.getGas() != null && this.leftTank.getGas().getGas() == type;
        }
        return side == MekanismUtils.getRight(this.facing) && this.rightTank.getGas() != null && this.rightTank.getGas().getGas() == type;
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.leftTank, this.rightTank };
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.GAS_HANDLER_CAPABILITY || capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, side));
    }
    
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
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return side != null && side != MekanismUtils.getLeft(this.facing) && side != MekanismUtils.getRight(this.facing);
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side != null && side != this.facing && side != this.facing.func_176734_d() && side != MekanismUtils.getRight(this.facing);
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public List<String> getInfo(final Upgrade upgrade) {
        return (upgrade == Upgrade.SPEED) ? upgrade.getExpScaledInfo(this) : upgrade.getMultScaledInfo(this);
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.fluidTank, this.leftTank, this.rightTank };
    }
    
    @Override
    public void recalculateUpgradables(final Upgrade upgrade) {
        super.recalculateUpgradables(upgrade);
        if (upgrade == Upgrade.ENERGY) {
            this.maxEnergy = MekanismUtils.getMaxEnergy(this, this.BASE_MAX_ENERGY);
            this.energyPerTick = BlockStateMachine.MachineType.ELECTROLYTIC_SEPARATOR.getUsage();
            this.setEnergy(Math.min(this.getMaxEnergy(), this.getEnergy()));
        }
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.fluidTank.getFluidAmount(), this.fluidTank.getCapacity());
    }
    
    static {
        methods = new String[] { "getEnergy", "getOutput", "getMaxEnergy", "getEnergyNeeded", "getWater", "getWaterNeeded", "getHydrogen", "getHydrogenNeeded", "getOxygen", "getOxygenNeeded" };
    }
}
