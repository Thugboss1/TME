// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import forestry.factory.gui.ContainerBottler;
import net.minecraft.inventory.Container;
import forestry.factory.gui.GuiBottler;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fml.common.Optional;
import forestry.factory.triggers.FactoryTriggers;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import buildcraft.api.statements.ITriggerExternal;
import java.util.Collection;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.render.TankRenderInfo;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import forestry.api.core.IErrorLogic;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.fluids.FluidHelper;
import net.minecraft.item.ItemStack;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryBottler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import forestry.factory.recipes.BottlerRecipe;
import net.minecraft.util.EnumFacing;
import java.util.EnumMap;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.StandardTank;
import forestry.core.inventory.watchers.ISlotPickupWatcher;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TilePowered;

public class TileBottler extends TilePowered implements ISidedInventory, ILiquidTankTile, ISlotPickupWatcher
{
    private static final int TICKS_PER_RECIPE_TIME = 5;
    private static final int ENERGY_PER_RECIPE_TIME = 1000;
    private final StandardTank resourceTank;
    private final TankManager tankManager;
    private final EnumMap<EnumFacing, Boolean> canDump;
    private boolean dumpingFluid;
    @Nullable
    private BottlerRecipe currentRecipe;
    @SideOnly(Side.CLIENT)
    public boolean isFillRecipe;
    
