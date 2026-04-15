// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.block.tile;

import net.minecraftforge.fluids.FluidStack;
import net.minecraft.block.state.IBlockState;
import com.meteor.extrabotany.common.core.network.AbstractPacket;
import com.meteor.extrabotany.common.core.network.ExtraBotanyNetwork;
import net.minecraft.world.WorldServer;
import net.minecraft.world.chunk.Chunk;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidRegistry;
import vazkii.botania.common.block.tile.TileAltar;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidTank;
import com.meteor.extrabotany.common.core.network.FluidUpdatePacket;
import net.minecraft.util.ITickable;
import net.minecraft.tileentity.TileEntity;

public class TileLivingrockBarrel extends TileEntity implements ITickable, FluidUpdatePacket.IFluidPacketReceiver
{
    public FluidTank fluidTank;
    
    public TileLivingrockBarrel() {
        this.fluidTank = new FluidTank(16000) {
            protected void onContentsChanged() {
                TileLivingrockBarrel.this.onContentsChanged(0);
            }
        };
    }
    
    public void func_73660_a() {
        TileAltar tile = null;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            if (this.func_145831_w().func_175625_s(this.func_174877_v().func_177972_a(dir)) instanceof TileAltar) {
                tile = (TileAltar)this.func_145831_w().func_175625_s(this.func_174877_v().func_177972_a(dir));
            }
            if (tile != null && !tile.hasWater && this.fluidTank.getFluid() != null && this.fluidTank.getFluid().getFluid() == FluidRegistry.WATER && this.fluidTank.getFluidAmount() >= 1000) {
                tile.setWater(true);
                this.fluidTank.drain(1000, true);
            }
        }
    }
    
    public void func_145839_a(final NBTTagCompound compound) {
        super.func_145839_a(compound);
        this.fluidTank.readFromNBT(compound.func_74775_l("Fluid"));
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound compound) {
        super.func_189515_b(compound);
        compound.func_74782_a("Fluid", (NBTBase)this.fluidTank.writeToNBT(new NBTTagCompound()));
        return compound;
    }
    
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY.cast((Object)this.fluidTank);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public void onContentsChanged(final int slot) {
        this.refresh();
    }
    
    void refresh() {
        if (this.func_145830_o() && !this.field_145850_b.field_72995_K) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.markAndNotifyBlock(this.field_174879_c, (Chunk)null, state, state, 11);
            this.field_145850_b.func_175685_c(this.field_174879_c, this.func_145838_q(), false);
            ExtraBotanyNetwork.sendToClients((WorldServer)this.field_145850_b, this.func_174877_v(), new FluidUpdatePacket(this.func_174877_v(), this.fluidTank.getFluid()));
        }
    }
    
    public void updateFluidTo(final FluidStack fluid) {
        final int oldAmount = this.fluidTank.getFluidAmount();
        this.fluidTank.setFluid(fluid);
    }
}
