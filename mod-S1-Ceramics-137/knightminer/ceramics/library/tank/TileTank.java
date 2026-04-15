// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.library.tank;

import net.minecraft.world.World;
import knightminer.ceramics.network.PacketBase;
import knightminer.ceramics.network.CeramicsNetwork;
import knightminer.ceramics.network.FluidUpdatePacket;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.tileentity.TileEntity;

public class TileTank<T extends TileEntity & IFastMarkDirty> extends FluidTank
{
    protected T parent;
    
    public TileTank(final int capacity, final T parent) {
        super(capacity);
        this.parent = parent;
    }
    
    public int fillInternal(final FluidStack resource, final boolean doFill) {
        final int amount = super.fillInternal(resource, doFill);
        if (amount > 0 && doFill) {
            this.sendUpdate(amount);
        }
        return amount;
    }
    
    public FluidStack drainInternal(final int maxDrain, final boolean doDrain) {
        final FluidStack fluid = super.drainInternal(maxDrain, doDrain);
        if (fluid != null && doDrain) {
            this.sendUpdate(-fluid.amount);
        }
        return fluid;
    }
    
    protected void sendUpdate(final int amount) {
        if (amount != 0) {
            final World world = this.parent.func_145831_w();
            if (!world.field_72995_K) {
                CeramicsNetwork.sendToAllAround(world, this.parent.func_174877_v(), new FluidUpdatePacket(this.parent.func_174877_v(), this.getFluid()));
            }
        }
    }
    
    public void setCapacity(final int capacity) {
        this.capacity = capacity;
        if (this.fluid != null && this.fluid.amount > capacity) {
            this.drain(this.fluid.amount - capacity, true);
        }
    }
    
    protected void onContentsChanged() {
        this.parent.markDirtyFast();
    }
}
