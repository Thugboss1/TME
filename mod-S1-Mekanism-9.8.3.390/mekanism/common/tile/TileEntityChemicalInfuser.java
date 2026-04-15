// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.machines.MachineRecipe;
import java.util.List;
import mekanism.common.util.ItemDataUtils;
import mekanism.common.util.InventoryUtils;
import mekanism.api.gas.IGasItem;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasTankInfo;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.outputs.GasOutput;
import mekanism.common.recipe.inputs.ChemicalPairInput;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.TileUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.ChemicalInfuserRecipe;
import mekanism.api.gas.GasTank;
import mekanism.common.security.ISecurityTile;
import mekanism.common.base.ITankManager;
import mekanism.common.Upgrade;
import mekanism.common.base.IUpgradeTile;
import mekanism.common.base.ISustainedData;
import mekanism.common.base.IRedstoneControl;
import mekanism.api.gas.IGasHandler;
import mekanism.common.tile.prefab.TileEntityMachine;

public class TileEntityChemicalInfuser extends TileEntityMachine implements IGasHandler, IRedstoneControl, ISustainedData, IUpgradeTile, Upgrade.IUpgradeInfoHandler, ITankManager, ISecurityTile
{
    public static final int MAX_GAS = 10000;
    public GasTank leftTank;
    public GasTank rightTank;
    public GasTank centerTank;
    public int gasOutput;
    public ChemicalInfuserRecipe cachedRecipe;
    public double clientEnergyUsed;
    
    public TileEntityChemicalInfuser() {
        super("machine.cheminfuser", BlockStateMachine.MachineType.CHEMICAL_INFUSER, 4);
        this.leftTank = new GasTank(10000);
        this.rightTank = new GasTank(10000);
        this.centerTank = new GasTank(10000);
        this.gasOutput = 256;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(5, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(3, this);
            TileUtils.receiveGas((ItemStack)this.inventory.get(0), this.leftTank);
            TileUtils.receiveGas((ItemStack)this.inventory.get(1), this.rightTank);
            TileUtils.drawGas((ItemStack)this.inventory.get(2), this.centerTank);
            final ChemicalInfuserRecipe recipe = this.getRecipe();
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
            TileUtils.emitGas(this, this.centerTank, this.gasOutput, this.facing);
            this.prevEnergy = this.getEnergy();
        }
    }
    
    public int getUpgradedUsage(final ChemicalInfuserRecipe recipe) {
        int possibleProcess = (int)Math.pow(2.0, this.upgradeComponent.getUpgrades(Upgrade.SPEED));
        if (this.leftTank.getGasType() == ((ChemicalPairInput)recipe.recipeInput).leftGas.getGas()) {
            possibleProcess = Math.min(this.leftTank.getStored() / ((ChemicalPairInput)recipe.recipeInput).leftGas.amount, possibleProcess);
            possibleProcess = Math.min(this.rightTank.getStored() / ((ChemicalPairInput)recipe.recipeInput).rightGas.amount, possibleProcess);
        }
        else {
            possibleProcess = Math.min(this.leftTank.getStored() / ((ChemicalPairInput)recipe.recipeInput).rightGas.amount, possibleProcess);
            possibleProcess = Math.min(this.rightTank.getStored() / ((ChemicalPairInput)recipe.recipeInput).leftGas.amount, possibleProcess);
        }
        possibleProcess = Math.min(this.centerTank.getNeeded() / ((GasOutput)recipe.recipeOutput).output.amount, possibleProcess);
        possibleProcess = Math.min((int)(this.getEnergy() / this.energyPerTick), possibleProcess);
        return possibleProcess;
    }
    
    public ChemicalPairInput getInput() {
        return new ChemicalPairInput(this.leftTank.getGas(), this.rightTank.getGas());
    }
    
    public ChemicalInfuserRecipe getRecipe() {
        final ChemicalPairInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<ChemicalPairInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getChemicalInfuserRecipe(this.getInput());
        }
        return this.cachedRecipe;
    }
    
    public boolean canOperate(final ChemicalInfuserRecipe recipe) {
        return recipe != null && recipe.canOperate(this.leftTank, this.rightTank, this.centerTank);
    }
    
    public int operate(final ChemicalInfuserRecipe recipe) {
        final int operations = this.getUpgradedUsage(recipe);
        recipe.operate(this.leftTank, this.rightTank, this.centerTank, operations);
        this.func_70296_d();
        return operations;
    }
    
    @Override
    public void handlePacketData(final ByteBuf dataStream) {
        super.handlePacketData(dataStream);
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.clientEnergyUsed = dataStream.readDouble();
            TileUtils.readTankData(dataStream, this.leftTank);
            TileUtils.readTankData(dataStream, this.rightTank);
            TileUtils.readTankData(dataStream, this.centerTank);
        }
    }
    
    @Override
    public TileNetworkList getNetworkedData(final TileNetworkList data) {
        super.getNetworkedData(data);
        data.add((Object)this.clientEnergyUsed);
        TileUtils.addTankData(data, this.leftTank);
        TileUtils.addTankData(data, this.rightTank);
        TileUtils.addTankData(data, this.centerTank);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbtTags) {
        super.func_145839_a(nbtTags);
        this.leftTank.read(nbtTags.func_74775_l("leftTank"));
        this.rightTank.read(nbtTags.func_74775_l("rightTank"));
        this.centerTank.read(nbtTags.func_74775_l("centerTank"));
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74782_a("leftTank", (NBTBase)this.leftTank.write(new NBTTagCompound()));
        nbtTags.func_74782_a("rightTank", (NBTBase)this.rightTank.write(new NBTTagCompound()));
        nbtTags.func_74782_a("centerTank", (NBTBase)this.centerTank.write(new NBTTagCompound()));
        return nbtTags;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
    }
    
    public GasTank getTank(final EnumFacing side) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return this.leftTank;
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return this.rightTank;
        }
        if (side == this.facing) {
            return this.centerTank;
        }
        return null;
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.leftTank, this.centerTank, this.rightTank };
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.getTank(side) != null && this.getTank(side) != this.centerTank && this.getTank(side).canReceive(type);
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
        return this.getTank(side) != null && this.getTank(side) == this.centerTank && this.getTank(side).canDraw(type);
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
            return side == EnumFacing.UP || side == EnumFacing.DOWN || side == this.facing.func_176734_d();
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        return slotID == 3 && ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        if (slotID == 0 || slotID == 2) {
            return !itemstack.func_190926_b() && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).canReceiveGas(itemstack, null);
        }
        if (slotID == 1) {
            return !itemstack.func_190926_b() && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).canProvideGas(itemstack, null);
        }
        return slotID == 3 && ChargeUtils.canBeOutputted(itemstack, false);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return new int[] { 0 };
        }
        if (side == this.facing) {
            return new int[] { 1 };
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return new int[] { 2 };
        }
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            return new int[3];
        }
        return InventoryUtils.EMPTY;
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.leftTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "leftTank", this.leftTank.getGas().write(new NBTTagCompound()));
        }
        if (this.rightTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "rightTank", this.rightTank.getGas().write(new NBTTagCompound()));
        }
        if (this.centerTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "centerTank", this.centerTank.getGas().write(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.leftTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "leftTank")));
        this.rightTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "rightTank")));
        this.centerTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "centerTank")));
    }
    
    @Override
    public List<String> getInfo(final Upgrade upgrade) {
        return (upgrade == Upgrade.SPEED) ? upgrade.getExpScaledInfo(this) : upgrade.getMultScaledInfo(this);
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.leftTank, this.rightTank, this.centerTank };
    }
}
