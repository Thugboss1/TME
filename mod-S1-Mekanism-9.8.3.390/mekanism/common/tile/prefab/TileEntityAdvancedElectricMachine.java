// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile.prefab;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasTankInfo;
import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTBase;
import mekanism.common.util.GasUtils;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import mekanism.common.util.TileUtils;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import java.util.Map;
import mekanism.common.recipe.RecipeHandler;
import java.util.Iterator;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.MekanismItems;
import javax.annotation.Nonnull;
import mekanism.api.gas.IGasItem;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.StatUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import javax.annotation.Nullable;
import mekanism.common.recipe.GasConversionHandler;
import mekanism.api.gas.GasStack;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.Upgrade;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.SideData;
import mekanism.common.util.InventoryUtils;
import mekanism.api.EnumColor;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.util.MekanismUtils;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasTank;
import mekanism.common.base.ISustainedData;
import mekanism.api.gas.IGasHandler;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mekanism.common.recipe.machines.AdvancedMachineRecipe;

public abstract class TileEntityAdvancedElectricMachine<RECIPE extends AdvancedMachineRecipe<RECIPE>> extends TileEntityUpgradeableMachine<AdvancedMachineInput, ItemStackOutput, RECIPE> implements IGasHandler, ISustainedData
{
    private static final String[] methods;
    public static final int BASE_TICKS_REQUIRED = 200;
    public static final int BASE_GAS_PER_TICK = 1;
    public static int MAX_GAS;
    public int BASE_SECONDARY_ENERGY_PER_TICK;
    public double secondaryEnergyPerTick;
    public int secondaryEnergyThisTick;
    public GasTank gasTank;
    public Gas prevGas;
    
