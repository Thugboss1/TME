// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.TileNetworkList;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import org.jetbrains.annotations.Contract;
import net.minecraftforge.items.ItemHandlerHelper;
import mekanism.common.recipe.inputs.InfusionInput;
import mekanism.common.MekanismItems;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import java.util.Iterator;
import mekanism.common.Upgrade;
import mekanism.common.base.IFactory;
import java.util.Objects;
import mekanism.common.MekanismBlocks;
import mekanism.common.tier.BaseTier;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;
import mekanism.api.infuse.InfuseObject;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.recipe.RecipeHandler;
import mekanism.api.infuse.InfuseRegistry;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import mekanism.common.tile.component.TileComponentSecurity;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.SideData;
import mekanism.common.util.InventoryUtils;
import mekanism.api.EnumColor;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.tile.component.TileComponentEjector;
import mekanism.common.InfuseStorage;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.ITierUpgradeable;
import mekanism.api.IConfigCardAccess;
import mekanism.common.base.ISideConfiguration;
import mekanism.common.integration.computer.IComputerIntegration;
import mekanism.common.tile.prefab.TileEntityOperationalMachine;

public class TileEntityMetallurgicInfuser extends TileEntityOperationalMachine implements IComputerIntegration, ISideConfiguration, IConfigCardAccess, ITierUpgradeable, ISustainedData
{
    private static final String[] methods;
    public int MAX_INFUSE;
    public InfuseStorage infuseStored;
    public TileComponentEjector ejectorComponent;
    public TileComponentConfig configComponent;
    
