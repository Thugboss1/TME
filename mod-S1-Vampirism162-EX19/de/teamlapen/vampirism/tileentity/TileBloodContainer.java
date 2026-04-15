// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.tileentity;

import net.minecraft.block.state.IBlockState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraftforge.fluids.FluidTankInfo;
import de.teamlapen.lib.lib.util.FluidTankWithListener;
import net.minecraftforge.fluids.capability.TileFluidHandler;

public class TileBloodContainer extends TileFluidHandler implements FluidTankWithListener.IFluidTankListener
{
    public static final int LEVEL_AMOUNT = 900;
    public static final int CAPACITY = 12600;
    private int lastSyncedAmount;
    
    public TileBloodContainer() {
        this.lastSyncedAmount = Integer.MIN_VALUE;
        this.tank = new FluidTankWithListener(12600).setListener(this);
    }
    
    public FluidTankInfo getTankInfo() {
        return this.tank.getInfo();
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound nbtTag = new NBTTagCompound();
        this.func_189515_b(nbtTag);
        return new SPacketUpdateTileEntity(this.func_174877_v(), 1, this.func_189517_E_());
    }
    
    public NBTTagCompound func_189517_E_() {
        return this.func_189515_b(new NBTTagCompound());
    }
    
    @SideOnly(Side.CLIENT)
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        final FluidStack old = this.tank.getFluid();
        this.func_145839_a(pkt.func_148857_g());
        if ((old != null && !old.isFluidStackIdentical(this.tank.getFluid())) || (old == null && this.tank.getFluid() != null)) {
            this.field_145850_b.func_184138_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 3);
        }
    }
    
    public void onTankContentChanged() {
        final FluidStack fluid = this.getTankInfo().fluid;
        if ((fluid == null && this.lastSyncedAmount != Integer.MIN_VALUE) || (fluid != null && Math.abs(fluid.amount - this.lastSyncedAmount) >= 100)) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            this.func_70296_d();
            this.lastSyncedAmount = ((fluid == null) ? Integer.MIN_VALUE : fluid.amount);
        }
    }
    
    public void setFluidStack(final FluidStack stack) {
        this.tank.setFluid(stack);
    }
}
