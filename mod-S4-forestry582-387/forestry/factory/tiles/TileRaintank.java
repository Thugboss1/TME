// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.tiles;

import forestry.core.fluids.ITankManager;
import forestry.factory.gui.ContainerRaintank;
import forestry.factory.gui.GuiRaintank;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.fluids.DrainOnlyFluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.world.World;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Container;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraft.world.biome.Biome;
import net.minecraft.util.math.BlockPos;
import forestry.api.core.IErrorLogic;
import forestry.core.fluids.FluidHelper;
import net.minecraft.util.EnumFacing;
import forestry.api.core.IErrorState;
import forestry.core.errors.EnumErrorCode;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.IInventory;
import net.minecraftforge.fluids.FluidTank;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.Fluid;
import forestry.core.inventory.IInventoryAdapter;
import forestry.factory.inventory.InventoryRaintank;
import javax.annotation.Nullable;
import forestry.core.fluids.ContainerFiller;
import forestry.core.fluids.TankManager;
import forestry.core.fluids.FilteredTank;
import net.minecraftforge.fluids.FluidStack;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.ISidedInventory;
import forestry.core.tiles.TileBase;

public class TileRaintank extends TileBase implements ISidedInventory, ILiquidTankTile
{
    private static final FluidStack STACK_WATER;
    private static final FluidStack WATER_PER_UPDATE;
    private final FilteredTank resourceTank;
    private final TankManager tankManager;
    private final ContainerFiller containerFiller;
    @Nullable
    private Boolean canDumpBelow;
    private boolean dumpingFluid;
    private int fillingProgress;
    
    public TileRaintank() {
        this.canDumpBelow = null;
        this.dumpingFluid = false;
        this.setInternalInventory(new InventoryRaintank(this));
        this.resourceTank = new FilteredTank(30000).setFilters(FluidRegistry.WATER);
        this.tankManager = new TankManager(this, new StandardTank[] { this.resourceTank });
        this.containerFiller = new ContainerFiller(this.resourceTank, 12, (IInventory)this, 0, 1);
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.tankManager.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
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
        if (this.updateOnInterval(20)) {
            final IErrorLogic errorLogic = this.getErrorLogic();
            final BlockPos pos = this.func_174877_v();
            final Biome biome = this.field_145850_b.func_180494_b(pos);
            errorLogic.setCondition(!biome.func_76738_d(), EnumErrorCode.NO_RAIN_BIOME);
            final BlockPos posAbove = pos.func_177984_a();
            final boolean hasSky = this.field_145850_b.func_175710_j(posAbove);
            errorLogic.setCondition(!hasSky, EnumErrorCode.NO_SKY_RAIN_TANK);
            errorLogic.setCondition(!this.field_145850_b.func_175727_C(posAbove), EnumErrorCode.NOT_RAINING);
            if (!errorLogic.hasErrors()) {
                this.resourceTank.fillInternal(TileRaintank.WATER_PER_UPDATE, true);
            }
            this.containerFiller.updateServerSide();
        }
        if (this.canDumpBelow == null) {
            this.canDumpBelow = FluidHelper.canAcceptFluid(this.field_145850_b, this.func_174877_v().func_177977_b(), EnumFacing.UP, TileRaintank.STACK_WATER);
        }
        if (this.canDumpBelow && (this.dumpingFluid || this.updateOnInterval(20))) {
            this.dumpingFluid = this.dumpFluidBelow();
        }
    }
    
    private boolean dumpFluidBelow() {
        if (!this.resourceTank.isEmpty()) {
            final IFluidHandler fluidDestination = FluidUtil.getFluidHandler(this.field_145850_b, this.field_174879_c.func_177977_b(), EnumFacing.UP);
            if (fluidDestination != null) {
                return FluidUtil.tryFluidTransfer(fluidDestination, (IFluidHandler)this.tankManager, 50, true) != null;
            }
        }
        return false;
    }
    
    public boolean isFilling() {
        return this.fillingProgress > 0;
    }
    
    public int getFillProgressScaled(final int i) {
        return this.fillingProgress * i / 12;
    }
    
    public void getGUINetworkData(final int i, final int j) {
        switch (i) {
            case 0: {
                this.fillingProgress = j;
                break;
            }
        }
    }
    
    public void sendGUINetworkData(final Container container, final IContainerListener iCrafting) {
        iCrafting.func_71112_a(container, 0, this.containerFiller.getFillingProgress());
    }
    
    public TankManager getTankManager() {
        return this.tankManager;
    }
    
    public void onNeighborTileChange(final World world, final BlockPos pos, final BlockPos neighbor) {
        super.onNeighborTileChange(world, pos, neighbor);
        if (neighbor.equals((Object)pos.func_177977_b())) {
            this.canDumpBelow = FluidHelper.canAcceptFluid(world, neighbor, EnumFacing.UP, TileRaintank.STACK_WATER);
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            IFluidHandler fluidHandler;
            if (facing == EnumFacing.DOWN) {
                fluidHandler = (IFluidHandler)new DrainOnlyFluidHandlerWrapper((IFluidHandler)this.tankManager);
            }
            else {
                fluidHandler = (IFluidHandler)this.tankManager;
            }
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)fluidHandler);
        }
        return super.getCapability(capability, facing);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiRaintank(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerRaintank(player.field_71071_by, this);
    }
    
    static {
        STACK_WATER = new FluidStack(FluidRegistry.WATER, 1000);
        WATER_PER_UPDATE = new FluidStack(FluidRegistry.WATER, 10);
    }
}
