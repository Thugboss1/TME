// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.api.gas.GasTankInfo;
import mekanism.api.gas.GasStack;
import mekanism.common.util.ItemDataUtils;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.capabilities.Capabilities;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.TileNetworkList;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.common.util.InventoryUtils;
import mekanism.api.gas.Gas;
import mekanism.api.gas.IGasItem;
import net.minecraft.util.EnumFacing;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.ItemStackInput;
import javax.annotation.Nonnull;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.TileUtils;
import mekanism.api.energy.IStrictEnergyStorage;
import mekanism.common.util.ChargeUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.OxidationRecipe;
import mekanism.api.gas.GasTank;
import mekanism.api.gas.IGasHandler;
import mekanism.common.base.ITankManager;
import mekanism.common.base.ISustainedData;
import mekanism.common.tile.prefab.TileEntityOperationalMachine;

public class TileEntityChemicalOxidizer extends TileEntityOperationalMachine implements ISustainedData, ITankManager, IGasHandler
{
    public static final int MAX_GAS = 10000;
    public GasTank gasTank;
    public int gasOutput;
    public OxidationRecipe cachedRecipe;
    
    public TileEntityChemicalOxidizer() {
        super("machine.oxidizer", BlockStateMachine.MachineType.CHEMICAL_OXIDIZER, 3, 100);
        this.gasTank = new GasTank(10000);
        this.gasOutput = 256;
        this.inventory = (NonNullList<ItemStack>)NonNullList.func_191197_a(4, (Object)ItemStack.field_190927_a);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            ChargeUtils.discharge(1, this);
            TileUtils.drawGas((ItemStack)this.inventory.get(2), this.gasTank);
            final OxidationRecipe recipe = this.getRecipe();
            if (this.canOperate(recipe) && this.getEnergy() >= this.energyPerTick && MekanismUtils.canFunction(this)) {
                this.setActive(true);
                this.setEnergy(this.getEnergy() - this.energyPerTick);
                if (this.operatingTicks < this.ticksRequired) {
                    ++this.operatingTicks;
                }
                else {
                    this.operate(recipe);
                    this.operatingTicks = 0;
                    this.func_70296_d();
                }
            }
            else if (this.prevEnergy >= this.getEnergy()) {
                this.setActive(false);
            }
            this.prevEnergy = this.getEnergy();
            TileUtils.emitGas(this, this.gasTank, this.gasOutput, MekanismUtils.getRight(this.facing));
        }
    }
    
    @Override
    public boolean func_94041_b(final int slotID, @Nonnull final ItemStack itemstack) {
        if (slotID == 0) {
            return RecipeHandler.getOxidizerRecipe(new ItemStackInput(itemstack)) != null;
        }
        return slotID == 1 && ChargeUtils.canBeDischarged(itemstack);
    }
    
    @Override
    public boolean func_180461_b(final int slotID, @Nonnull final ItemStack itemstack, @Nonnull final EnumFacing side) {
        return slotID == 2 && !itemstack.func_190926_b() && itemstack.func_77973_b() instanceof IGasItem && ((IGasItem)itemstack.func_77973_b()).canProvideGas(itemstack, null);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        if (side == MekanismUtils.getLeft(this.facing)) {
            return new int[] { 0 };
        }
        if (side.func_176740_k() == EnumFacing.Axis.Y) {
            return new int[] { 1 };
        }
        if (side == MekanismUtils.getRight(this.facing)) {
            return new int[] { 2 };
        }
        return InventoryUtils.EMPTY;
    }
    
    public OxidationRecipe getRecipe() {
        final ItemStackInput input = this.getInput();
        if (this.cachedRecipe == null || !input.testEquality(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this.cachedRecipe).getInput())) {
            this.cachedRecipe = RecipeHandler.getOxidizerRecipe(this.getInput());
        }
        return this.cachedRecipe;
    }
    
    public ItemStackInput getInput() {
        return new ItemStackInput((ItemStack)this.inventory.get(0));
    }
    
    public boolean canOperate(final OxidationRecipe recipe) {
        return recipe != null && recipe.canOperate(this.inventory, this.gasTank);
    }
    
    public void operate(final OxidationRecipe recipe) {
        recipe.operate(this.inventory, this.gasTank);
        this.func_70296_d();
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
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbtTags) {
        super.func_189515_b(nbtTags);
        nbtTags.func_74782_a("gasTank", (NBTBase)this.gasTank.write(new NBTTagCompound()));
        return nbtTags;
    }
    
    @Override
    public boolean canSetFacing(@Nonnull final EnumFacing facing) {
        return facing != EnumFacing.DOWN && facing != EnumFacing.UP;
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
            return side != null && side != MekanismUtils.getRight(this.facing);
        }
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return side == this.facing || side == this.facing.func_176734_d();
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Override
    public void writeSustainedData(final ItemStack itemStack) {
        if (this.gasTank.getGas() != null) {
            ItemDataUtils.setCompound(itemStack, "gasTank", this.gasTank.getGas().write(new NBTTagCompound()));
        }
    }
    
    @Override
    public void readSustainedData(final ItemStack itemStack) {
        this.gasTank.setGas(GasStack.readFromNBT(ItemDataUtils.getCompound(itemStack, "gasTank")));
    }
    
    @Override
    public Object[] getTanks() {
        return new Object[] { this.gasTank };
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return false;
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        return 0;
    }
    
    @Override
    public GasStack drawGas(final EnumFacing side, final int amount, final boolean doTransfer) {
        if (this.canDrawGas(side, null)) {
            return this.gasTank.draw(amount, doTransfer);
        }
        return null;
    }
    
    @Override
    public boolean canDrawGas(final EnumFacing side, final Gas type) {
        return side == MekanismUtils.getRight(this.facing) && this.gasTank.canDraw(type);
    }
    
    @Nonnull
    @Override
    public GasTankInfo[] getTankInfo() {
        return new GasTankInfo[] { this.gasTank };
    }
}
