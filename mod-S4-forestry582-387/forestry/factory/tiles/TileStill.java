// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import forestry.factory.gui.ContainerStill;
import net.minecraft.inventory.Container;
import forestry.factory.gui.GuiStill;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.render.TankRenderInfo;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import com.google.common.base.Preconditions;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.factory.recipes.StillRecipeManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryStill;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nullable;
import forestry.api.recipes.IStillRecipe;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.FilteredTank;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TilePowered;

public class TileStill extends TilePowered implements ISidedInventory, ILiquidTankTile
{
    private static final int ENERGY_PER_RECIPE_TIME = 200;
    private final FilteredTank resourceTank;
    private final FilteredTank productTank;
    private final TankManager tankManager;
    @Nullable
    private IStillRecipe currentRecipe;
    @Nullable
    private FluidStack bufferedLiquid;
    
    public TileStill() {
        super(1100, 8000);
        this.setInternalInventory(new InventoryStill(this));
        (this.resourceTank = new FilteredTank(10000, true, false)).setFilters(StillRecipeManager.recipeFluidInputs);
        (this.productTank = new FilteredTank(10000, false, true)).setFilters(StillRecipeManager.recipeFluidOutputs);
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank, this.productTank });
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.tankManager.writeToNBT(nbttagcompound);
        if (this.bufferedLiquid != null) {
            final NBTTagCompound buffer = new NBTTagCompound();
            this.bufferedLiquid.writeToNBT(buffer);
            nbttagcompound.func_74782_a("Buffer", (NBTBase)buffer);
        }
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.tankManager.readFromNBT(nbttagcompound);
        if (nbttagcompound.func_74764_b("Buffer")) {
            final NBTTagCompound buffer = nbttagcompound.func_74775_l("Buffer");
            this.bufferedLiquid = FluidStack.loadFluidStackFromNBT(buffer);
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
    
    public void updateServerSide() {
        super.updateServerSide();
        if (this.updateOnInterval(20)) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 2);
            final FluidStack fluidStack = this.productTank.getFluid();
            if (fluidStack != null) {
                FluidHelper.fillContainers((IFluidHandler)this.tankManager, (IInventory)this, 1, 0, fluidStack.getFluid(), true);
            }
        }
    }
    
    public boolean workCycle() {
        Preconditions.checkNotNull((Object)this.currentRecipe);
        final int cycles = this.currentRecipe.getCyclesPerUnit();
        final FluidStack output = this.currentRecipe.getOutput();
        final FluidStack product = new FluidStack(output, output.amount * cycles);
        this.productTank.fillInternal(product, true);
        this.bufferedLiquid = null;
        return true;
    }
    
    private void checkRecipe() {
        final FluidStack recipeLiquid = (this.bufferedLiquid != null) ? this.bufferedLiquid : this.resourceTank.getFluid();
        if (!StillRecipeManager.matches(this.currentRecipe, recipeLiquid)) {
            this.currentRecipe = StillRecipeManager.findMatchingRecipe(recipeLiquid);
            final int recipeTime = (this.currentRecipe == null) ? 0 : this.currentRecipe.getCyclesPerUnit();
            this.setEnergyPerWorkCycle(200 * recipeTime);
            this.setTicksPerWorkCycle(recipeTime);
        }
    }
    
    @Override
    public boolean hasWork() {
        this.checkRecipe();
        final boolean hasRecipe = this.currentRecipe != null;
        boolean hasTankSpace = true;
        boolean hasLiquidResource = true;
        if (hasRecipe) {
            final FluidStack fluidStack = this.currentRecipe.getOutput();
            hasTankSpace = (this.productTank.fillInternal(fluidStack, false) == fluidStack.amount);
            if (this.bufferedLiquid == null) {
                final int cycles = this.currentRecipe.getCyclesPerUnit();
                final FluidStack input = this.currentRecipe.getInput();
                final int drainAmount = cycles * input.amount;
                final FluidStack drained = this.resourceTank.drain(drainAmount, false);
                hasLiquidResource = (drained != null && drained.amount == drainAmount);
                if (hasLiquidResource) {
                    this.bufferedLiquid = new FluidStack(input, drainAmount);
                    this.resourceTank.drain(drainAmount, true);
                }
            }
        }
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.setCondition(!hasRecipe, EnumErrorCode.NO_RECIPE);
        errorLogic.setCondition(!hasTankSpace, EnumErrorCode.NO_SPACE_TANK);
        errorLogic.setCondition(!hasLiquidResource, EnumErrorCode.NO_RESOURCE_LIQUID);
        return hasRecipe && hasLiquidResource && hasTankSpace;
    }
    
    @Override
    public TankRenderInfo getResourceTankInfo() {
        return new TankRenderInfo((IFluidTank)this.resourceTank);
    }
    
    @Override
    public TankRenderInfo getProductTankInfo() {
        return new TankRenderInfo((IFluidTank)this.productTank);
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
        return new GuiStill(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerStill(player.field_71071_by, this);
    }
}
