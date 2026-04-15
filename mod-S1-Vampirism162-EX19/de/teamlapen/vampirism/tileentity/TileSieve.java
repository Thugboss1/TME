// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import de.teamlapen.vampirism.core.ModFluids;
import de.teamlapen.vampirism.api.general.BloodConversionRegistry;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fluids.FluidTank;
import de.teamlapen.lib.lib.util.FluidTankWithListener;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileSieve extends TileEntity implements ITickable, FluidTankWithListener.IFluidTankListener
{
    private FluidTank tank;
    private int cooldownPull;
    private int cooldownProcess;
    private boolean active;
    
    public TileSieve() {
        this.cooldownPull = 0;
        this.cooldownProcess = 0;
        (this.tank = new FilteringFluidTank(2000).setListener(this)).setCanDrain(false);
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if ((facing == null || facing != EnumFacing.DOWN) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.tank;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 1, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74757_a("active", this.isActive());
        return nbt;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return ((facing == null || facing != EnumFacing.DOWN) && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability((Capability)capability, facing);
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    private void setActive(final boolean active) {
        if (this.active != active) {
            this.active = active;
            this.field_145850_b.func_184138_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
        else {
            this.active = active;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        final boolean old = this.active;
        this.active = pkt.func_148857_g().func_74767_n("active");
        if (this.active != old) {
            this.field_145850_b.func_184138_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
    }
    
    public void onTankContentChanged() {
        this.setActive(true);
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.tank.readFromNBT(tag);
        this.cooldownProcess = tag.func_74762_e("cooldown_process");
        this.cooldownPull = tag.func_74762_e("cooldown_pull");
    }
    
    public void func_73660_a() {
        final int cooldownProcess = this.cooldownProcess - 1;
        this.cooldownProcess = cooldownProcess;
        if (cooldownProcess < 0) {
            this.cooldownProcess = 15;
            if (this.tank.getFluidAmount() > 0) {
                final IFluidHandler handler = FluidUtil.getFluidHandler(this.func_145831_w(), this.field_174879_c.func_177977_b(), EnumFacing.UP);
                if (handler != null) {
                    this.tank.setCanDrain(true);
                    final FluidStack transferred = FluidUtil.tryFluidTransfer(handler, (IFluidHandler)this.tank, 200, true);
                    this.tank.setCanDrain(false);
                    if (transferred != null && transferred.amount > 0) {
                        this.cooldownProcess = 30;
                        this.setActive(true);
                    }
                }
            }
            else if (this.active) {
                this.setActive(false);
            }
        }
        if (--this.cooldownPull < 0) {
            this.cooldownPull = 10;
            final IFluidHandler handler = FluidUtil.getFluidHandler(this.func_145831_w(), this.field_174879_c.func_177984_a(), EnumFacing.DOWN);
            if (handler != null) {
                FluidUtil.tryFluidTransfer((IFluidHandler)this.tank, handler, 200, true);
            }
        }
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound tag) {
        tag = super.func_189515_b(tag);
        this.tank.writeToNBT(tag);
        this.cooldownProcess = tag.func_74762_e("cooldown_process");
        this.cooldownPull = tag.func_74762_e("cooldown_pull");
        return tag;
    }
    
    private class FilteringFluidTank extends FluidTankWithListener
    {
        private FilteringFluidTank(final int capacity) {
            super(capacity);
        }
        
        public int fillInternal(final FluidStack resource, final boolean doFill) {
            final float factor = BloodConversionRegistry.getFluidBloodConversionFactor(resource.getFluid().getName());
            if (factor == 0.0f) {
                return 0;
            }
            final FluidStack converted = new FluidStack(ModFluids.blood, (int)(factor * resource.amount));
            final int filled = super.fillInternal(converted, doFill);
            if (doFill) {
                TileSieve.this.cooldownPull = 10;
            }
            return (int)(filled / factor);
        }
    }
}
