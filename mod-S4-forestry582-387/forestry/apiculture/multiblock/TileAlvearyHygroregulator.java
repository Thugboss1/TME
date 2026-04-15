// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.core.fluids.ITankManager;
import forestry.apiculture.gui.ContainerAlvearyHygroregulator;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.GuiAlvearyHygroregulator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import forestry.core.fluids.FluidHelper;
import forestry.api.climate.IClimateControlled;
import forestry.core.fluids.StandardTank;
import net.minecraftforge.fluids.Fluid;
import java.util.Collection;
import forestry.core.recipes.HygroregulatorManager;
import forestry.apiculture.inventory.InventoryHygroregulator;
import forestry.apiculture.blocks.BlockAlvearyType;
import javax.annotation.Nullable;
import forestry.api.recipes.IHygroregulatorRecipe;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.fluids.FilteredTank;
import forestry.core.fluids.TankManager;
import forestry.api.multiblock.IAlvearyComponent;
import forestry.core.tiles.ILiquidTankTile;
import net.minecraft.inventory.IInventory;

public class TileAlvearyHygroregulator extends TileAlveary implements IInventory, ILiquidTankTile, IAlvearyComponent.Climatiser
{
    private final TankManager tankManager;
    private final FilteredTank liquidTank;
    private final IInventoryAdapter inventory;
    @Nullable
    private IHygroregulatorRecipe currentRecipe;
    private int transferTime;
    
    public TileAlvearyHygroregulator() {
        super(BlockAlvearyType.HYGRO);
        this.inventory = new InventoryHygroregulator(this);
        this.liquidTank = new FilteredTank(10000).setFilters(HygroregulatorManager.getRecipeFluids());
        this.tankManager = new TankManager(this, new StandardTank[] { this.liquidTank });
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        return this.inventory;
    }
    
    public boolean allowsAutomation() {
        return true;
    }
    
    public void changeClimate(final int tickCount, final IClimateControlled climateControlled) {
        if (this.transferTime <= 0) {
            final FluidStack fluid = this.liquidTank.getFluid();
            if (fluid != null) {
                this.currentRecipe = HygroregulatorManager.findMatchingRecipe(fluid);
                if (this.currentRecipe != null) {
                    this.liquidTank.drainInternal(this.currentRecipe.getResource().amount, true);
                    this.transferTime = this.currentRecipe.getTransferTime();
                }
            }
        }
        if (this.transferTime > 0) {
            --this.transferTime;
            if (this.currentRecipe != null) {
                climateControlled.addHumidityChange(this.currentRecipe.getHumidChange(), 0.0f, 1.0f);
                climateControlled.addTemperatureChange(this.currentRecipe.getTempChange(), 0.0f, 2.0f);
            }
            else {
                this.transferTime = 0;
            }
        }
        if (tickCount % 20 == 0) {
            FluidHelper.drainContainers((IFluidHandler)this.tankManager, (IInventory)this, 0);
        }
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.tankManager.readFromNBT(nbttagcompound);
        this.transferTime = nbttagcompound.func_74762_e("TransferTime");
        if (nbttagcompound.func_74764_b("CurrentLiquid")) {
            final FluidStack liquid = FluidStack.loadFluidStackFromNBT(nbttagcompound.func_74775_l("CurrentLiquid"));
            this.currentRecipe = HygroregulatorManager.findMatchingRecipe(liquid);
        }
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.tankManager.writeToNBT(nbttagcompound);
        nbttagcompound.func_74768_a("TransferTime", this.transferTime);
        if (this.currentRecipe != null) {
            final NBTTagCompound subcompound = new NBTTagCompound();
            this.currentRecipe.getResource().writeToNBT(subcompound);
            nbttagcompound.func_74782_a("CurrentLiquid", (NBTBase)subcompound);
        }
        return nbttagcompound;
    }
    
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
        if (super.hasCapability(capability, facing)) {
            return super.getCapability(capability, facing);
        }
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.tankManager);
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiAlvearyHygroregulator(player.field_71071_by, this);
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerAlvearyHygroregulator(player.field_71071_by, this);
    }
}
