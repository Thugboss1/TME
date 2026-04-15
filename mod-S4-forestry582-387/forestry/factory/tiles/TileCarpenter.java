// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import forestry.factory.gui.ContainerCarpenter;
import net.minecraft.inventory.Container;
import forestry.factory.gui.GuiCarpenter;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.render.TankRenderInfo;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.wrappers.InventoryMapper;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.utils.InventoryUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import forestry.core.recipes.RecipePair;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.fluids.StandardTank;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryCarpenter;
import net.minecraft.tileentity.TileEntity;
import forestry.core.inventory.InventoryGhostCrafting;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.factory.recipes.CarpenterRecipeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import javax.annotation.Nullable;
import forestry.api.recipes.ICarpenterRecipe;
import net.minecraft.inventory.InventoryCraftResult;
import forestry.core.inventory.InventoryAdapterTile;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.FilteredTank;
import forestry.core.tiles.IItemStackDisplay;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TilePowered;

public class TileCarpenter extends TilePowered implements ISidedInventory, ILiquidTankTile, IItemStackDisplay
{
    private static final int TICKS_PER_RECIPE_TIME = 1;
    private static final int ENERGY_PER_WORK_CYCLE = 2040;
    private static final int ENERGY_PER_RECIPE_TIME = 204;
    private final FilteredTank resourceTank;
    private final TankManager tankManager;
    private final InventoryAdapterTile craftingInventory;
    private final InventoryCraftResult craftPreviewInventory;
    @Nullable
    private ICarpenterRecipe currentRecipe;
    private NonNullList<String> oreDicts;
    
    private ItemStack getBoxStack() {
        return this.getInternalInventory().func_70301_a(9);
    }
    
    public TileCarpenter() {
        super(1100, 4000);
        this.setEnergyPerWorkCycle(2040);
        this.resourceTank = new FilteredTank(10000).setFilters(CarpenterRecipeManager.getRecipeFluids());
        this.craftingInventory = new InventoryGhostCrafting(this, 10);
        this.craftPreviewInventory = new InventoryCraftResult();
        this.setInternalInventory(new InventoryCarpenter(this));
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.tankManager.writeToNBT(nbttagcompound);
        this.craftingInventory.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.tankManager.readFromNBT(nbttagcompound);
        this.craftingInventory.readFromNBT(nbttagcompound);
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
    
    public void checkRecipe() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (CarpenterRecipeManager.matches(this.currentRecipe, this.resourceTank.getFluid(), this.getBoxStack(), (IInventory)this.craftingInventory) == null) {
            final RecipePair<ICarpenterRecipe> recipePair = CarpenterRecipeManager.findMatchingRecipe(this.resourceTank.getFluid(), this.getBoxStack(), (IInventory)this.craftingInventory);
            this.currentRecipe = recipePair.getRecipe();
            this.oreDicts = recipePair.getOreDictEntries();
            if (!recipePair.isEmpty()) {
                final int recipeTime = this.currentRecipe.getPackagingTime();
                this.setTicksPerWorkCycle(recipeTime * 1);
                this.setEnergyPerWorkCycle(recipeTime * 204);
                final ItemStack craftingResult = this.currentRecipe.getCraftingGridRecipe().getOutput();
                this.craftPreviewInventory.func_70299_a(0, craftingResult);
            }
            else {
                this.craftPreviewInventory.func_70299_a(0, ItemStack.field_190927_a);
            }
        }
    }
    
    public void updateServerSide() {
        super.updateServerSide();
        if (this.updateOnInterval(20)) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 11);
        }
    }
    
    public boolean workCycle() {
        if (!this.removeLiquidResources(true)) {
            return false;
        }
        if (!this.removeItemResources(true)) {
            return false;
        }
        if (this.currentRecipe != null) {
            final ItemStack pendingProduct = this.currentRecipe.getCraftingGridRecipe().getOutput();
            InventoryUtil.tryAddStack((IInventory)this, pendingProduct, 10, 1, true);
        }
        return true;
    }
    
    private boolean removeLiquidResources(final boolean doRemove) {
        if (this.currentRecipe == null) {
            return true;
        }
        final FluidStack fluid = this.currentRecipe.getFluidResource();
        if (fluid != null) {
            final FluidStack drained = this.resourceTank.drainInternal(fluid, false);
            if (!fluid.isFluidStackIdentical(drained)) {
                return false;
            }
            if (doRemove) {
                this.resourceTank.drainInternal(fluid, true);
            }
        }
        return true;
    }
    
    private boolean removeItemResources(final boolean doRemove) {
        if (this.currentRecipe == null) {
            return true;
        }
        if (!this.currentRecipe.getBox().func_190926_b()) {
            final ItemStack box = this.func_70301_a(9);
            if (box.func_190926_b()) {
                return false;
            }
            if (doRemove) {
                this.func_70298_a(9, 1);
            }
        }
        final NonNullList<ItemStack> craftingSets = InventoryUtil.getStacks((IInventory)this.craftingInventory, 0, 9);
        final IInventory inventory = (IInventory)new InventoryMapper((IInventory)this.getInternalInventory(), 12, 18);
        return InventoryUtil.removeSets(inventory, 1, craftingSets, this.oreDicts, null, true, false, doRemove);
    }
    
    @Override
    public boolean hasWork() {
        if (this.updateOnInterval(20)) {
            this.checkRecipe();
        }
        final boolean hasRecipe = this.currentRecipe != null;
        boolean hasLiquidResources = true;
        boolean hasItemResources = true;
        boolean canAdd = true;
        if (hasRecipe) {
            hasLiquidResources = this.removeLiquidResources(false);
            hasItemResources = this.removeItemResources(false);
            final ItemStack pendingProduct = this.currentRecipe.getCraftingGridRecipe().getOutput();
            canAdd = InventoryUtil.tryAddStack((IInventory)this, pendingProduct, 10, 1, true, false);
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(!hasRecipe, EnumErrorCode.NO_RECIPE);
        errorLogic.setCondition(!hasLiquidResources, EnumErrorCode.NO_RESOURCE_LIQUID);
        errorLogic.setCondition(!hasItemResources, EnumErrorCode.NO_RESOURCE_INVENTORY);
        errorLogic.setCondition(!canAdd, EnumErrorCode.NO_SPACE_INVENTORY);
        return hasRecipe && hasItemResources && hasLiquidResources && canAdd;
    }
    
    @Override
    public TankRenderInfo getResourceTankInfo() {
        return new TankRenderInfo((IFluidTank)this.resourceTank);
    }
    
    public IInventory getCraftingInventory() {
        return (IInventory)this.craftingInventory;
    }
    
    public IInventory getCraftPreviewInventory() {
        return (IInventory)this.craftPreviewInventory;
    }
    
    public void handleItemStackForDisplay(final ItemStack itemStack) {
        this.craftPreviewInventory.func_70299_a(0, itemStack);
    }
    
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        return super.getCapability(capability, facing);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiCarpenter(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerCarpenter(player.field_71071_by, this);
    }
}
