// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.helper;

import java.util.Objects;
import java.util.HashMap;
import java.util.Iterator;
import appeng.core.sync.AppEngPacket;
import appeng.core.sync.packets.PacketFluidSlot;
import appeng.core.sync.network.NetworkHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import appeng.api.storage.data.IAEFluidStack;
import java.util.Map;
import net.minecraft.inventory.IContainerListener;
import appeng.fluids.util.IAEFluidInventory;
import appeng.fluids.util.AEFluidInventory;
import appeng.fluids.util.IAEFluidTank;

public class FluidSyncHelper
{
    private final IAEFluidTank inv;
    private final IAEFluidTank cache;
    private final int idOffset;
    
    public FluidSyncHelper(final IAEFluidTank inv, final int idOffset) {
        this.inv = inv;
        this.cache = new AEFluidInventory(null, inv.getSlots());
        this.idOffset = idOffset;
    }
    
    public void sendFull(final Iterable<IContainerListener> listeners) {
        this.sendDiffMap(this.createDiffMap(true), listeners);
    }
    
    public void sendDiff(final Iterable<IContainerListener> listeners) {
        this.sendDiffMap(this.createDiffMap(false), listeners);
    }
    
    public void readPacket(final Map<Integer, IAEFluidStack> data) {
        for (int i = 0; i < this.inv.getSlots(); ++i) {
            if (data.containsKey(i + this.idOffset)) {
                this.inv.setFluidInSlot(i, data.get(i + this.idOffset));
            }
        }
    }
    
    private void sendDiffMap(final Map<Integer, IAEFluidStack> data, final Iterable<IContainerListener> listeners) {
        if (data.isEmpty()) {
            return;
        }
        for (final IContainerListener l : listeners) {
            if (l instanceof EntityPlayerMP) {
                NetworkHandler.instance().sendTo(new PacketFluidSlot(data), (EntityPlayerMP)l);
            }
        }
    }
    
    private final Map<Integer, IAEFluidStack> createDiffMap(final boolean full) {
        final Map<Integer, IAEFluidStack> ret = new HashMap<Integer, IAEFluidStack>();
        for (int i = 0; i < this.inv.getSlots(); ++i) {
            if (full || !this.equalsSlot(i)) {
                ret.put(i + this.idOffset, this.inv.getFluidInSlot(i));
            }
            if (!full) {
                this.cache.setFluidInSlot(i, this.inv.getFluidInSlot(i));
            }
        }
        return ret;
    }
    
    private final boolean equalsSlot(final int slot) {
        final IAEFluidStack stackA = this.inv.getFluidInSlot(slot);
        final IAEFluidStack stackB = this.cache.getFluidInSlot(slot);
        return Objects.equals(stackA, stackB) && (stackA == null || stackA.getStackSize() == stackB.getStackSize());
    }
}
