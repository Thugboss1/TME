// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.tiles.devices;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import thaumcraft.api.aura.AuraHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCauldron;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import vazkii.botania.api.item.IPetalApothecary;
import thaumcraft.client.fx.FXDispatcher;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.FluidTank;
import java.util.ArrayList;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.ITickable;
import thaumcraft.common.tiles.TileThaumcraft;

public class TileWaterJug extends TileThaumcraft implements ITickable, IFluidHandler
{
    int zone;
    int counter;
    ArrayList<Integer> handlers;
    int zc;
    int tcount;
    public FluidTank tank;
    
    public TileWaterJug() {
        this.zone = 0;
        this.counter = 0;
        this.handlers = new ArrayList<Integer>();
        this.zc = 0;
        this.tcount = 0;
        this.tank = new FluidTank(new FluidStack(FluidRegistry.WATER, 0), 1000);
    }
    
    @Override
    public void readSyncNBT(final NBTTagCompound nbttagcompound) {
        this.tank.readFromNBT(nbttagcompound);
    }
    
    @Override
    public NBTTagCompound writeSyncNBT(final NBTTagCompound nbttagcompound) {
        this.tank.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        final NBTTagList nbttaglist = nbt.func_150295_c("handlers", 3);
        this.handlers = new ArrayList<Integer>();
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagInt tag = (NBTTagInt)nbttaglist.func_179238_g(i);
            this.handlers.add(tag.func_150287_d());
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        final NBTTagList nbttaglist = new NBTTagList();
        for (int i = 0; i < this.handlers.size(); ++i) {
            final NBTTagInt nbtTagInt = new NBTTagInt((int)this.handlers.get(i));
        }
        nbt.func_74782_a("handlers", (NBTBase)nbttaglist);
        return nbt;
    }
    
    public void func_73660_a() {
        ++this.counter;
        if (this.field_145850_b.field_72995_K) {
            if (this.tcount > 0) {
                if (this.tcount % 5 == 0) {
                    final int x = this.zc / 5 % 5;
                    final int y = this.zc / 5 / 5 % 3;
                    final int z = this.zc % 5;
                    FXDispatcher.INSTANCE.waterTrailFx(this.func_174877_v(), this.func_174877_v().func_177982_a(x - 2, y - 1, z - 2), this.counter, 2650102, 0.1f);
                }
                --this.tcount;
            }
        }
        else if (this.counter % 5 == 0) {
            ++this.zone;
            int x = this.zone / 5 % 5;
            int y = this.zone / 5 / 5 % 3;
            int z = this.zone % 5;
            final IBlockState bs = this.field_145850_b.func_180495_p(this.func_174877_v().func_177982_a(x - 2, y - 1, z - 2));
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(x - 2, y - 1, z - 2));
            if (((te != null && (te instanceof IFluidHandler || te instanceof IPetalApothecary || te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.UP))) || bs.func_177230_c() == Blocks.field_150383_bp) && !this.handlers.contains(this.zone)) {
                this.handlers.add(this.zone);
                this.func_70296_d();
            }
            int i = 0;
            while (i < this.handlers.size() && this.tank.getFluidAmount() >= 25) {
                final int zz = this.handlers.get(i);
                x = zz / 5 % 5;
                y = zz / 5 / 5 % 3;
                z = zz % 5;
                final IBlockState bs2 = this.field_145850_b.func_180495_p(this.func_174877_v().func_177982_a(x - 2, y - 1, z - 2));
                final TileEntity tile = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(x - 2, y - 1, z - 2));
                if (tile != null && (tile instanceof IFluidHandler || tile.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.UP))) {
                    IFluidHandler fh = null;
                    if (tile instanceof IFluidHandler) {
                        fh = (IFluidHandler)tile;
                    }
                    else {
                        fh = (IFluidHandler)tile.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, EnumFacing.UP);
                    }
                    if (fh != null) {
                        final int q = fh.fill(new FluidStack(FluidRegistry.WATER, 25), true);
                        if (q > 0) {
                            this.drain(new FluidStack(FluidRegistry.WATER, q), true);
                            this.func_70296_d();
                            this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, zz);
                            break;
                        }
                    }
                }
                else if (tile != null && tile instanceof IPetalApothecary && this.tank.getFluidAmount() >= 1000) {
                    final IPetalApothecary pa = (IPetalApothecary)tile;
                    if (!pa.hasWater()) {
                        pa.setWater(true);
                        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, zz);
                        this.drain(new FluidStack(FluidRegistry.WATER, 1000), true);
                    }
                }
                else {
                    if (bs2.func_177230_c() != Blocks.field_150383_bp || this.tank.getFluidAmount() < 333) {
                        this.handlers.remove(i);
                        this.func_70296_d();
                        continue;
                    }
                    if ((int)bs2.func_177229_b((IProperty)BlockCauldron.field_176591_a) < 3) {
                        final BlockPos pp = this.func_174877_v().func_177982_a(x - 2, y - 1, z - 2);
                        this.field_145850_b.func_180501_a(pp, bs2.func_177231_a((IProperty)BlockCauldron.field_176591_a), 2);
                        this.field_145850_b.func_175666_e(pp, bs2.func_177230_c());
                        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, zz);
                        this.drain(new FluidStack(FluidRegistry.WATER, 333), true);
                    }
                }
                ++i;
            }
            if (this.tank.getFluidAmount() < 1000) {
                float da = (1000 - this.tank.getFluidAmount()) / 1000.0f;
                if (da > 0.1f) {
                    da = 0.1f;
                }
                final float dv = AuraHelper.drainVis(this.func_145831_w(), this.func_174877_v(), da, false);
                final int wa = (int)(1000.0f * dv);
                if (wa > 0) {
                    this.tank.fill(new FluidStack(FluidRegistry.WATER, wa), true);
                    this.func_70296_d();
                    if (this.tank.getFluidAmount() >= this.tank.getCapacity()) {
                        this.syncTile(false);
                    }
                }
            }
        }
    }
    
    public boolean func_145842_c(final int i, final int j) {
        if (i == 1) {
            if (this.field_145850_b.field_72995_K) {
                this.zc = j;
                this.tcount = 5;
            }
            return true;
        }
        return super.func_145842_c(i, j);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (facing == EnumFacing.UP && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (facing == EnumFacing.UP && capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this.tank;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return this.tank.getTankProperties();
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        return 0;
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        final boolean f = this.tank.getFluidAmount() >= this.tank.getCapacity();
        final FluidStack fs = this.tank.drain(resource, doDrain);
        this.func_70296_d();
        if (f && this.tank.getFluidAmount() < this.tank.getCapacity()) {
            this.syncTile(false);
        }
        return fs;
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        final boolean f = this.tank.getFluidAmount() >= this.tank.getCapacity();
        final FluidStack fs = this.tank.drain(maxDrain, doDrain);
        this.func_70296_d();
        if (f && this.tank.getFluidAmount() < this.tank.getCapacity()) {
            this.syncTile(false);
        }
        return fs;
    }
}
