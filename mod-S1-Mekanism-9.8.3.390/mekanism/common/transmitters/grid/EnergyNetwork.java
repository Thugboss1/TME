// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.transmitters.grid;

import mekanism.common.base.target.Target;
import mekanism.common.util.MekanismUtils;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.tileentity.TileEntity;
import java.util.Set;
import mekanism.common.util.EmitUtils;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.EnumSet;
import mekanism.api.Coord4D;
import mekanism.common.base.target.EnergyAcceptorTarget;
import java.util.HashSet;
import net.minecraftforge.fml.common.FMLCommonHandler;
import mekanism.api.transmitters.IGridTransmitter;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Collection;
import mekanism.api.energy.EnergyStack;
import mekanism.common.base.EnergyAcceptorWrapper;
import mekanism.api.transmitters.DynamicNetwork;

public class EnergyNetwork extends DynamicNetwork<EnergyAcceptorWrapper, EnergyNetwork, EnergyStack>
{
    public double clientEnergyScale;
    public EnergyStack buffer;
    private double lastPowerScale;
    private double joulesTransmitted;
    private double jouleBufferLastTick;
    
    public EnergyNetwork() {
        this.clientEnergyScale = 0.0;
        this.buffer = new EnergyStack(0.0);
        this.lastPowerScale = 0.0;
        this.joulesTransmitted = 0.0;
        this.jouleBufferLastTick = 0.0;
    }
    
    public EnergyNetwork(final Collection<EnergyNetwork> networks) {
        this.clientEnergyScale = 0.0;
        this.buffer = new EnergyStack(0.0);
        this.lastPowerScale = 0.0;
        this.joulesTransmitted = 0.0;
        this.jouleBufferLastTick = 0.0;
        for (final EnergyNetwork net : networks) {
            if (net != null) {
                this.adoptTransmittersAndAcceptorsFrom(net);
                net.deregister();
            }
        }
        this.register();
    }
    
    @Override
    public void adoptTransmittersAndAcceptorsFrom(final EnergyNetwork net) {
        if (net.jouleBufferLastTick > this.jouleBufferLastTick || net.clientEnergyScale > this.clientEnergyScale) {
            this.clientEnergyScale = net.clientEnergyScale;
            this.jouleBufferLastTick = net.jouleBufferLastTick;
            this.joulesTransmitted = net.joulesTransmitted;
            this.lastPowerScale = net.lastPowerScale;
        }
        final EnergyStack buffer = this.buffer;
        buffer.amount += net.buffer.amount;
        super.adoptTransmittersAndAcceptorsFrom(net);
    }
    
    public static double round(final double d) {
        return (double)(Math.round(d * 10000.0) / 10000L);
    }
    
    @Nullable
    @Override
    public EnergyStack getBuffer() {
        return this.buffer;
    }
    
    @Override
    public void absorbBuffer(final IGridTransmitter<EnergyAcceptorWrapper, EnergyNetwork, EnergyStack> transmitter) {
        final EnergyStack energy = transmitter.getBuffer();
        final EnergyStack buffer = this.buffer;
        buffer.amount += energy.amount;
        energy.amount = 0.0;
    }
    
    @Override
    public void clampBuffer() {
        if (this.buffer.amount > this.getCapacityAsDouble()) {
            this.buffer.amount = this.getCapacityAsDouble();
        }
        if (this.buffer.amount < 0.0) {
            this.buffer.amount = 0.0;
        }
    }
    
    public double getEnergyNeeded() {
        if (FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            return 0.0;
        }
        return this.getCapacityAsDouble() - this.buffer.amount;
    }
    
    private double tickEmit(final double energyToSend) {
        final Set<EnergyAcceptorTarget> targets = new HashSet<EnergyAcceptorTarget>();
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
                final EnergyAcceptorTarget target = new EnergyAcceptorTarget();
                for (final EnumFacing side : sides) {
                    final EnergyAcceptorWrapper acceptor = EnergyAcceptorWrapper.get(tile, side);
                    if (acceptor != null && acceptor.canReceiveEnergy(side) && acceptor.needsEnergy(side)) {
                        ((Target<EnergyAcceptorWrapper, TYPE, EXTRA>)target).addHandler(side, acceptor);
                    }
                }
                final int curHandlers = ((Target<EnergyAcceptorWrapper, TYPE, EXTRA>)target).getHandlers().size();
                if (curHandlers <= 0) {
                    continue;
                }
                targets.add(target);
                totalHandlers += curHandlers;
            }
        }
        return EmitUtils.sendToAcceptors(targets, totalHandlers, energyToSend);
    }
    
    public double emit(final double energyToSend, final boolean doEmit) {
        final double toUse = Math.min(this.getEnergyNeeded(), energyToSend);
        if (doEmit) {
            final EnergyStack buffer = this.buffer;
            buffer.amount += toUse;
        }
        return energyToSend - toUse;
    }
    
    @Override
    public String toString() {
        return "[EnergyNetwork] " + this.transmitters.size() + " transmitters, " + this.possibleAcceptors.size() + " acceptors.";
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        this.clearJoulesTransmitted();
        final double currentPowerScale = this.getPowerScale();
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            if (Math.abs(currentPowerScale - this.lastPowerScale) > 0.01 || (currentPowerScale != this.lastPowerScale && (currentPowerScale == 0.0 || currentPowerScale == 1.0))) {
                this.needsUpdate = true;
            }
            if (this.needsUpdate) {
                MinecraftForge.EVENT_BUS.post((Event)new EnergyTransferEvent(this, currentPowerScale));
                this.lastPowerScale = currentPowerScale;
                this.needsUpdate = false;
            }
            if (this.buffer.amount > 0.0) {
                this.joulesTransmitted = this.tickEmit(this.buffer.amount);
                final EnergyStack buffer = this.buffer;
                buffer.amount -= this.joulesTransmitted;
            }
        }
    }
    
    public double getPowerScale() {
        return Math.max((this.jouleBufferLastTick == 0.0) ? 0.0 : Math.min(Math.ceil(Math.log10(this.getPower()) * 2.0) / 10.0, 1.0), (this.getCapacityAsDouble() == 0.0) ? 0.0 : (this.buffer.amount / this.getCapacityAsDouble()));
    }
    
    public void clearJoulesTransmitted() {
        this.jouleBufferLastTick = this.buffer.amount;
        this.joulesTransmitted = 0.0;
    }
    
    public double getPower() {
        return this.jouleBufferLastTick * 20.0;
    }
    
    @Override
    public String getNeededInfo() {
        return MekanismUtils.getEnergyDisplay(this.getEnergyNeeded());
    }
    
    @Override
    public String getStoredInfo() {
        return MekanismUtils.getEnergyDisplay(this.buffer.amount);
    }
    
    @Override
    public String getFlowInfo() {
        return MekanismUtils.getEnergyDisplay(this.joulesTransmitted) + "/t";
    }
    
    public static class EnergyTransferEvent extends Event
    {
        public final EnergyNetwork energyNetwork;
        public final double power;
        
        public EnergyTransferEvent(final EnergyNetwork network, final double currentPower) {
            this.energyNetwork = network;
            this.power = currentPower;
        }
    }
}
