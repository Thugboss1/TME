// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.util.MekanismUtils;
import net.minecraft.item.ItemStack;
import mekanism.common.util.InventoryUtils;
import net.minecraftforge.items.CapabilityItemHandler;
import mekanism.common.base.FluidHandlerWrapper;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import mekanism.common.util.LangUtils;
import mekanism.common.util.FluidContainerUtils;
import mekanism.common.content.tank.SynchronizedTankData;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraft.util.EnumFacing;
import mekanism.common.content.tank.DynamicFluidTank;
import mekanism.common.base.IComparatorSupport;
import mekanism.common.base.IFluidHandlerWrapper;

public class TileEntityDynamicValve extends TileEntityDynamicTank implements IFluidHandlerWrapper, IComparatorSupport
{
    public DynamicFluidTank fluidTank;
    private int currentRedstoneLevel;
    
    public TileEntityDynamicValve() {
        super("Dynamic Valve");
        this.fluidTank = new DynamicFluidTank(this);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.field_145850_b.field_72995_K) {
            final int newRedstoneLevel = this.getRedstoneLevel();
            if (newRedstoneLevel != this.currentRedstoneLevel) {
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
                this.currentRedstoneLevel = newRedstoneLevel;
            }
        }
    }
    
    @Override
    public FluidTankInfo[] getTankInfo(final EnumFacing from) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) ? new FluidTankInfo[] { this.fluidTank.getInfo() } : PipeUtils.EMPTY;
    }
    
    @Override
    public FluidTankInfo[] getAllTanks() {
        return this.getTankInfo(null);
    }
    
    @Override
    public int fill(final EnumFacing from, @Nonnull final FluidStack resource, final boolean doFill) {
        return this.fluidTank.fill(resource, doFill);
    }
    
    @Nullable
    @Override
    public FluidStack drain(final EnumFacing from, final int maxDrain, final boolean doDrain) {
        return this.fluidTank.drain(maxDrain, doDrain);
    }
    
    @Override
    public boolean canFill(final EnumFacing from, @Nonnull final FluidStack fluid) {
        return (!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure);
    }
    
    @Override
    public boolean canDrain(final EnumFacing from, @Nullable final FluidStack fluid) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && FluidContainerUtils.canDrain(((SynchronizedTankData)this.structure).fluidStored, fluid);
    }
    
    @Nonnull
    @Override
    public String func_70005_c_() {
        return LangUtils.localize("gui.dynamicTank");
    }
    
    @Override
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return (((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability(capability, side);
    }
    
    @Override
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)new FluidHandlerWrapper(this, side));
        }
        return super.getCapability(capability, side);
    }
    
    @Override
    public boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, final EnumFacing side) {
        if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return this.field_145850_b.field_72995_K ? (!this.clientHasStructure) : (this.structure == null);
        }
        return super.isCapabilityDisabled(capability, side);
    }
    
    @Nonnull
    @Override
    public int[] func_180463_a(@Nonnull final EnumFacing side) {
        return ((!this.field_145850_b.field_72995_K && this.structure != null) || (this.field_145850_b.field_72995_K && this.clientHasStructure)) ? TileEntityDynamicValve.SLOTS : InventoryUtils.EMPTY;
    }
    
    @Override
    public boolean func_94041_b(final int slot, @Nonnull final ItemStack stack) {
        return slot == 0 && FluidContainerUtils.isFluidContainer(stack);
    }
    
    @Override
    public int getRedstoneLevel() {
        return MekanismUtils.redstoneLevelFromContents(this.fluidTank.getFluidAmount(), this.fluidTank.getCapacity());
    }
}