    public TileEntityMetallurgicInfuser() {
        super("machine.metalinfuser", BlockStateMachine.MachineType.METALLURGIC_INFUSER, 0, 200);
        this.MAX_INFUSE = 1000;
        this.infuseStored = new InfuseStorage();
        (this.configComponent = new TileComponentConfig(this, new TransmissionType[] { TransmissionType.ITEM })).addOutput(TransmissionType.ITEM, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Input", EnumColor.DARK_RED, new int[] { 2 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Output", EnumColor.DARK_BLUE, new int[] { 3 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Energy", EnumColor.DARK_GREEN, new int[] { 4 }));
        this.configComponent.addOutput(TransmissionType.ITEM, new SideData("Infuse", EnumColor.PURPLE, new int[] { 1 }));
        this.configComponent.setConfig(TransmissionType.ITEM, new byte[] { 4, 0, 0, 3, 1, 2 });
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(5, (Object)ItemStack.field_190927_a);
        (this.ejectorComponent = new TileComponentEjector(this)).setOutputData(TransmissionType.ITEM, this.configComponent.getOutputs(TransmissionType.ITEM).get(2));
        this.securityComponent = new TileComponentSecurity(this);
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(4, this);
            final ItemStack infuseInput = (ItemStack)this.inventory.get(1);
            if (!infuseInput.func_190926_b()) {
                final InfuseObject pendingInfuseInput = InfuseRegistry.getObject(infuseInput);
                if (pendingInfuseInput != null && (this.infuseStored.getType() == null || this.infuseStored.getType() == pendingInfuseInput.type) && this.infuseStored.getAmount() + pendingInfuseInput.stored <= this.MAX_INFUSE) {
                    this.infuseStored.increase(pendingInfuseInput);
                    infuseInput.func_190918_g(1);
                }
            }
            final MetallurgicInfuserRecipe recipe = RecipeHandler.getMetallurgicInfuserRecipe(this.getInput());
            if (this.canOperate(recipe) && MekanismUtils.canFunction(this) && this.getEnergy() >= this.energyPerTick) {
                this.setActive(true);
                this.setEnergy(this.getEnergy() - this.energyPerTick);
                if (this.operatingTicks + 1 < this.ticksRequired) {
                    ++this.operatingTicks;
                }
                else {
                    this.operate(recipe);
                    this.operatingTicks = 0;
                }
            }
            else if (this.prevEnergy >= this.getEnergy()) {
                this.setActive(false);
            }
            if (!this.canOperate(recipe)) {
                this.operatingTicks = 0;
            }
            this.prevEnergy = this.getEnergy();
        }
    }
    
    @Override
    public boolean upgrade(final BaseTier upgradeTier) {
        if (upgradeTier != BaseTier.BASIC) {
            return false;
        }
        this.field_145850_b.func_175698_g(this.func_174877_v());
        this.field_145850_b.func_180501_a(this.func_174877_v(), MekanismBlocks.MachineBlock.func_176203_a(5), 3);
        final TileEntityFactory factory = Objects.requireNonNull(this.field_145850_b.func_175625_s(this.func_174877_v()));
        final IFactory.RecipeType type = IFactory.RecipeType.INFUSING;
        factory.facing = this.facing;
        factory.clientFacing = this.clientFacing;
        factory.ticker = this.ticker;
        factory.redstone = this.redstone;
        factory.redstoneLastTick = this.redstoneLastTick;
        factory.doAutoSync = this.doAutoSync;
        factory.electricityStored = this.electricityStored;
        factory.progress[0] = this.operatingTicks;
        factory.setActive(this.isActive);
        factory.setControlType(this.getControlType());
        factory.prevEnergy = this.prevEnergy;
        factory.upgradeComponent.readFrom(this.upgradeComponent);
        factory.upgradeComponent.setUpgradeSlot(0);
        factory.ejectorComponent.readFrom(this.ejectorComponent);
        factory.ejectorComponent.setOutputData(TransmissionType.ITEM, factory.configComponent.getOutputs(TransmissionType.ITEM).get(2));
        factory.setRecipeType(type);
        factory.upgradeComponent.setSupported(Upgrade.GAS, type.fuelEnergyUpgrades());
        factory.securityComponent.readFrom(this.securityComponent);
        for (final TransmissionType transmission : this.configComponent.getTransmissions()) {
            factory.configComponent.setConfig(transmission, this.configComponent.getConfig(transmission).asByteArray());
            factory.configComponent.setEjecting(transmission, this.configComponent.isEjecting(transmission));
        }
        factory.infuseStored.copyFrom(this.infuseStored);
        factory.inventory.set(5, this.inventory.get(2));
        factory.inventory.set(1, this.inventory.get(4));
        factory.inventory.set(8, this.inventory.get(3));
        factory.inventory.set(0, this.inventory.get(0));
        factory.inventory.set(4, this.inventory.get(1));
        for (final Upgrade upgrade : factory.upgradeComponent.getSupportedTypes()) {
            factory.recalculateUpgradables(upgrade);
        }
        factory.upgraded = true;
        factory.func_70296_d();
        return true;
    }
    
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 4) {
            return ChargeUtils.canBeOutputted(itemstack, false);
        }
        return slotID == 3;
    }
    
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 3) {
            return false;
        }
        if (slotID == 1) {
            final InfuseObject infuseObject = InfuseRegistry.getObject(itemstack);
            return infuseObject != null && (this.infuseStored.getType() == null || this.infuseStored.getType() == infuseObject.type);
        }
        if (slotID == 0) {
            return itemstack.func_77973_b() == MekanismItems.SpeedUpgrade || itemstack.func_77973_b() == MekanismItems.EnergyUpgrade;
        }
        if (slotID == 2) {
            if (this.infuseStored.getType() != null) {
                return RecipeHandler.getMetallurgicInfuserRecipe(new InfusionInput(this.infuseStored, itemstack)) != null;
            }
            for (final InfusionInput input : RecipeHandler.Recipe.METALLURGIC_INFUSER.get().keySet()) {
                if (ItemHandlerHelper.canItemStacksStack(input.inputStack, itemstack)) {
                    return true;
                }
            }
        }
        else if (slotID == 4) {
            return ChargeUtils.canBeDischarged(itemstack);
        }
        return false;
    }
    
    public InfusionInput getInput() {
        return new InfusionInput(this.infuseStored, (ItemStack)this.inventory.get(2));
    }
    
    public void operate(final MetallurgicInfuserRecipe recipe) {
        recipe.output(this.inventory, 2, 3, this.infuseStored);
        this.func_70296_d();
    }
    
    @Contract("null -> false")
    public boolean canOperate(final MetallurgicInfuserRecipe recipe) {
        return recipe != null && recipe.canOperate(this.inventory, 2, 3, this.infuseStored);
    }
    
    public int getScaledInfuseLevel(final int i) {
        return this.infuseStored.getAmount() * i / this.MAX_INFUSE;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        final int amount = nbtTags.func_74762_e("infuseStored");
        if (amount != 0) {
            this.infuseStored.setAmount(amount);
            this.infuseStored.setType(InfuseRegistry.get(nbtTags.func_74779_i("type")));
        }
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        if (this.infuseStored.getType() != null) {
            nbtTags.func_74778_a("type", this.infuseStored.getType().name);
            nbtTags.func_74768_a("infuseStored", this.infuseStored.getAmount());
        }
        else {
            nbtTags.func_74778_a("type", "null");
        }
        nbtTags.func_74757_a("sideDataStored", true);
        return nbtTags;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int amount = dataStream.readInt();
            if (amount == 0) {
                this.infuseStored.setEmpty();
            }
            else {
                this.infuseStored.setAmount(amount);
            }
            return;
        }
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            final int amount = dataStream.readInt();
            if (amount > 0) {
                this.infuseStored.setAmount(amount);
                this.infuseStored.setType(InfuseRegistry.get(PacketHandler.readString(dataStream)));
            }
            else {
                this.infuseStored.setEmpty();
            }
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.infuseStored.getAmount());
        if (this.infuseStored.getAmount() > 0) {
            data.add((Object)this.infuseStored.getType().name);
        }
        return data;
    }
    
    @Override
    public String[] getMethods() {
        return TileEntityMetallurgicInfuser.methods;
    }
    
    @Override
    public Object[] invoke(final int method, final Object[] arguments) throws NoSuchMethodException {
        switch (method) {
            case 0: {
                return new Object[] { this.getEnergy() };
            }
            case 1: {
                return new Object[] { this.operatingTicks };
            }
            case 2: {
                return new Object[] { this.facing };
            }
            case 3: {
                return new Object[] { this.canOperate(RecipeHandler.getMetallurgicInfuserRecipe(this.getInput())) };
            }
            case 4: {
                return new Object[] { this.getMaxEnergy() };
            }
            case 5: {
                return new Object[] { this.getMaxEnergy() - this.getEnergy() };
            }
            case 6: {
                return new Object[] { this.infuseStored };
            }
            case 7: {
                return new Object[] { this.MAX_INFUSE - this.infuseStored.getAmount() };
            }
            default: {
                throw new NoSuchMethodException();
            }
        }
    }
    
    @Nonnull
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return this.configComponent.getOutput(TransmissionType.ITEM, side, this.facing).availableSlots;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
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
    public TileComponentEjector getEjector() {
        return this.ejectorComponent;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return !this.isCapabilityDisabled(capability, side) && (capability == Capabilities.CONFIG_CARD_CAPABILITY || super.hasCapability(capability, side));
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (this.isCapabilityDisabled(capability, side)) {
            return null;
        }
        if (capability == Capabilities.CONFIG_CARD_CAPABILITY) {
            return (T)Capabilities.CONFIG_CARD_CAPABILITY.cast((Object)this);
        }
        return super.getCapability(capability, side);
    }
    
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return this.configComponent.isCapabilityDisabled(capability, side, this.facing) || super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        this.infuseStored.writeSustainedData(itemStack);
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.infuseStored.readSustainedData(itemStack);
    }
    
    static {
        methods = new String[] { "getEnergy", "getProgress", "facing", "canOperate", "getMaxEnergy", "getEnergyNeeded", "getInfuse", "getInfuseNeeded" };
    }
}
