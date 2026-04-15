// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters.grid;

import mekanism.common.base.target.Target;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.tileentity.TileEntity;
import java.util.Set;
import mekanism.common.util.EmitUtils;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import mekanism.api.Coord4D;
import mekanism.common.base.target.GasHandlerTarget;
import java.util.HashSet;
import mekanism.api.transmitters.IGridTransmitter;
import javax.annotation.Nullable;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Iterator;
import java.util.Collection;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import mekanism.api.gas.IGasHandler;
import mekanism.api.transmitters.DynamicNetwork;

public class GasNetwork extends DynamicNetwork<IGasHandler, GasNetwork, GasStack>
{
    public int transferDelay;
    public boolean didTransfer;
    public boolean prevTransfer;
    public float gasScale;
    public Gas refGas;
    public GasStack buffer;
    public int prevStored;
    public int prevTransferAmount;
    
    public GasNetwork() {
        this.transferDelay = 0;
        this.prevTransferAmount = 0;
    }
    
    public GasNetwork(final Collection<GasNetwork> networks) {
        this.transferDelay = 0;
        this.prevTransferAmount = 0;
        for (final GasNetwork net : networks) {
            if (net != null) {
                this.adoptTransmittersAndAcceptorsFrom(net);
                net.deregister();
            }
        }
        this.gasScale = this.getScale();
        this.register();
    }
    
    @Override
    public void adoptTransmittersAndAcceptorsFrom(final GasNetwork net) {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            if (net.refGas != null && net.gasScale > this.gasScale) {
                this.gasScale = net.gasScale;
                this.refGas = net.refGas;
                this.buffer = net.buffer;
                net.gasScale = 0.0f;
                net.refGas = null;
                net.buffer = null;
            }
        }
        else if (net.buffer != null) {
            if (this.buffer == null) {
                this.buffer = net.buffer.copy();
            }
            else if (this.buffer.isGasEqual(net.buffer)) {
                final GasStack buffer = this.buffer;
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
    public GasStack getBuffer() {
        return this.buffer;
    }
    
    @Override
    public void absorbBuffer(final IGridTransmitter<IGasHandler, GasNetwork, GasStack> transmitter) {
        final GasStack gas = transmitter.getBuffer();
        if (gas == null || gas.getGas() == null || gas.amount == 0) {
            return;
        }
        if (this.buffer == null || this.buffer.getGas() == null || this.buffer.amount == 0) {
            this.buffer = gas.copy();
            gas.amount = 0;
            return;
        }
        if (this.buffer.isGasEqual(gas)) {
            final GasStack buffer = this.buffer;
            buffer.amount += gas.amount;
        }
        gas.amount = 0;
    }
    
    @Override
    public void clampBuffer() {
        if (this.buffer != null && this.buffer.amount > this.getCapacity()) {
            this.buffer.amount = this.getCapacity();
        }
    }
    
    public int getGasNeeded() {
        return this.getCapacity() - ((this.buffer != null) ? this.buffer.amount : 0);
    }
    
    private int tickEmit(final GasStack stack) {
        final Set<GasHandlerTarget> availableAcceptors = new HashSet<GasHandlerTarget>();
        int totalHandlers = 0;
        final Gas type = stack.getGas();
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
                final GasHandlerTarget target = new GasHandlerTarget(stack);
                for (final EnumFacing side : sides) {
                    if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GAS_HANDLER_CAPABILITY, side)) {
                        final IGasHandler acceptor = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.GAS_HANDLER_CAPABILITY, side);
                        if (acceptor == null || !acceptor.canReceiveGas(side, type)) {
                            continue;
                        }
                        ((Target<IGasHandler, TYPE, EXTRA>)target).addHandler(side, acceptor);
                    }
                }
                final int curHandlers = ((Target<IGasHandler, TYPE, EXTRA>)target).getHandlers().size();
                if (curHandlers <= 0) {
                    continue;
                }
                availableAcceptors.add(target);
                totalHandlers += curHandlers;
            }
        }
        return EmitUtils.sendToAcceptors(availableAcceptors, totalHandlers, stack.amount, stack);
    }
    
    public int emit(final GasStack stack, final boolean doTransfer) {
        if (this.buffer != null && this.buffer.getGas() != stack.getGas()) {
            return 0;
        }
        final int toUse = Math.min(this.getGasNeeded(), stack.amount);
        if (doTransfer) {
            if (this.buffer == null) {
                this.buffer = stack.copy();
                this.buffer.amount = toUse;
            }
            else {
                final GasStack buffer = this.buffer;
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
                MinecraftForge.EVENT_BUS.post((Event)new GasTransferEvent(this, this.buffer, this.didTransfer));
                this.needsUpdate = false;
            }
            this.prevTransfer = this.didTransfer;
            if (this.buffer != null) {
                this.prevTransferAmount = this.tickEmit(this.buffer);
                if (this.prevTransferAmount > 0) {
                    this.didTransfer = true;
                    this.transferDelay = 2;
                }
                final GasStack buffer = this.buffer;
                buffer.amount -= this.prevTransferAmount;
                if (this.buffer.amount <= 0) {
                    this.buffer = null;
                }
            }
        }
    }
    
    @Override
    public void clientTick() {
        super.clientTick();
        this.gasScale = Math.max(this.gasScale, this.getScale());
        if (this.didTransfer && this.gasScale < 1.0f) {
            this.gasScale = Math.max(this.getScale(), Math.min(1.0f, this.gasScale + 0.02f));
        }
        else if (!this.didTransfer && this.gasScale > 0.0f) {
            this.gasScale = Math.max(this.getScale(), Math.max(0.0f, this.gasScale - 0.02f));
            if (this.gasScale == 0.0f) {
                this.buffer = null;
            }
        }
    }
    
    public float getScale() {
        return Math.min(1.0f, (this.buffer == null || this.getCapacity() == 0) ? 0.0f : (this.buffer.amount / (float)this.getCapacity()));
    }
    
    @Override
    public String toString() {
        return "[GasNetwork] " + this.transmitters.size() + " transmitters, " + this.possibleAcceptors.size() + " acceptors.";
    }
    
    @Override
    public String getNeededInfo() {
        return Integer.toString(this.getGasNeeded());
    }
    
    @Override
    public String getStoredInfo() {
        return (this.buffer != null) ? (this.buffer.getGas().getLocalizedName() + " (" + this.buffer.amount + ")") : "None";
    }
    
    @Override
    public String getFlowInfo() {
        return this.prevTransferAmount + "/t";
    }
    
    @Override
    public boolean isCompatibleWith(final GasNetwork other) {
        return super.isCompatibleWith(other) && (this.buffer == null || other.buffer == null || this.buffer.isGasEqual(other.buffer));
    }
    
    @Override
    public boolean compatibleWithBuffer(final GasStack buffer) {
        return super.compatibleWithBuffer(buffer) && (this.buffer == null || buffer == null || this.buffer.isGasEqual(buffer));
    }
    
    public static class GasTransferEvent extends Event
    {
        public final GasNetwork gasNetwork;
        public final GasStack transferType;
        public final boolean didTransfer;
        
        public GasTransferEvent(final GasNetwork network, final GasStack type, final boolean did) {
            this.gasNetwork = network;
            this.transferType = type;
            this.didTransfer = did;
        }
    }
}
