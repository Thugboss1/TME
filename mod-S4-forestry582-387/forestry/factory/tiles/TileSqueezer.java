// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import forestry.factory.gui.ContainerSqueezer;
import net.minecraft.inventory.Container;
import forestry.factory.gui.GuiSqueezer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.circuits.CircuitSocketType;
import forestry.api.circuits.ICircuitSocketType;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.render.TankRenderInfo;
import forestry.api.core.IErrorLogic;
import net.minecraft.util.NonNullList;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.factory.recipes.SqueezerRecipeManager;
import forestry.core.utils.ItemStackUtil;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import forestry.api.circuits.ICircuitBoard;
import net.minecraft.item.ItemStack;
import forestry.api.circuits.ChipsetManager;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.IInventoryAdapter;
import javax.annotation.Nullable;
import forestry.api.recipes.ISqueezerRecipe;
import forestry.factory.inventory.InventorySqueezer;
import forestry.core.fluids.StandardTank;
import forestry.core.fluids.TankManager;
import forestry.core.inventory.InventoryAdapter;
import forestry.core.circuits.ISpeedUpgradable;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.circuits.ISocketable;
import forestry.core.tiles.TilePowered;

public class TileSqueezer extends TilePowered implements ISocketable, ISidedInventory, ILiquidTankTile, ISpeedUpgradable
{
    private static final int TICKS_PER_RECIPE_TIME = 1;
    private static final int ENERGY_PER_WORK_CYCLE = 2000;
    private static final int ENERGY_PER_RECIPE_TIME = 200;
    private final InventoryAdapter sockets;
    private final TankManager tankManager;
    private final StandardTank productTank;
    private final InventorySqueezer inventory;
    @Nullable
    private ISqueezerRecipe currentRecipe;
    
    public TileSqueezer() {
        super(1100, 5000);
        this.sockets = new InventoryAdapter(1, "sockets");
        this.setInternalInventory(this.inventory = new InventorySqueezer(this));
        this.productTank = new StandardTank(10000, false, true);
        this.tankManager = new TankManager(this, new StandardTank[] { this.productTank });
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.tankManager.writeToNBT(nbttagcompound);
        this.sockets.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.tankManager.readFromNBT(nbttagcompound);
        this.sockets.readFromNBT(nbttagcompound);
        final ItemStack chip = this.sockets.func_70301_a(0);
        if (!chip.func_190926_b()) {
            final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(chip);
            if (chipset != null) {
                chipset.onLoad(this);
            }
        }
    }
    
    public void writeData(final PacketBufferForestry data) {
        super.writeData(data);
        this.tankManager.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public void readData(final PacketBufferForestry data) throws IOException {
        super.readData(data);
        this.tankManager.readData(data);
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        super.writeGuiData(data);
        this.sockets.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        super.readGuiData(data);
        this.sockets.readData(data);
    }
    
    public void updateServerSide() {
        super.updateServerSide();
        if (this.updateOnInterval(20)) {
            final FluidStack fluid = this.productTank.getFluid();
            if (fluid != null) {
                this.inventory.fillContainers(fluid, this.tankManager);
            }
        }
    }
    
    public boolean workCycle() {
        if (this.currentRecipe == null) {
            return false;
        }
        if (!this.inventory.removeResources(this.currentRecipe.getResources())) {
            return false;
        }
        final FluidStack resultFluid = this.currentRecipe.getFluidOutput();
        this.productTank.fillInternal(resultFluid, true);
        if (!this.currentRecipe.getRemnants().func_190926_b() && this.field_145850_b.field_73012_v.nextFloat() < this.currentRecipe.getRemnantsChance()) {
            final ItemStack remnant = this.currentRecipe.getRemnants().func_77946_l();
            this.inventory.addRemnant(remnant, true);
        }
        return true;
    }
    
    private boolean checkRecipe() {
        ISqueezerRecipe matchingRecipe = null;
        if (this.inventory.hasResources()) {
            final NonNullList<ItemStack> resources = this.inventory.getResources();
            if (this.currentRecipe != null && ItemStackUtil.containsSets(this.currentRecipe.getResources(), resources, true, false) > 0) {
                matchingRecipe = this.currentRecipe;
            }
            else {
                matchingRecipe = SqueezerRecipeManager.findMatchingRecipe(resources);
            }
        }
        if (this.currentRecipe != matchingRecipe) {
            this.currentRecipe = matchingRecipe;
            if (this.currentRecipe != null) {
                final int recipeTime = this.currentRecipe.getProcessingTime();
                this.setTicksPerWorkCycle(recipeTime * 1);
                this.setEnergyPerWorkCycle(recipeTime * 200);
            }
        }
        this.getErrorLogic().setCondition(this.currentRecipe == null, EnumErrorCode.NO_RECIPE);
        return this.currentRecipe != null;
    }
    
    @Override
    public boolean hasWork() {
        this.checkRecipe();
        final boolean hasResources = this.inventory.hasResources();
        boolean hasRecipe = true;
        boolean canFill = true;
        boolean canAdd = true;
        if (hasResources) {
            hasRecipe = (this.currentRecipe != null);
            if (hasRecipe) {
                final FluidStack resultFluid = this.currentRecipe.getFluidOutput();
                canFill = (this.productTank.fillInternal(resultFluid, false) == resultFluid.amount);
                if (!this.currentRecipe.getRemnants().func_190926_b()) {
                    canAdd = this.inventory.addRemnant(this.currentRecipe.getRemnants(), false);
                }
            }
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(!hasResources, EnumErrorCode.NO_RESOURCE);
        errorLogic.setCondition(!hasRecipe, EnumErrorCode.NO_RECIPE);
        errorLogic.setCondition(!canFill, EnumErrorCode.NO_SPACE_TANK);
        errorLogic.setCondition(!canAdd, EnumErrorCode.NO_SPACE_INVENTORY);
        return hasResources && hasRecipe && canFill && canAdd;
    }
    
    @Override
    public TankRenderInfo getProductTankInfo() {
        return new TankRenderInfo((IFluidTank)this.productTank);
    }
    
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    @Override
    public int getSocketCount() {
        return this.sockets.func_70302_i_();
    }
    
    @Override
    public ItemStack getSocket(final int slot) {
        return this.sockets.func_70301_a(slot);
    }
    
    @Override
    public void setSocket(final int slot, final ItemStack stack) {
        if (stack.func_190926_b() || ChipsetManager.circuitRegistry.isChipset(stack)) {
            if (!this.sockets.func_70301_a(slot).func_190926_b() && ChipsetManager.circuitRegistry.isChipset(this.sockets.func_70301_a(slot))) {
                final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(this.sockets.func_70301_a(slot));
                if (chipset != null) {
                    chipset.onRemoval(this);
                }
            }
            this.sockets.func_70299_a(slot, stack);
            if (!stack.func_190926_b()) {
                final ICircuitBoard chipset = ChipsetManager.circuitRegistry.getCircuitBoard(stack);
                if (chipset != null) {
                    chipset.onInsertion(this);
                }
            }
        }
    }
    
    @Override
    public ICircuitSocketType getSocketType() {
        return CircuitSocketType.MACHINE;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Nullable
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        return super.getCapability(capability, facing);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiSqueezer(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerSqueezer(player.field_71071_by, this);
    }
}
