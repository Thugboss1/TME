// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import forestry.factory.gui.ContainerFabricator;
import forestry.factory.gui.GuiFabricator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.inventory.InventoryAdapter;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.core.inventory.wrappers.InventoryMapper;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import forestry.core.items.ICraftingPlan;
import forestry.core.utils.InventoryUtil;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nullable;
import forestry.api.recipes.IFabricatorRecipe;
import net.minecraft.inventory.IInventory;
import forestry.factory.recipes.FabricatorRecipeManager;
import forestry.core.recipes.RecipePair;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.IFabricatorSmeltingRecipe;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.factory.recipes.FabricatorSmeltingRecipeManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryFabricator;
import net.minecraft.tileentity.TileEntity;
import forestry.core.inventory.InventoryGhostCrafting;
import forestry.core.fluids.FilteredTank;
import forestry.core.fluids.TankManager;
import forestry.core.inventory.InventoryAdapterTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.ILiquidTankTile;
import forestry.core.inventory.watchers.ISlotPickupWatcher;
import forestry.core.tiles.TilePowered;

public class TileFabricator extends TilePowered implements ISlotPickupWatcher, ILiquidTankTile, ISidedInventory
{
    private static final int MAX_HEAT = 5000;
    private final InventoryAdapterTile craftingInventory;
    private final TankManager tankManager;
    private final FilteredTank moltenTank;
    private int heat;
    private int meltingPoint;
    