    public TileEntityAdvancedElectricMachine(final String soundPath, final BlockStateMachine.MachineType type, final int ticksRequired, final int secondaryPerTick) {
        super(soundPath, type, 4, ticksRequired, MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiAdvancedMachine.png"));
        (this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.ITEM, TransmissionType.ENERGY })).addOutput(TransmissionType.ITEM, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Input", EnumColor.DARK_RED, new int[] { 0 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Output", EnumColor.DARK_BLUE, new int[] { 2 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Energy", EnumColor.DARK_GREEN, new int[] { 3 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Extra", EnumColor.PURPLE, new int[] { 1 }));
        this.configComponent.setConfig(TransmissionType.ITEM, new byte[] { 4, 1, 0, 3, 0, 2 });
        this.configComponent.setInputConfig(TransmissionType.ENERGY);
        this.gasTank = new GasTank(TileEntityAdvancedElectricMachine.MAX_GAS);
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(5, (Object)ItemStack.field_190927_a);
        this.BASE_SECONDARY_ENERGY_PER_TICK = secondaryPerTick;
        this.secondaryEnergyPerTick = secondaryPerTick;
        if (this.upgradeableSecondaryEfficiency()) {
            this.upgradeComponent.setSupported(Upgrade.GAS);
        }
        (this.ejectorComponent = new TileComponentEjector(this)).setOutputData(TransmissionType.ITEM, this.configComponent.getOutputs(TransmissionType.ITEM).get(2));
    }
    
    @Override
    protected void upgradeInventory(final TileEntityFactory factory) {
        factory.gasTank.setGas(this.gasTank.getGas());
        factory.inventory.set(5, this.inventory.get(0));
        factory.inventory.set(4, this.inventory.get(1));
        factory.inventory.set(8, this.inventory.get(2));
        factory.inventory.set(1, this.inventory.get(3));
        factory.inventory.set(0, this.inventory.get(4));
    }
    
    @Nullable
    public GasStack getItemGas(final ItemStack itemStack) {
        return GasConversionHandler.getItemGas(itemStack, this.gasTank, this::isValidGas);
    }
    
    public abstract boolean isValidGas(final Gas p0);
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(3, this);
            this.handleSecondaryFuel();
            boolean inactive = false;
            final RECIPE recipe = this.getRecipe();
            this.secondaryEnergyThisTick = (this.useStatisticalMechanics() ? StatUtils.inversePoisson(this.secondaryEnergyPerTick) : ((int)Math.ceil(this.secondaryEnergyPerTick)));
            if (this.canOperate(recipe) && MekanismUtils.canFunction(this) && this.getEnergy() >= this.energyPerTick && this.gasTank.getStored() >= this.secondaryEnergyThisTick) {
                this.setActive(true);
                ++this.operatingTicks;
                if (this.operatingTicks >= this.ticksRequired) {
                    this.operate(recipe);
                    this.operatingTicks = 0;
                }
                this.gasTank.draw(this.secondaryEnergyThisTick, true);
                this.electricityStored -= this.energyPerTick;
            }
            else {
                inactive = true;
                this.setActive(false);
            }
            if (inactive && this.getRecipe() == null) {
                this.operatingTicks = 0;
            }
            this.prevEnergy = this.getEnergy();
            if (this.gasTank.getGasType() != null && this.gasTank.getStored() != 0) {
                this.prevGas = this.gasTank.getGasType();
            }
        }
    }
    
    public void handleSecondaryFuel() {
        final ItemStack itemStack = (ItemStack)this.inventory.get(1);
        final int needed = this.gasTank.getNeeded();
        if (!itemStack.func_190926_b() && needed > 0) {
            final GasStack gasStack = this.getItemGas(itemStack);
            if (gasStack != null && needed >= gasStack.amount) {
                if (itemStack.func_77973_b() instanceof IGasItem) {
                    final IGasItem item = (IGasItem)itemStack.func_77973_b();
                    this.gasTank.receive(item.removeGas(itemStack, gasStack.amount), true);
                }
                else {
                    this.gasTank.receive(gasStack, true);
                    itemStack.func_190918_g(1);
                }
            }
        }
    }
    
    public boolean upgradeableSecondaryEfficiency() {
        return false;
    }
    
    public boolean useStatisticalMechanics() {
        return false;
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 2) {
            return false;
        }
        if (slotID == 4) {
            return itemstack.func_77973_b() == MekanismItems.SpeedUpgrade || itemstack.func_77973_b() == MekanismItems.EnergyUpgrade;
        }
        if (slotID == 0) {
            for (final AdvancedMachineInput input : this.getRecipes().keySet()) {
                if (ItemHandlerHelper.canItemStacksStack(input.itemStack, itemstack)) {
                    return true;
                }
            }
        }
        else {
            if (slotID == 3) {
                return ChargeUtils.canBeDischarged(itemstack);
            }
            if (slotID == 1) {
                return this.getItemGas(itemstack) != null;
            }
        }
        return false;
    }
    
    @Override
    public AdvancedMachineInput getInput() {
        return new AdvancedMachineInput((ItemStack)this.inventory.get(0), this.prevGas);
    }
    
    @Override
    public RECIPE getRecipe() {
        final AdvancedMachineInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getRecipe(input, (Map<AdvancedMachineInput, RECIPE>)this.getRecipes());
        }
        return (RECIPE)this.cachedRecipe;
    }
    
    @Override
    public void operate(final RECIPE recipe) {
        recipe.operate(this.inventory, 0, 2, this.gasTank, this.secondaryEnergyThisTick);
        this.func_70296_d();
    }
    
    @Override
    public boolean canOperate(final RECIPE recipe) {
        return recipe != null && recipe.canOperate(this.inventory, 0, 2, this.gasTank, this.secondaryEnergyThisTick);
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            TileUtils.readTankData(dataStream, this.gasTank);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        TileUtils.addTankData(data, this.gasTank);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.gasTank.read(nbtTags.func_74775_l("gasTank"));
        this.gasTank.setMaxGas(TileEntityAdvancedElectricMachine.MAX_GAS);
        GasUtils.clearIfInvalid(this.gasTank, this::isValidGas);
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74782_a("gasTank", (NBTBase)this.gasTank.write(new NBTTagCompound()));
        return nbtTags;
    }
    
    public int getScaledGasLevel(final int i) {
        return this.gasTank.getStored() * i / this.gasTank.getMaxGas();
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 3) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        return slotID == 2;
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        return null;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return false;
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
    
    @Override
    public void recalculateUpgradables(final Upgrade upgrade) {
        super.recalculateUpgradables(upgrade);
        if (upgrade == Upgrade.SPEED || (this.upgradeableSecondaryEfficiency() && upgrade == Upgrade.GAS)) {
            this.secondaryEnergyPerTick = MekanismUtils.getSecondaryEnergyPerTickMean(this, this.BASE_SECONDARY_ENERGY_PER_TICK);
        }
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityAdvancedElectricMachine.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.gasTank.getStored() };
            }
            case 2: {
                return new Object[] { this.operatingTicks };
            }
            case 3: {
                return new Object[] { this.isActive };
            }
            case 4: {
                return new Object[] { this.facing };
            }
            case 5: {
                return new Object[] { this.canOperate(this.getRecipe()) };
            }
            case 6: {
                return new Object[] { this.maxEnergy };
            }
            case 7: {
                return new Object[] { this.maxEnergy - this.getEnergy() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        GasUtils.writeSustainedData(this.gasTank, itemStack);
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        GasUtils.readSustainedData(this.gasTank, itemStack);
    }
    
    static {
        methods = new String[] { "getEnergy", "getSecondaryStored", "getProgress", "isActive", "facing", "canOperate", "getMaxEnergy", "getEnergyNeeded" };
        TileEntityAdvancedElectricMachine.MAX_GAS = 210;
    }
}
