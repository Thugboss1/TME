// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.tiles.devices;

import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraft.nbt.NBTTagCompound;
import thaumcraft.api.aura.AuraHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidTank;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.ITickable;
import com.verdantartifice.thaumicwonders.common.tiles.base.TileTW;

public class TileEverburningUrn extends TileTW implements ITickable, IFluidHandler
{
    protected static final int CAPACITY = 1000;
    protected static final int MAX_PER_FILL = 40;
    protected int counter;
    protected FluidTank tank;
    
    public TileEverburningUrn() {
        this.counter = 0;
        this.tank = new FluidTank(new FluidStack(FluidRegistry.LAVA, 0), 1000);
    }
    
    public FluidTank getTank() {
        return this.tank;
    }
    
    public void func_73660_a() {
        ++this.counter;
        if (!this.field_145850_b.field_72995_K && this.counter % 5 == 0 && this.tank.getFluidAmount() < 1000) {
            float visToDrain = (1000 - this.tank.getFluidAmount()) / 40.0f;
            if (visToDrain > 0.1f) {
                visToDrain = 0.1f;
            }
            final float actualVisDrain = AuraHelper.drainVis(this.func_145831_w(), this.func_174877_v(), visToDrain, false);
            final int mbToAdd = (int)(40.0f * actualVisDrain);
            if (mbToAdd > 0) {
                this.tank.fill(new FluidStack(FluidRegistry.LAVA, mbToAdd), true);
                this.func_70296_d();
                if (this.tank.getFluidAmount() >= this.tank.getCapacity()) {
                    this.syncTile(false);
                }
            }
        }
    }
    
    @Override
    protected void readFromTileNBT(final NBTTagCompound compound) {
        this.tank.readFromNBT(compound);
    }
    
    @Override
    protected NBTTagCompound writeToTileNBT(final NBTTagCompound compound) {
        this.tank.writeToNBT(compound);
        return compound;
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        final boolean wasFull = this.tank.getFluidAmount() >= this.tank.getCapacity();
        final FluidStack fluidStack = this.tank.drain(resource, doDrain);
        this.func_70296_d();
        if (wasFull && this.tank.getFluidAmount() < this.tank.getCapacity()) {
            this.syncTile(false);
        }
        return fluidStack;
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        final boolean wasFull = this.tank.getFluidAmount() >= this.tank.getCapacity();
        final FluidStack fluidStack = this.tank.drain(maxDrain, doDrain);
        this.func_70296_d();
        if (wasFull && this.tank.getFluidAmount() < this.tank.getCapacity()) {
            this.syncTile(false);
        }
        return fluidStack;
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        return 0;
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return this.tank.getTankProperties();
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (facing == EnumFacing.UP && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (facing == EnumFacing.UP && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.tank;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