    public TileFabricator() {
        super(1100, 3300);
        this.heat = 0;
        this.meltingPoint = 0;
        this.setEnergyPerWorkCycle(200);
        this.craftingInventory = new InventoryGhostCrafting(this, 9);
        this.setInternalInventory(new InventoryFabricator(this));
        this.moltenTank = new FilteredTank(8000, false, false).setFilters(FabricatorSmeltingRecipeManager.getRecipeFluids());
        this.tankManager = new TankManager(this, new StandardTank[] { this.moltenTank });
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74768_a("Heat", this.heat);
        this.tankManager.writeToNBT(nbttagcompound);
        this.craftingInventory.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.heat = nbttagcompound.func_74762_e("Heat");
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
    
    public void updateServerSide() {
        super.updateServerSide();
        if (!this.moltenTank.isFull()) {
            this.trySmelting();
        }
        if (!this.moltenTank.isEmpty() && this.heat < this.getMeltingPoint() - 100) {
            this.moltenTank.drain(5, true);
        }
        if (this.heat > 2500) {
            this.heat -= 2;
        }
        else if (this.heat > 0) {
            --this.heat;
        }
    }
    
    private void trySmelting() {
        final IInventoryAdapter inventory = this.getInternalInventory();
        final ItemStack smeltResource = inventory.func_70301_a(0);
        if (smeltResource.func_190926_b()) {
            return;
        }
        final IFabricatorSmeltingRecipe smelt = FabricatorSmeltingRecipeManager.findMatchingSmelting(smeltResource);
        if (smelt == null || smelt.getMeltingPoint() > this.heat) {
            return;
        }
        final FluidStack smeltFluid = smelt.getProduct();
        if (this.moltenTank.fillInternal(smeltFluid, false) == smeltFluid.amount) {
            this.func_70298_a(0, 1);
            this.moltenTank.fillInternal(smeltFluid, true);
            this.meltingPoint = smelt.getMeltingPoint();
        }
    }
    
    public boolean workCycle() {
        this.heat += 100;
        if (this.heat > 5000) {
            this.heat = 5000;
        }
        this.craftResult();
        return true;
    }
    
    @Nullable
    private RecipePair getRecipe() {
        final IInventoryAdapter inventory = this.getInternalInventory();
        final ItemStack plan = inventory.func_70301_a(1);
        final FluidStack liquid = this.moltenTank.getFluid();
        final RecipePair<IFabricatorRecipe> recipePair = FabricatorRecipeManager.findMatchingRecipe(plan, (IInventory)this.craftingInventory);
        final IFabricatorRecipe recipe = recipePair.getRecipe();
        if (liquid != null && recipe != null && !liquid.containsFluid(recipe.getLiquid())) {
            return RecipePair.EMPTY;
        }
        return recipePair;
    }
    
    public ItemStack getResult(final RecipePair<IFabricatorRecipe> myRecipePair) {
        final IFabricatorRecipe myRecipe = myRecipePair.getRecipe();
        if (myRecipe == null) {
            return ItemStack.field_190927_a;
        }
        return myRecipe.getRecipeOutput().func_77946_l();
    }
    
    @Override
    public void onTake(final int slotIndex, final EntityPlayer player) {
        if (slotIndex == 2) {
            this.func_70298_a(2, 1);
        }
    }
    
    private void craftResult() {
        final RecipePair<IFabricatorRecipe> myRecipePair = this.getRecipe();
        final ItemStack craftResult = this.getResult(myRecipePair);
        final IFabricatorRecipe myRecipe = myRecipePair.getRecipe();
        if (myRecipe != null && !craftResult.func_190926_b() && this.func_70301_a(2).func_190926_b()) {
            final FluidStack liquid = myRecipe.getLiquid();
            final NonNullList<ItemStack> crafting = InventoryUtil.getStacks((IInventory)this.craftingInventory, 0, 9);
            if (this.removeFromInventory(crafting, myRecipePair, false)) {
                final FluidStack drained = this.moltenTank.drainInternal(liquid, false);
                if (drained != null && drained.isFluidStackIdentical(liquid)) {
                    this.removeFromInventory(crafting, myRecipePair, true);
                    this.moltenTank.drain(liquid.amount, true);
                    if (!this.func_70301_a(1).func_190926_b()) {
                        final Item planItem = this.func_70301_a(1).func_77973_b();
                        if (planItem instanceof ICraftingPlan) {
                            final ItemStack planUsed = ((ICraftingPlan)planItem).planUsed(this.func_70301_a(1), craftResult);
                            this.func_70299_a(1, planUsed);
                        }
                    }
                    this.func_70299_a(2, craftResult);
                }
            }
        }
    }
    
    private boolean removeFromInventory(final NonNullList<ItemStack> set, final RecipePair<IFabricatorRecipe> recipePair, final boolean doRemove) {
        final IInventory inventory = (IInventory)new InventoryMapper((IInventory)this, 3, 18);
        return InventoryUtil.removeSets(inventory, 1, set, recipePair.getOreDictEntries(), null, true, false, doRemove);
    }
    
    @Override
    public boolean hasWork() {
        boolean hasRecipe = true;
        boolean hasLiquidResources = true;
        boolean hasResources = true;
        final ItemStack plan = this.func_70301_a(1);
        final RecipePair<IFabricatorRecipe> recipePair = FabricatorRecipeManager.findMatchingRecipe(plan, (IInventory)this.craftingInventory);
        if (!recipePair.isEmpty()) {
            final IFabricatorRecipe recipe = recipePair.getRecipe();
            final NonNullList<ItemStack> crafting = InventoryUtil.getStacks((IInventory)this.craftingInventory, 0, 9);
            hasResources = this.removeFromInventory(crafting, recipePair, false);
            final FluidStack toDrain = recipe.getLiquid();
            final FluidStack drained = this.moltenTank.drainInternal(toDrain, false);
            hasLiquidResources = (drained != null && drained.isFluidStackIdentical(toDrain));
        }
        else {
            hasRecipe = false;
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(!hasRecipe, EnumErrorCode.NO_RECIPE);
        errorLogic.setCondition(!hasLiquidResources, EnumErrorCode.NO_RESOURCE_LIQUID);
        errorLogic.setCondition(!hasResources, EnumErrorCode.NO_RESOURCE_INVENTORY);
        return hasRecipe;
    }
    
    public int getHeatScaled(final int i) {
        return this.heat * i / 5000;
    }
    
    private int getMeltingPoint() {
        if (!this.func_70301_a(0).func_190926_b()) {
            final IFabricatorSmeltingRecipe smelt = FabricatorSmeltingRecipeManager.findMatchingSmelting(this.func_70301_a(0));
            if (smelt != null) {
                return smelt.getMeltingPoint();
            }
        }
        else if (this.moltenTank.getFluidAmount() > 0) {
            return this.meltingPoint;
        }
        return 0;
    }
    
    public int getMeltingPointScaled(final int i) {
        final int meltingPoint = this.getMeltingPoint();
        if (meltingPoint <= 0) {
            return 0;
        }
        return meltingPoint * i / 5000;
    }
    
    public void getGUINetworkData(final int i, final int j) {
        if (i == 0) {
            this.heat = j;
        }
        else if (i == 1) {
            this.meltingPoint = j;
        }
    }
    
    public void sendGUINetworkData(final Container container, final IContainerListener iCrafting) {
        iCrafting.func_71112_a(container, 0, this.heat);
        iCrafting.func_71112_a(container, 1, this.getMeltingPoint());
    }
    
    public InventoryAdapter getCraftingInventory() {
        return this.craftingInventory;
    }
    
    @Override
    public TankManager getTankManager() {
        return this.tankManager;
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
        return new GuiFabricator(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerFabricator(player.field_71071_by, this);
    }
}
