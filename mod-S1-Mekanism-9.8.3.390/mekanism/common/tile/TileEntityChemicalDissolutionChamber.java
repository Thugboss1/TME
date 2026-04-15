// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.machines.MachineRecipe;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.tile.component.TileComponentUpgrade;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasTankInfo;
import mekanism.common.MekanismFluids;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.InventoryUtils;
import net.minecraft.util.EnumFacing;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.ItemStackInput;
import javax.annotation.Nonnull;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.StatUtils;
import mekanism.common.util.TileUtils;
import mekanism.common.util.GasUtils;
import mekanism.api.gas.IGasItem;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.Upgrade;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.DissolutionRecipe;
import mekanism.api.gas.GasTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.ITankManager;
import mekanism.common.base.ISustainedData;
import mekanism.api.gas.IGasHandler;
import mekanism.common.tile.prefab.TileEntityMachine;

public class TileEntityChemicalDissolutionChamber extends TileEntityMachine implements IGasHandler, ISustainedData, ITankManager, IComparatorSupport
{
    public static final int MAX_GAS = 10000;
    public static final int BASE_INJECT_USAGE = 1;
    public static final int BASE_TICKS_REQUIRED = 100;
    public final double BASE_ENERGY_USAGE;
    public GasTank injectTank;
    public GasTank outputTank;
    public double injectUsage;
    public int injectUsageThisTick;
    public int gasOutput;
    public int operatingTicks;
    public int ticksRequired;
    public DissolutionRecipe cachedRecipe;
    
    public TileEntityChemicalDissolutionChamber() {
        super("machine.dissolution", BlockStateMachine.MachineType.CHEMICAL_DISSOLUTION_CHAMBER, 4);
        this.BASE_ENERGY_USAGE = BlockStateMachine.MachineType.CHEMICAL_DISSOLUTION_CHAMBER.getUsage();
        this.injectTank = new GasTank(10000);
        this.outputTank = new GasTank(10000);
        this.injectUsage = 1.0;
        this.gasOutput = 256;
        this.operatingTicks = 0;
        this.ticksRequired = 100;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(5, (Object)ItemStack.field_190927_a);
        this.upgradeComponent.setSupported(Upgrade.GAS);
    }
    
