// 
// Decompiled by Procyon v0.6.0
// 

package appeng.parts.p2p;

import net.minecraft.tileentity.TileEntity;
import appeng.me.GridAccessException;
import java.util.ArrayList;
import net.minecraftforge.fluids.Fluid;
import java.util.ArrayDeque;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import appeng.items.parts.PartModels;
import appeng.api.parts.IPartModel;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.capability.FluidTankProperties;
import java.util.Deque;
import net.minecraftforge.fluids.capability.IFluidHandler;

public class PartP2PFluids extends PartP2PTunnel<PartP2PFluids> implements IFluidHandler
{
    private static final P2PModels MODELS;
    private static final ThreadLocal<Deque<PartP2PFluids>> DEPTH;
    private static final FluidTankProperties[] ACTIVE_TANK;
    private static final FluidTankProperties[] INACTIVE_TANK;
    private IFluidHandler cachedTank;
    private int tmpUsed;
    
    public PartP2PFluids(final ItemStack is) {
        super(is);
    }
    
    @PartModels
    public static List<IPartModel> getModels() {
        return PartP2PFluids.MODELS.getModels();
    }
    
    public float getPowerDrainPerTick() {
        return 2.0f;
    }
    
    @Override
    public void onTunnelNetworkChange() {
        this.cachedTank = null;
    }
    
    public void onNeighborChanged(final IBlockAccess w, final BlockPos pos, final BlockPos neighbor) {
        this.cachedTank = null;
        if (this.isOutput()) {
            final PartP2PFluids in = this.getInput();
            if (in != null) {
                in.onTunnelNetworkChange();
            }
        }
    }
    
    public boolean hasCapability(final Capability<?> capabilityClass) {
        return capabilityClass == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY || super.hasCapability(capabilityClass);
    }
    
    public <T> T getCapability(final Capability<T> capabilityClass) {
        if (capabilityClass == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY) {
            return (T)this;
        }
        return super.getCapability(capabilityClass);
    }
    
    public IPartModel getStaticModels() {
        return PartP2PFluids.MODELS.getModel(this.isPowered(), this.isActive());
    }
    
    public IFluidTankProperties[] getTankProperties() {
        if (!this.isOutput()) {
            final PartP2PFluids tun = this.getInput();
            if (tun != null) {
                return (IFluidTankProperties[])PartP2PFluids.ACTIVE_TANK;
            }
        }
        return (IFluidTankProperties[])PartP2PFluids.INACTIVE_TANK;
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        final Deque<PartP2PFluids> stack = this.getDepth();
        for (final PartP2PFluids t : stack) {
            if (t == this) {
                return 0;
            }
        }
        stack.push(this);
        final List<PartP2PFluids> list = this.getOutputs(resource.getFluid());
        int requestTotal = 0;
        Iterator<PartP2PFluids> i = list.iterator();
        while (i.hasNext()) {
            final PartP2PFluids l = i.next();
            final IFluidHandler tank = l.getTarget();
            if (tank != null) {
                l.tmpUsed = tank.fill(resource.copy(), false);
            }
            else {
                l.tmpUsed = 0;
            }
            if (l.tmpUsed <= 0) {
                i.remove();
            }
            else {
                requestTotal += l.tmpUsed;
            }
        }
        if (requestTotal <= 0) {
            if (stack.pop() != this) {
                throw new IllegalStateException("Invalid Recursion detected.");
            }
            return 0;
        }
        else if (!doFill) {
            if (stack.pop() != this) {
                throw new IllegalStateException("Invalid Recursion detected.");
            }
            return Math.min(resource.amount, requestTotal);
        }
        else {
            int available;
            int used;
            PartP2PFluids j;
            FluidStack insert;
            IFluidHandler tank2;
            for (available = resource.amount, i = list.iterator(), used = 0; i.hasNext() && available > 0; available -= insert.amount, used += j.tmpUsed) {
                j = i.next();
                insert = resource.copy();
                insert.amount = (int)Math.ceil(insert.amount * (j.tmpUsed / (double)requestTotal));
                if (insert.amount > available) {
                    insert.amount = available;
                }
                tank2 = j.getTarget();
                if (tank2 != null) {
                    j.tmpUsed = tank2.fill(insert.copy(), true);
                }
                else {
                    j.tmpUsed = 0;
                }
            }
            if (stack.pop() != this) {
                throw new IllegalStateException("Invalid Recursion detected.");
            }
            return used;
        }
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        return null;
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        return null;
    }
    
    private Deque<PartP2PFluids> getDepth() {
        Deque<PartP2PFluids> s = PartP2PFluids.DEPTH.get();
        if (s == null) {
            PartP2PFluids.DEPTH.set(s = new ArrayDeque<PartP2PFluids>());
        }
        return s;
    }
    
    private List<PartP2PFluids> getOutputs(final Fluid input) {
        final List<PartP2PFluids> outs = new ArrayList<PartP2PFluids>();
        try {
            for (final PartP2PFluids l : this.getOutputs()) {
                final IFluidHandler handler = l.getTarget();
                if (handler != null) {
                    outs.add(l);
                }
            }
        }
        catch (final GridAccessException ex) {}
        return outs;
    }
    
    private IFluidHandler getTarget() {
        if (!this.getProxy().isActive()) {
            return null;
        }
        if (this.cachedTank != null) {
            return this.cachedTank;
        }
        final TileEntity te = this.getTile().func_145831_w().func_175625_s(this.getTile().func_174877_v().func_177972_a(this.getSide().getFacing()));
        if (te != null && te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, this.getSide().getFacing().func_176734_d())) {
            return this.cachedTank = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, this.getSide().getFacing().func_176734_d());
        }
        return null;
    }
    
    static {
        MODELS = new P2PModels("part/p2p/p2p_tunnel_fluids");
        DEPTH = new ThreadLocal<Deque<PartP2PFluids>>();
        ACTIVE_TANK = new FluidTankProperties[] { new FluidTankProperties((FluidStack)null, 10000, true, false) };
        INACTIVE_TANK = new FluidTankProperties[] { new FluidTankProperties((FluidStack)null, 0, false, false) };
    }
}
