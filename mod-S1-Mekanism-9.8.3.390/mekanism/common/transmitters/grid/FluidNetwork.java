// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters.grid;

import mekanism.common.base.target.Target;
import mekanism.common.util.LangUtils;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.tileentity.TileEntity;
import java.util.Set;
import mekanism.common.util.EmitUtils;
import mekanism.common.util.PipeUtils;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import mekanism.api.Coord4D;
import mekanism.common.base.target.FluidHandlerTarget;
import java.util.HashSet;
import mekanism.api.transmitters.IGridTransmitter;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidHandler;
import mekanism.api.transmitters.DynamicNetwork;

public class FluidNetwork extends DynamicNetwork<IFluidHandler, FluidNetwork, FluidStack>
{
    public int transferDelay;
    public boolean didTransfer;
    public boolean prevTransfer;
    public float fluidScale;
    public Fluid refFluid;
    public FluidStack buffer;
    public int prevStored;
    public int prevTransferAmount;
    
    public FluidNetwork() {
        this.transferDelay = 0;
        this.prevTransferAmount = 0;
    }
    
    public FluidNetwork(final Collection<FluidNetwork> networks) {
        this.transferDelay = 0;
        this.prevTransferAmount = 0;
        for (final FluidNetwork net : networks) {
            if (net != null) {
                this.adoptTransmittersAndAcceptorsFrom(net);
                net.deregister();
            }
        }
        this.fluidScale = this.getScale();
        this.register();
    }
    
    @Override
    public void adoptTransmittersAndAcceptorsFrom(final FluidNetwork net) {
        if (net.buffer != null) {
            if (this.buffer == null) {
                this.buffer = net.buffer.copy();
            }
            else if (this.buffer.getFluid() == net.buffer.getFluid()) {
                final FluidStack buffer = this.buffer;
                buffer.amount += net.buffer.amount;
            }
            else if (net.buffer.amount > this.buffer.amount) {
                this.buffer = net.buffer.copy();
            }
            net.buffer = null;
        }
        super.adoptTransmittersAndAcceptorsFrom(net);
    }
    
    @Nullable
    @Override
    public FluidStack getBuffer() {
        return this.buffer;
    }
    
    @Override
    public void absorbBuffer(final IGridTransmitter<IFluidHandler, FluidNetwork, FluidStack> transmitter) {
        final FluidStack fluid = transmitter.getBuffer();
        if (fluid == null || fluid.amount == 0) {
            return;
        }
        if (this.buffer == null || this.buffer.amount == 0) {
            this.buffer = fluid.copy();
            fluid.amount = 0;
            return;
        }
        if (this.buffer.isFluidEqual(fluid)) {
            final FluidStack buffer = this.buffer;
            buffer.amount += fluid.amount;
        }
        fluid.amount = 0;
    }
    
    @Override
    public void clampBuffer() {
        if (this.buffer != null && this.buffer.amount > this.getCapacity()) {
            this.buffer.amount = this.getCapacity();
        }
    }
    
    public int getFluidNeeded() {
        return this.getCapacity() - ((this.buffer != null) ? this.buffer.amount : 0);
    }
    
