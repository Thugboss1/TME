// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import net.minecraftforge.common.capabilities.Capability;
import appeng.api.networking.events.MENetworkPowerStatusChange;
import appeng.api.networking.events.MENetworkChannelsChanged;
import appeng.api.networking.events.MENetworkEventSubscribe;
import appeng.api.networking.events.MENetworkBootingStatusChange;
import appeng.api.networking.ticking.TickRateModulation;
import appeng.core.settings.TickRates;
import appeng.api.networking.ticking.TickingRequest;
import appeng.api.networking.IGridNode;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import java.util.Iterator;
import appeng.me.cache.helpers.TunnelCollection;
import appeng.util.inv.WrapperChainedItemHandler;
import appeng.util.Platform;
import appeng.me.GridAccessException;
import net.minecraftforge.items.wrapper.EmptyHandler;
import java.util.ArrayList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import appeng.api.networking.ticking.IGridTickable;
import net.minecraftforge.items.IItemHandler;

public class PartP2PItems extends PartP2PTunnel<PartP2PItems> implements IItemHandler, IGridTickable
{
    private static final float POWER_DRAIN = 2.0f;
    private static final P2PModels MODELS;
    private boolean partVisited;
    private int oldSize;
    private boolean requested;
    private IItemHandler cachedInv;
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartP2PItems.MODELS.getModels();
    }
    
    public PartP2PItems(final ItemStack is) {
        super(is);
        this.partVisited = false;
        this.oldSize = 0;
    }
    
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        this.cachedInv = null;
        final PartP2PItems input = this.getInput();
        if (input != null && this.isOutput()) {
            input.onTunnelNetworkChange();
        }
    }
    
    private IItemHandler getDestination() {
        this.requested = true;
        if (this.cachedInv != null) {
            return this.cachedInv;
        }
        final List<IItemHandler> outs = new ArrayList<IItemHandler>();
        TunnelCollection<PartP2PItems> itemTunnels;
        try {
            itemTunnels = this.getOutputs();
        }
        catch (final GridAccessException e) {
            return EmptyHandler.INSTANCE;
        }
        for (final PartP2PItems t : itemTunnels) {
            final IItemHandler inv = t.getOutputInv();
            if (inv != null && inv != this) {
                if (Platform.getRandomInt() % 2 == 0) {
                    outs.add(inv);
                }
                else {
                    outs.add(0, inv);
                }
            }
        }
        return this.cachedInv = (IItemHandler)new WrapperChainedItemHandler((IItemHandler[])outs.toArray(new IItemHandler[outs.size()]));
    }
    
    private IItemHandler getOutputInv() {
        IItemHandler ret = null;
        if (!this.partVisited) {
            this.partVisited = true;
            if (this.getProxy().isActive()) {
                final EnumFacing facing = this.getSide().getFacing();
                final TileEntity te = this.getTile().func_145831_w().func_175625_s(this.getTile().func_174877_v().func_177972_a(facing));
                if (te != null && te.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d())) {
                    ret = (IItemHandler)te.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, facing.func_176734_d());
                }
            }
            this.partVisited = false;
        }
        return ret;
    }
    
    public TickingRequest getTickingRequest(final IGridNode node) {
        return new TickingRequest(TickRates.ItemTunnel.getMin(), TickRates.ItemTunnel.getMax(), false, false);
    }
    
    public TickRateModulation tickingRequest(final IGridNode node, final int ticksSinceLastCall) {
        final boolean wasReq = this.requested;
        if (this.requested && this.cachedInv != null) {
            ((WrapperChainedItemHandler)this.cachedInv).cycleOrder();
        }
        this.requested = false;
        return wasReq ? TickRateModulation.FASTER : TickRateModulation.SLOWER;
    }
    
    @MENetworkEventSubscribe
    public void changeStateA(final MENetworkBootingStatusChange bs) {
        if (!this.isOutput()) {
            this.cachedInv = null;
            final int olderSize = this.oldSize;
            this.oldSize = this.getDestination().getSlots();
            if (olderSize != this.oldSize) {
                this.getHost().notifyNeighbors();
            }
        }
    }
    
    @MENetworkEventSubscribe
    public void changeStateB(final MENetworkChannelsChanged bs) {
        if (!this.isOutput()) {
            this.cachedInv = null;
            final int olderSize = this.oldSize;
            this.oldSize = this.getDestination().getSlots();
            if (olderSize != this.oldSize) {
                this.getHost().notifyNeighbors();
            }
        }
    }
    
    @MENetworkEventSubscribe
    public void changeStateC(final MENetworkPowerStatusChange bs) {
        if (!this.isOutput()) {
            this.cachedInv = null;
            final int olderSize = this.oldSize;
            this.oldSize = this.getDestination().getSlots();
            if (olderSize != this.oldSize) {
                this.getHost().notifyNeighbors();
            }
        }
    }
    
    @Override
    public void onTunnelNetworkChange() {
        if (!this.isOutput()) {
            this.cachedInv = null;
            final int olderSize = this.oldSize;
            this.oldSize = this.getDestination().getSlots();
            if (olderSize != this.oldSize) {
                this.getHost().notifyNeighbors();
            }
        }
        else {
            final PartP2PItems input = this.getInput();
            if (input != null) {
                input.getHost().notifyNeighbors();
            }
        }
    }
    
    public boolean hasCapability(final Capability<?> capabilityClass) {
        return capabilityClass == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capabilityClass);
    }
    
    public <T> T getCapability(final Capability<T> capabilityClass) {
        if (capabilityClass == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return (T)this;
        }
        return super.getCapability(capabilityClass);
    }
    
    public int getSlots() {
        return this.getDestination().getSlots();
    }
    
    public ItemStack getStackInSlot(final int i) {
        return this.getDestination().getStackInSlot(i);
    }
    
    public ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        return this.getDestination().insertItem(slot, stack, simulate);
    }
    
    public ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return this.getDestination().extractItem(slot, amount, simulate);
    }
    
    public int getSlotLimit(final int slot) {
        return this.getDestination().getSlotLimit(slot);
    }
    
    public float getPowerDrainPerTick() {
        return 2.0f;
    }
    
    public IPartModel getStaticModels() {
        return PartP2PItems.MODELS.getModel(this.isPowered(), this.isActive());
    }
    
    static {
        MODELS = new P2PModels("part/p2p/p2p_tunnel_items");
    }
}