    @Override
    public void onUpdate() {
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(3, this);
            final ItemStack itemStack = (ItemStack)this.inventory.get(0);
            if (!itemStack.func_190926_b() && this.injectTank.getNeeded() > 0 && itemStack.func_77973_b() instanceof IGasItem) {
                final IGasItem item = (IGasItem)itemStack.func_77973_b();
                final GasStack gasStack = item.getGas(itemStack);
                if (gasStack != null && item.canProvideGas(itemStack, gasStack.getGas())) {
                    final Gas gas = gasStack.getGas();
                    if (gas != null && this.injectTank.canReceive(gas) && this.isValidGas(gas)) {
                        this.injectTank.receive(GasUtils.removeGas(itemStack, gas, this.injectTank.getNeeded()), true);
                    }
                }
            }
            TileUtils.drawGas((ItemStack)this.inventory.get(2), this.outputTank);
            boolean changed = false;
            final DissolutionRecipe recipe = this.getRecipe();
            this.injectUsageThisTick = Math.max(1, StatUtils.inversePoisson(this.injectUsage));
            if (this.canOperate(recipe) && this.getEnergy() >= this.energyPerTick && this.injectTank.getStored() >= this.injectUsageThisTick && MekanismUtils.canFunction(this)) {
                this.setActive(true);
                this.setEnergy(this.getEnergy() - this.energyPerTick);
                this.minorOperate();
                if (this.operatingTicks + 1 < this.ticksRequired) {
                    ++this.operatingTicks;
                }
                else {
                    this.operate(recipe);
                    this.operatingTicks = 0;
                }
            }
            else if (this.prevEnergy >= this.getEnergy()) {
                changed = true;
                this.setActive(false);
            }
            if (changed && !this.canOperate(recipe)) {
                this.operatingTicks = 0;
            }
            this.prevEnergy = this.getEnergy();
            TileUtils.emitGas(this, this.outputTank, this.gasOutput, MekanismUtils.getRight(this.facing));
        }
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 1) {
            return RecipeHandler.getDissolutionRecipe(new ItemStackInput(itemstack)) != null;
        }
        return slotID == 3 && ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return slotID == 2 && !itemstack.func_190926_b() && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).canProvideGas(itemstack, null);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == MekanismUtils.getLeft(this.facing) || side == EnumFacing.UP) {
            return new int[] { 1 };
        }
        if (side == EnumFacing.DOWN) {
            return new int[] { 0 };
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return new int[] { 2 };
        }
        return InventoryUtils.EMPTY;
    }
    
    public double getScaledProgress() {
        return this.operatingTicks / (double)this.ticksRequired;
    }
    
    public DissolutionRecipe getRecipe() {
        final ItemStackInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getDissolutionRecipe(this.getInput());
        }
        return this.cachedRecipe;
    }
    
    public ItemStackInput getInput() {
        return new ItemStackInput((ItemStack)this.inventory.get(1));
    }
    
    public boolean canOperate(final DissolutionRecipe recipe) {
        return recipe != null && recipe.canOperate(this.inventory, this.outputTank);
    }
    
    public void operate(final DissolutionRecipe recipe) {
        recipe.operate(this.inventory, this.outputTank);
        this.func_70296_d();
    }
    
    public void minorOperate() {
        this.injectTank.draw(this.injectUsageThisTick, true);
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.operatingTicks = dataStream.readInt();
            TileUtils.readTankData(dataStream, this.injectTank);
            TileUtils.readTankData(dataStream, this.outputTank);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.operatingTicks);
        TileUtils.addTankData(data, this.injectTank);
        TileUtils.addTankData(data, this.outputTank);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.operatingTicks = nbtTags.func_74762_e("operatingTicks");
        this.injectTank.read(nbtTags.func_74775_l("injectTank"));
        this.outputTank.read(nbtTags.func_74775_l("gasTank"));
        GasUtils.clearIfInvalid(this.injectTank, this::isValidGas);
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74768_a("operatingTicks", this.operatingTicks);
        nbtTags.func_74782_a("injectTank", (NBTBase)this.injectTank.write(new NBTTagCompound()));
        nbtTags.func_74782_a("gasTank", (NBTBase)this.outputTank.write(new NBTTagCompound()));
        return nbtTags;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.canReceiveGas(side, stack.getGas())) {
            return this.injectTank.receive(stack, doTransfer);
        }
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return side == MekanismUtils.getLeft(this.facing) && this.injectTank.canReceive(type) && this.isValidGas(type);
    }
    
    private boolean isValidGas(final Gas gas) {
        return gas == MekanismFluids.SulfuricAcid;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.injectTank, this.outputTank };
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
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == Capabilities.GAS_HANDLER_CAPABILITY) {
            return side != null && side != MekanismUtils.getLeft(this.facing) && side != MekanismUtils.getRight(this.facing);
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side == this.facing || side == this.facing.func_176734_d();
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public TileComponentUpgrade getComponent() {
        return this.upgradeComponent;
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.injectTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "injectTank", this.injectTank.getGas().write(new NBTTagCompound()));
        }
        if (this.outputTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "outputTank", this.outputTank.getGas().write(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.injectTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "injectTank")));
        this.outputTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "outputTank")));
    }
    
    @Override
    public void recalculateUpgradables(final Upgrade upgrade) {
        super.recalculateUpgradables(upgrade);
        switch (upgrade) {
            case ENERGY: {
                this.energyPerTick = MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_PER_TICK);
                break;
            }
            case GAS: {
                this.injectUsage = MekanismUtils.getSecondaryEnergyPerTickMean(this, 1);
                break;
            }
            case SPEED: {
                this.ticksRequired = MekanismUtils.getTicks(this, 100);
                this.energyPerTick = MekanismUtils.getEnergyPerTick(this, this.BASE_ENERGY_USAGE);
                this.injectUsage = MekanismUtils.getSecondaryEnergyPerTickMean(this, 1);
                break;
            }
        }
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.injectTank, this.outputTank };
    }
    
    @Override
    public int getRedstoneLevel() {
        return Container.func_94526_b((IInventory)this);
    }
}
