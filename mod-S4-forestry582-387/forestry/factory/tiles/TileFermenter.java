// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import forestry.factory.gui.ContainerFermenter;
import forestry.factory.gui.GuiFermenter;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.Optional;
import forestry.factory.triggers.FactoryTriggers;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerExternal;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.render.TankRenderInfo;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import forestry.api.recipes.IVariableFermentable;
import forestry.api.fuels.FuelManager;
import forestry.api.fuels.FermenterFuel;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.factory.recipes.FermenterRecipeManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryFermenter;
import javax.annotation.Nullable;
import forestry.api.recipes.IFermenterRecipe;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.FilteredTank;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TilePowered;

public class TileFermenter extends TilePowered implements ISidedInventory, ILiquidTankTile
{
    private final FilteredTank resourceTank;
    private final FilteredTank productTank;
    private final TankManager tankManager;
    @Nullable
    private IFermenterRecipe currentRecipe;
    private float currentResourceModifier;
    private int fermentationTime;
    private int fermentationTotalTime;
    private int fuelBurnTime;
    private int fuelTotalTime;
    private int fuelCurrentFerment;
    
    public TileFermenter() {
        super(2000, 8000);
        this.fermentationTime = 0;
        this.fermentationTotalTime = 0;
        this.fuelBurnTime = 0;
        this.fuelTotalTime = 0;
        this.fuelCurrentFerment = 0;
        this.setEnergyPerWorkCycle(4200);
        this.setInternalInventory(new InventoryFermenter(this));
        (this.resourceTank = new FilteredTank(10000, true, false)).setFilters(FermenterRecipeManager.recipeFluidInputs);
        (this.productTank = new FilteredTank(10000, false, true)).setFilters(FermenterRecipeManager.recipeFluidOutputs);
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank, this.productTank });
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74768_a("FermentationTime", this.fermentationTime);
        nbttagcompound.func_74768_a("FermentationTotalTime", this.fermentationTotalTime);
        nbttagcompound.func_74768_a("FuelBurnTime", this.fuelBurnTime);
        nbttagcompound.func_74768_a("FuelTotalTime", this.fuelTotalTime);
        nbttagcompound.func_74768_a("FuelCurrentFerment", this.fuelCurrentFerment);
        this.tankManager.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.fermentationTime = nbttagcompound.func_74762_e("FermentationTime");
        this.fermentationTotalTime = nbttagcompound.func_74762_e("FermentationTotalTime");
        this.fuelBurnTime = nbttagcompound.func_74762_e("FuelBurnTime");
        this.fuelTotalTime = nbttagcompound.func_74762_e("FuelTotalTime");
        this.fuelCurrentFerment = nbttagcompound.func_74762_e("FuelCurrentFerment");
        this.tankManager.readFromNBT(nbttagcompound);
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
        if (this.updateOnInterval(20)) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 4);
            final FluidStack fluidStack = this.productTank.getFluid();
            if (fluidStack != null) {
                FluidHelper.fillContainers((IFluidHandler)this.tankManager, (IInventory)this, 3, 2, fluidStack.getFluid(), true);
            }
        }
    }
    
    public boolean workCycle() {
        if (this.currentRecipe == null) {
            return false;
        }
        final int fermented = Math.min(this.fermentationTime, this.fuelCurrentFerment);
        final int productAmount = Math.round(fermented * this.currentRecipe.getModifier() * this.currentResourceModifier);
        this.productTank.fillInternal(new FluidStack(this.currentRecipe.getOutput(), productAmount), true);
        --this.fuelBurnTime;
        this.resourceTank.drain(fermented, true);
        this.fermentationTime -= fermented;
        if (this.fermentationTime > 0) {
            return false;
        }
        this.currentRecipe = null;
        return true;
    }
    
    private void checkRecipe() {
        if (this.currentRecipe != null) {
            return;
        }
        final ItemStack resource = this.func_70301_a(0);
        final FluidStack fluid = this.resourceTank.getFluid();
        if (fluid != null) {
            this.currentRecipe = FermenterRecipeManager.findMatchingRecipe(resource, fluid);
        }
        final int n = (this.currentRecipe == null) ? 0 : this.currentRecipe.getFermentationValue();
        this.fermentationTime = n;
        this.fermentationTotalTime = n;
        if (this.currentRecipe != null) {
            this.currentResourceModifier = determineResourceMod(resource);
            this.func_70298_a(0, 1);
        }
    }
    
    private void checkFuel() {
        if (this.fuelBurnTime <= 0) {
            final ItemStack fuel = this.func_70301_a(1);
            if (!fuel.func_190926_b()) {
                final FermenterFuel fermenterFuel = FuelManager.fermenterFuel.get(fuel);
                if (fermenterFuel != null) {
                    final int burnDuration = fermenterFuel.getBurnDuration();
                    this.fuelTotalTime = burnDuration;
                    this.fuelBurnTime = burnDuration;
                    this.fuelCurrentFerment = fermenterFuel.getFermentPerCycle();
                    this.func_70298_a(1, 1);
                }
            }
        }
    }
    
    private static float determineResourceMod(final ItemStack itemstack) {
        if (!(itemstack.func_77973_b() instanceof IVariableFermentable)) {
            return 1.0f;
        }
        return ((IVariableFermentable)itemstack.func_77973_b()).getFermentationModifier(itemstack);
    }
    
    @Override
    public boolean hasResourcesMin(final float percentage) {
        final ItemStack fermentationStack = this.func_70301_a(0);
        return !fermentationStack.func_190926_b() && fermentationStack.func_190916_E() / (float)fermentationStack.func_77976_d() > percentage;
    }
    
    @Override
    public boolean hasFuelMin(final float percentage) {
        final ItemStack fuelStack = this.func_70301_a(1);
        return !fuelStack.func_190926_b() && fuelStack.func_190916_E() / (float)fuelStack.func_77976_d() > percentage;
    }
    
    @Override
    public boolean hasWork() {
        this.checkRecipe();
        this.checkFuel();
        final int fermented = Math.min(this.fermentationTime, this.fuelCurrentFerment);
        final boolean hasRecipe = this.currentRecipe != null;
        final boolean hasFuel = this.fuelBurnTime > 0;
        final boolean hasResource = this.fermentationTime > 0 || !this.func_70301_a(0).func_190926_b();
        final FluidStack drained = this.resourceTank.drain(fermented, false);
        final boolean hasFluidResource = drained != null && drained.amount == fermented;
        boolean hasFluidSpace = true;
        if (hasRecipe) {
            final int productAmount = Math.round(fermented * this.currentRecipe.getModifier() * this.currentResourceModifier);
            final Fluid output = this.currentRecipe.getOutput();
            final FluidStack fluidStack = new FluidStack(output, productAmount);
            hasFluidSpace = (this.productTank.fillInternal(fluidStack, false) == fluidStack.amount);
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(!hasRecipe, EnumErrorCode.NO_RECIPE);
        errorLogic.setCondition(!hasFuel, EnumErrorCode.NO_FUEL);
        errorLogic.setCondition(!hasResource, EnumErrorCode.NO_RESOURCE);
        errorLogic.setCondition(!hasFluidResource, EnumErrorCode.NO_RESOURCE_LIQUID);
        errorLogic.setCondition(!hasFluidSpace, EnumErrorCode.NO_SPACE_TANK);
        return hasRecipe && hasFuel && hasResource && hasFluidResource && hasFluidSpace;
    }
    
    public int getBurnTimeRemainingScaled(final int i) {
        if (this.fuelTotalTime == 0) {
            return 0;
        }
        return this.fuelBurnTime * i / this.fuelTotalTime;
    }
    
    public int getFermentationProgressScaled(final int i) {
        if (this.fermentationTotalTime == 0) {
            return 0;
        }
        return this.fermentationTime * i / this.fermentationTotalTime;
    }
    
    @Override
    public TankRenderInfo getResourceTankInfo() {
        return new TankRenderInfo((IFluidTank)this.resourceTank);
    }
    
    @Override
    public TankRenderInfo getProductTankInfo() {
        return new TankRenderInfo((IFluidTank)this.productTank);
    }
    
    public void getGUINetworkData(final int i, final int j) {
        switch (i) {
            case 0: {
                this.fuelBurnTime = j;
                break;
            }
            case 1: {
                this.fuelTotalTime = j;
                break;
            }
            case 2: {
                this.fermentationTime = j;
                break;
            }
            case 3: {
                this.fermentationTotalTime = j;
                break;
            }
        }
    }
    
    public void sendGUINetworkData(final Container container, final IContainerListener iCrafting) {
        iCrafting.func_71112_a(container, 0, this.fuelBurnTime);
        iCrafting.func_71112_a(container, 1, this.fuelTotalTime);
        iCrafting.func_71112_a(container, 2, this.fermentationTime);
        iCrafting.func_71112_a(container, 3, this.fermentationTotalTime);
    }
    
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        super.addExternalTriggers(triggers, side, tile);
        triggers.add((ITriggerExternal)FactoryTriggers.lowResource25);
        triggers.add((ITriggerExternal)FactoryTriggers.lowResource10);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiFermenter(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerFermenter(player.field_71071_by, this);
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
}