    private int tickEmit(final FluidStack fluidToSend) {
        final Set<FluidHandlerTarget> availableAcceptors = new HashSet<FluidHandlerTarget>();
        int totalHandlers = 0;
        for (final Coord4D coord : this.possibleAcceptors) {
            final EnumSet<EnumFacing> sides = this.acceptorDirections.get(coord);
            if (sides != null) {
                if (sides.isEmpty()) {
                    continue;
                }
                final TileEntity tile = coord.getTileEntity((IBlockAccess)this.getWorld());
                if (tile == null) {
                    continue;
                }
                final FluidHandlerTarget target = new FluidHandlerTarget(fluidToSend);
                for (final EnumFacing side : sides) {
                    if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, (Capability<?>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side)) {
                        final IFluidHandler acceptor = CapabilityUtils.getCapability((ICapabilityProvider)tile, (net.minecraftforge.common.capabilities.Capability<IFluidHandler>)CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, side);
                        if (acceptor == null || !PipeUtils.canFill(acceptor, fluidToSend)) {
                            continue;
                        }
                        ((Target<IFluidHandler, TYPE, EXTRA>)target).addHandler(side, acceptor);
                    }
                }
                final int curHandlers = ((Target<IFluidHandler, TYPE, EXTRA>)target).getHandlers().size();
                if (curHandlers <= 0) {
                    continue;
                }
                availableAcceptors.add(target);
                totalHandlers += curHandlers;
            }
        }
        return EmitUtils.sendToAcceptors(availableAcceptors, totalHandlers, fluidToSend.amount, fluidToSend);
    }
    
    public int emit(final FluidStack fluidToSend, final boolean doTransfer) {
        if (fluidToSend == null || (this.buffer != null && this.buffer.getFluid() != fluidToSend.getFluid())) {
            return 0;
        }
        final int toUse = Math.min(this.getFluidNeeded(), fluidToSend.amount);
        if (doTransfer) {
            if (this.buffer == null) {
                this.buffer = fluidToSend.copy();
                this.buffer.amount = toUse;
            }
            else {
                final FluidStack buffer = this.buffer;
                buffer.amount += toUse;
            }
        }
        return toUse;
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            this.prevTransferAmount = 0;
            if (this.transferDelay == 0) {
                this.didTransfer = false;
            }
            else {
                --this.transferDelay;
            }
            final int stored = (this.buffer != null) ? this.buffer.amount : 0;
            if (stored != this.prevStored) {
                this.needsUpdate = true;
            }
            this.prevStored = stored;
            if (this.didTransfer != this.prevTransfer || this.needsUpdate) {
                MinecraftForge.EVENT_BUS.post((Event)new FluidTransferEvent(this, this.buffer, this.didTransfer));
                this.needsUpdate = false;
            }
            this.prevTransfer = this.didTransfer;
            if (this.buffer != null) {
                this.prevTransferAmount = this.tickEmit(this.buffer);
                if (this.prevTransferAmount > 0) {
                    this.didTransfer = true;
                    this.transferDelay = 2;
                }
                if (this.buffer != null) {
                    final FluidStack buffer = this.buffer;
                    buffer.amount -= this.prevTransferAmount;
                    if (this.buffer.amount <= 0) {
                        this.buffer = null;
                    }
                }
            }
        }
    }
    
    @Override
    public void clientTick() {
        super.clientTick();
        this.fluidScale = Math.max(this.fluidScale, this.getScale());
        if (this.didTransfer && this.fluidScale < 1.0f) {
            this.fluidScale = Math.max(this.getScale(), Math.min(1.0f, this.fluidScale + 0.02f));
        }
        else if (!this.didTransfer && this.fluidScale > 0.0f) {
            this.fluidScale = this.getScale();
            if (this.fluidScale == 0.0f) {
                this.buffer = null;
            }
        }
    }
    
    public float getScale() {
        return Math.min(1.0f, (this.buffer == null || this.getCapacity() == 0) ? 0.0f : (this.buffer.amount / (float)this.getCapacity()));
    }
    
    @Override
    public String toString() {
        return "[FluidNetwork] " + this.transmitters.size() + " transmitters, " + this.possibleAcceptors.size() + " acceptors.";
    }
    
    @Override
    public String getNeededInfo() {
        return this.getFluidNeeded() / 1000.0f + " buckets";
    }
    
    @Override
    public String getStoredInfo() {
        return (this.buffer != null) ? (LangUtils.localizeFluidStack(this.buffer) + " (" + this.buffer.amount + " mB)") : "None";
    }
    
    @Override
    public String getFlowInfo() {
        return this.prevTransferAmount + " mB/t";
    }
    
    @Override
    public boolean isCompatibleWith(final FluidNetwork other) {
        return super.isCompatibleWith(other) && (this.buffer == null || other.buffer == null || this.buffer.isFluidEqual(other.buffer));
    }
    
    @Override
    public boolean compatibleWithBuffer(final FluidStack buffer) {
        return super.compatibleWithBuffer(buffer) && (this.buffer == null || buffer == null || this.buffer.isFluidEqual(buffer));
    }
    
    public static class FluidTransferEvent extends Event
    {
        public final FluidNetwork fluidNetwork;
        public final FluidStack fluidType;
        public final boolean didTransfer;
        
        public FluidTransferEvent(final FluidNetwork network, final FluidStack type, final boolean did) {
            this.fluidNetwork = network;
            this.fluidType = type;
            this.didTransfer = did;
        }
    }
}
