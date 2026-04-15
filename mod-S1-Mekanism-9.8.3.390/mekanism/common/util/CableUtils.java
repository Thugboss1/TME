// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import mekanism.common.base.target.Target;
import java.util.Set;
import mekanism.common.tile.TileEntityInductionPort;
import java.util.HashSet;
import mekanism.common.base.EnergyAcceptorWrapper;
import net.minecraft.world.IBlockAccess;
import mekanism.common.base.target.EnergyAcceptorTarget;
import mekanism.api.Coord4D;
import mekanism.common.base.IEnergyWrapper;
import cofh.redstoneflux.api.IEnergyReceiver;
import mekanism.api.energy.IStrictEnergyAcceptor;
import mekanism.common.integration.ic2.IC2Integration;
import cofh.redstoneflux.api.IEnergyProvider;
import net.minecraftforge.energy.IEnergyStorage;
import mekanism.api.energy.IStrictEnergyOutputter;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.energy.CapabilityEnergy;
import cofh.redstoneflux.api.IEnergyConnection;
import mekanism.api.transmitters.ITransmitter;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.capabilities.Capabilities;
import mekanism.api.transmitters.IGridTransmitter;
import net.minecraft.tileentity.TileEntity;

public final class CableUtils
{
    public static boolean isCable(final TileEntity tileEntity) {
        final IGridTransmitter gridTransmitter = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, null);
        return gridTransmitter != null && TransmissionType.checkTransmissionType(gridTransmitter, TransmissionType.ENERGY);
    }
    
    public static boolean isValidAcceptorOnSide(final TileEntity cableEntity, final TileEntity tile, final EnumFacing side) {
        return tile != null && !isCable(tile) && (isAcceptor(cableEntity, tile, side) || isOutputter(cableEntity, tile, side) || (MekanismUtils.useRF() && tile instanceof IEnergyConnection && ((IEnergyConnection)tile).canConnectEnergy(side.func_176734_d())) || (MekanismUtils.useForge() && CapabilityUtils.hasCapability((ICapabilityProvider)tile, (Capability<?>)CapabilityEnergy.ENERGY, side.func_176734_d())));
    }
    
    public static TileEntity[] getConnectedOutputters(final TileEntity tileEntity) {
        return getConnectedOutputters(tileEntity, tileEntity.func_174877_v(), tileEntity.func_145831_w());
    }
    
    public static TileEntity[] getConnectedOutputters(final BlockPos pos, final World world) {
        return getConnectedOutputters(MekanismUtils.getTileEntity(world, pos), pos, world);
    }
    
    public static TileEntity[] getConnectedOutputters(final TileEntity source, final BlockPos pos, final World world) {
        final TileEntity[] outputters = { null, null, null, null, null, null };
        for (final EnumFacing orientation : EnumFacing.field_82609_l) {
            final TileEntity outputter = MekanismUtils.getTileEntity(world, pos.func_177972_a(orientation));
            if (isOutputter(source, outputter, orientation)) {
                outputters[orientation.ordinal()] = outputter;
            }
        }
        return outputters;
    }
    
    public static boolean isOutputter(final TileEntity source, final TileEntity tileEntity, final EnumFacing side) {
        if (tileEntity == null) {
            return false;
        }
        final EnumFacing opposite = side.func_176734_d();
        final IStrictEnergyOutputter outputter = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.ENERGY_OUTPUTTER_CAPABILITY, opposite);
        if (outputter != null && outputter.canOutputEnergy(opposite)) {
            return true;
        }
        if (MekanismUtils.useTesla() && CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.TESLA_PRODUCER_CAPABILITY, opposite)) {
            return true;
        }
        final IEnergyStorage forgeStorage;
        if (MekanismUtils.useForge() && (forgeStorage = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, (net.minecraftforge.common.capabilities.Capability<IEnergyStorage>)CapabilityEnergy.ENERGY, opposite)) != null) {
            return forgeStorage.canExtract();
        }
        return (MekanismUtils.useRF() && tileEntity instanceof IEnergyProvider && ((IEnergyConnection)tileEntity).canConnectEnergy(opposite)) || (MekanismUtils.useIC2() && IC2Integration.isOutputter(tileEntity, side));
    }
    
    public static boolean isAcceptor(final TileEntity source, final TileEntity tileEntity, final EnumFacing side) {
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, side.func_176734_d())) {
            return false;
        }
        final IStrictEnergyAcceptor strictEnergyAcceptor;
        if ((strictEnergyAcceptor = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.ENERGY_ACCEPTOR_CAPABILITY, side.func_176734_d())) != null) {
            return strictEnergyAcceptor.canReceiveEnergy(side.func_176734_d());
        }
        if (MekanismUtils.useTesla() && CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.TESLA_CONSUMER_CAPABILITY, side.func_176734_d())) {
            return true;
        }
        final IEnergyStorage energyStorage;
        if (MekanismUtils.useForge() && (energyStorage = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, (net.minecraftforge.common.capabilities.Capability<IEnergyStorage>)CapabilityEnergy.ENERGY, side.func_176734_d())) != null) {
            return energyStorage.canReceive();
        }
        if (MekanismUtils.useRF() && tileEntity instanceof IEnergyReceiver) {
            return ((IEnergyReceiver)tileEntity).canConnectEnergy(side.func_176734_d());
        }
        return MekanismUtils.useIC2() && IC2Integration.isAcceptor(tileEntity, side);
    }
    
    public static void emit(final IEnergyWrapper emitter) {
        final TileEntity tileEntity = (TileEntity)emitter;
        if (!tileEntity.func_145831_w().field_72995_K && MekanismUtils.canFunction(tileEntity)) {
            final double energyToSend = Math.min(emitter.getEnergy(), emitter.getMaxOutput());
            if (energyToSend > 0.0) {
                final Coord4D coord = Coord4D.get(tileEntity);
                final EnergyAcceptorTarget target = new EnergyAcceptorTarget();
                for (final EnumFacing side : EnumFacing.field_82609_l) {
                    if (emitter.sideIsOutput(side)) {
                        final TileEntity tile = coord.offset(side).getTileEntity((IBlockAccess)tileEntity.func_145831_w());
                        if (tile != null && (isValidAcceptorOnSide(tileEntity, tile, side) || isCable(tile))) {
                            final EnumFacing opposite = side.func_176734_d();
                            final EnergyAcceptorWrapper acceptor = EnergyAcceptorWrapper.get(tile, opposite);
                            if (acceptor != null && acceptor.canReceiveEnergy(opposite) && acceptor.needsEnergy(opposite)) {
                                ((Target<EnergyAcceptorWrapper, TYPE, EXTRA>)target).addHandler(opposite, acceptor);
                            }
                        }
                    }
                }
                final int curHandlers = ((Target<EnergyAcceptorWrapper, TYPE, EXTRA>)target).getHandlers().size();
                if (curHandlers > 0) {
                    final Set<EnergyAcceptorTarget> targets = new HashSet<EnergyAcceptorTarget>();
                    targets.add(target);
                    final double sent = EmitUtils.sendToAcceptors(targets, curHandlers, energyToSend);
                    if (emitter instanceof TileEntityInductionPort) {
                        ((TileEntityInductionPort)emitter).removeEnergy(sent, false);
                    }
                    else {
                        emitter.setEnergy(emitter.getEnergy() - sent);
                    }
                }
            }
        }
    }
}