    public TileBottler() {
        super(1100, 4000);
        this.dumpingFluid = false;
        this.setInternalInventory(new InventoryBottler(this));
        this.resourceTank = new StandardTank(10000);
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
        this.canDump = new EnumMap<EnumFacing, Boolean>(EnumFacing.class);
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.tankManager.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.tankManager.readFromNBT(nbttagcompound);
        this.checkEmptyRecipe();
        this.checkFillRecipe();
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
            ItemStack leftProcessingStack = this.func_70301_a(2);
            ItemStack rightProcessingStack = this.func_70301_a(3);
            if (leftProcessingStack.func_190926_b()) {
                final ItemStack inputStack = this.func_70301_a(0);
                if (!inputStack.func_190926_b()) {
                    leftProcessingStack = this.func_70298_a(0, 1);
                    this.func_70299_a(2, leftProcessingStack);
                }
            }
            if (rightProcessingStack.func_190926_b()) {
                final ItemStack inputStack = this.func_70301_a(1);
                if (!inputStack.func_190926_b()) {
                    rightProcessingStack = this.func_70298_a(1, 1);
                    this.func_70299_a(3, rightProcessingStack);
                }
            }
        }
        if (this.canDump() && (this.dumpingFluid || this.updateOnInterval(20))) {
            this.dumpingFluid = this.dumpFluid();
        }
    }
    
    private boolean canDump() {
        final FluidStack fluid = this.tankManager.getFluid(0);
        if (fluid != null) {
            if (this.canDump.isEmpty()) {
                for (final EnumFacing facing : EnumFacing.field_82609_l) {
                    this.canDump.put(facing, FluidHelper.canAcceptFluid(this.field_145850_b, this.field_174879_c.func_177972_a(facing), facing.func_176734_d(), fluid));
                }
            }
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (this.canDump.get(facing)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean dumpFluid() {
        if (!this.resourceTank.isEmpty()) {
            for (final EnumFacing facing : EnumFacing.field_82609_l) {
                if (this.canDump.get(facing)) {
                    final IFluidHandler fluidDestination = FluidUtil.getFluidHandler(this.field_145850_b, this.field_174879_c.func_177972_a(facing), facing.func_176734_d());
                    if (fluidDestination != null && FluidUtil.tryFluidTransfer(fluidDestination, (IFluidHandler)this.tankManager, 50, true) != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    public boolean workCycle() {
        if (this.currentRecipe == null) {
            return true;
        }
        FluidHelper.FillStatus status;
        if (this.currentRecipe.fillRecipe) {
            status = FluidHelper.fillContainers((IFluidHandler)this.tankManager, (IInventory)this, 3, 5, this.currentRecipe.fluid.getFluid(), true);
        }
        else {
            status = FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 2, 4, true);
        }
        if (status == FluidHelper.FillStatus.SUCCESS) {
            this.currentRecipe = null;
            return true;
        }
        return false;
    }
    
    public void onNeighborTileChange(final World world, final BlockPos pos, final BlockPos neighbor) {
        super.onNeighborTileChange(world, pos, neighbor);
        this.canDump.clear();
    }
    
    private void checkFillRecipe() {
        final ItemStack emptyCan = this.func_70301_a(3);
        if (!emptyCan.func_190926_b()) {
            final FluidStack resource = this.resourceTank.getFluid();
            if (resource == null) {
                return;
            }
            if (this.currentRecipe == null || !this.currentRecipe.matchEmpty(emptyCan, resource)) {
                this.currentRecipe = BottlerRecipe.createFillingRecipe(resource.getFluid(), emptyCan);
                if (this.currentRecipe != null) {
                    float viscosityMultiplier = resource.getFluid().getViscosity(resource) / 1000.0f;
                    viscosityMultiplier = (viscosityMultiplier - 1.0f) / 20.0f + 1.0f;
                    final int fillAmount = Math.min(this.currentRecipe.fluid.amount, resource.amount);
                    float fillTime = fillAmount / 1000.0f;
                    fillTime *= viscosityMultiplier;
                    this.setTicksPerWorkCycle(Math.round(fillTime * 5.0f));
                    this.setEnergyPerWorkCycle(Math.round(fillTime * 1000.0f));
                }
            }
        }
    }
    
    private void checkEmptyRecipe() {
        final ItemStack filledCan = this.func_70301_a(2);
        if (!filledCan.func_190926_b() && (this.currentRecipe == null || (!this.currentRecipe.matchFilled(filledCan) && !this.currentRecipe.fillRecipe))) {
            this.currentRecipe = BottlerRecipe.createEmptyingRecipe(filledCan);
            if (this.currentRecipe != null) {
                final FluidStack resource = this.currentRecipe.fluid;
                float viscosityMultiplier = resource.getFluid().getViscosity(resource) / 1000.0f;
                viscosityMultiplier = (viscosityMultiplier - 1.0f) / 20.0f + 1.0f;
                final int fillAmount = Math.min(this.currentRecipe.fluid.amount, resource.amount);
                float fillTime = fillAmount / 1000.0f;
                fillTime *= viscosityMultiplier;
                this.setTicksPerWorkCycle(Math.round(fillTime * 5.0f));
                this.setEnergyPerWorkCycle(0);
            }
        }
    }
    
    public void onTake(final int slotIndex, final EntityPlayer player) {
        if (slotIndex == 2) {
            if (this.currentRecipe != null && !this.currentRecipe.fillRecipe) {
                this.currentRecipe = null;
                this.setTicksPerWorkCycle(0);
            }
        }
        else if (slotIndex == 3 && this.currentRecipe != null && this.currentRecipe.fillRecipe) {
            this.currentRecipe = null;
            this.setTicksPerWorkCycle(0);
        }
    }
    
    @Override
    public void writeGuiData(final PacketBufferForestry data) {
        super.writeGuiData(data);
        if (this.currentRecipe == null) {
            data.writeBoolean(false);
        }
        else {
            data.writeBoolean(this.currentRecipe.fillRecipe);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readGuiData(final PacketBufferForestry data) throws IOException {
        super.readGuiData(data);
        this.isFillRecipe = data.readBoolean();
    }
    
    @Override
    public boolean hasResourcesMin(final float percentage) {
        final IInventoryAdapter inventory = this.getInternalInventory();
        final ItemStack emptyCan = inventory.func_70301_a(3);
        return !emptyCan.func_190926_b() && emptyCan.func_190916_E() / (float)emptyCan.func_77976_d() > percentage;
    }
    
    @Override
    public boolean hasWork() {
        final IErrorLogic errorLogic = this.getErrorLogic();
        errorLogic.clearErrors();
        this.checkEmptyRecipe();
        FluidHelper.FillStatus emptyStatus;
        if (this.currentRecipe != null) {
            final IFluidTankProperties properties = this.tankManager.getTankProperties()[0];
            if (properties != null) {
                emptyStatus = FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 2, 4, false);
            }
            else {
                emptyStatus = FluidHelper.FillStatus.SUCCESS;
            }
        }
        else {
            emptyStatus = null;
        }
        if (emptyStatus != null && emptyStatus == FluidHelper.FillStatus.SUCCESS) {
            return true;
        }
        this.checkFillRecipe();
        if (this.currentRecipe == null) {
            return false;
        }
        final FluidHelper.FillStatus fillStatus = FluidHelper.fillContainers((IFluidHandler)this.tankManager, (IInventory)this, 3, 5, this.currentRecipe.fluid.getFluid(), false);
        if (fillStatus == FluidHelper.FillStatus.SUCCESS) {
            return true;
        }
        errorLogic.setCondition(fillStatus == FluidHelper.FillStatus.NO_FLUID, EnumErrorCode.NO_RESOURCE_LIQUID);
        errorLogic.setCondition(fillStatus == FluidHelper.FillStatus.NO_SPACE, EnumErrorCode.NO_SPACE_INVENTORY);
        errorLogic.setCondition(emptyStatus == FluidHelper.FillStatus.NO_SPACE_FLUID, EnumErrorCode.NO_SPACE_TANK);
        if (emptyStatus == FluidHelper.FillStatus.INVALID_INPUT || fillStatus == FluidHelper.FillStatus.INVALID_INPUT || errorLogic.hasErrors()) {
            this.currentRecipe = null;
            return false;
        }
        return true;
    }
    
    @Override
    public TankRenderInfo getResourceTankInfo() {
        return new TankRenderInfo((IFluidTank)this.resourceTank);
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
    
    @Optional.Method(modid = "buildcraftlib")
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        super.addExternalTriggers(triggers, side, tile);
        triggers.add((ITriggerExternal)FactoryTriggers.lowResource25);
        triggers.add((ITriggerExternal)FactoryTriggers.lowResource10);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiBottler(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerBottler(player.field_71071_by, this);
    }
}
