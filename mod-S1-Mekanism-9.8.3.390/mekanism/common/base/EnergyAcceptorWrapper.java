// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.common.integration.forgeenergy.ForgeEnergyIntegration;
import mekanism.common.integration.tesla.TeslaIntegration;
import ic2.api.energy.tile.IEnergyEmitter;
import mekanism.common.integration.ic2.IC2Integration;
import mekanism.common.integration.redstoneflux.RFIntegration;
import org.apache.logging.log4j.LogManager;
import ic2.api.energy.tile.IEnergyTile;
import ic2.api.energy.tile.IEnergySink;
import ic2.api.energy.EnergyNet;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import net.darkhax.tesla.api.ITeslaConsumer;
import mekanism.common.util.MekanismUtils;
import java.util.function.Function;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import org.apache.logging.log4j.Logger;
import mekanism.api.energy.IStrictEnergyAcceptor;

public abstract class EnergyAcceptorWrapper implements IStrictEnergyAcceptor
{
    private static final Logger LOGGER;
    public Coord4D coord;
    
    public static EnergyAcceptorWrapper get(final TileEntity tileEntity, final EnumFacing side) {
        if (tileEntity == null || tileEntity.func_145831_w() == null) {
            return null;
        }
        EnergyAcceptorWrapper wrapper = null;
        if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.ENERGY_ACCEPTOR_CAPABILITY, side)) {
            wrapper = fromCapability(tileEntity, Capabilities.ENERGY_ACCEPTOR_CAPABILITY, side, (Function<IStrictEnergyAcceptor, EnergyAcceptorWrapper>)MekanismAcceptor::new);
        }
        else if (MekanismUtils.useTesla() && CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.TESLA_CONSUMER_CAPABILITY, side)) {
            wrapper = fromCapability(tileEntity, Capabilities.TESLA_CONSUMER_CAPABILITY, side, (Function<ITeslaConsumer, EnergyAcceptorWrapper>)TeslaAcceptor::new);
        }
        else if (MekanismUtils.useForge() && CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, (Capability<?>)CapabilityEnergy.ENERGY, side)) {
            wrapper = fromCapability(tileEntity, (net.minecraftforge.common.capabilities.Capability<IEnergyStorage>)CapabilityEnergy.ENERGY, side, (Function<IEnergyStorage, EnergyAcceptorWrapper>)ForgeAcceptor::new);
        }
        else if (MekanismUtils.useRF() && tileEntity instanceof IEnergyReceiver) {
            wrapper = new RFAcceptor((IEnergyReceiver)tileEntity);
        }
        else if (MekanismUtils.useIC2()) {
            final IEnergyTile tile = EnergyNet.instance.getSubTile(tileEntity.func_145831_w(), tileEntity.func_174877_v());
            if (tile instanceof IEnergySink) {
                wrapper = new IC2Acceptor((IEnergySink)tile);
            }
        }
        if (wrapper != null) {
            wrapper.coord = Coord4D.get(tileEntity);
        }
        return wrapper;
    }
    
    private static <T> EnergyAcceptorWrapper fromCapability(final TileEntity tileEntity, final Capability<T> capability, final EnumFacing side, final Function<T, EnergyAcceptorWrapper> makeAcceptor) {
        final T acceptor = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, capability, side);
        if (acceptor != null) {
            return makeAcceptor.apply(acceptor);
        }
        EnergyAcceptorWrapper.LOGGER.error("Tile {} @ {} told us it had {} cap but returned null", (Object)tileEntity, (Object)tileEntity.func_174877_v(), (Object)capability.getName());
        return null;
    }
    
    public abstract boolean needsEnergy(final EnumFacing p0);
    
    static {
        LOGGER = LogManager.getLogger("Mekanism EnergyAcceptorWrapper");
    }
    
    public static class MekanismAcceptor extends EnergyAcceptorWrapper
    {
        private IStrictEnergyAcceptor acceptor;
        
        public MekanismAcceptor(final IStrictEnergyAcceptor mekAcceptor) {
            this.acceptor = mekAcceptor;
        }
        
        @Override
        public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
            return this.acceptor.acceptEnergy(side, amount, simulate);
        }
        
        @Override
        public boolean canReceiveEnergy(final EnumFacing side) {
            return this.acceptor.canReceiveEnergy(side);
        }
        
        @Override
        public boolean needsEnergy(final EnumFacing side) {
            return this.acceptor.acceptEnergy(side, 1.0, true) > 0.0;
        }
    }
    
    public static class RFAcceptor extends EnergyAcceptorWrapper
    {
        private IEnergyReceiver acceptor;
        
        public RFAcceptor(final IEnergyReceiver rfAcceptor) {
            this.acceptor = rfAcceptor;
        }
        
        @Override
        public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
            return RFIntegration.fromRF(this.acceptor.receiveEnergy(side, RFIntegration.toRF(amount), simulate));
        }
        
        @Override
        public boolean canReceiveEnergy(final EnumFacing side) {
            return this.acceptor.canConnectEnergy(side);
        }
        
        @Override
        public boolean needsEnergy(final EnumFacing side) {
            return this.acceptor.receiveEnergy(side, 1, true) > 0;
        }
    }
    
    public static class IC2Acceptor extends EnergyAcceptorWrapper
    {
        private IEnergySink acceptor;
        
        public IC2Acceptor(final IEnergySink ic2Acceptor) {
            this.acceptor = ic2Acceptor;
        }
        
        @Override
        public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
            final double toTransfer = Math.min(this.acceptor.getDemandedEnergy(), IC2Integration.toEU(amount));
            if (simulate) {
                return IC2Integration.fromEU(toTransfer);
            }
            final double rejects = this.acceptor.injectEnergy(side, toTransfer, 0.0);
            return IC2Integration.fromEU(toTransfer - rejects);
        }
        
        @Override
        public boolean canReceiveEnergy(final EnumFacing side) {
            return this.acceptor.acceptsEnergyFrom((IEnergyEmitter)null, side);
        }
        
        @Override
        public boolean needsEnergy(final EnumFacing side) {
            return this.acceptor.getDemandedEnergy() > 0.0;
        }
    }
    
    public static class TeslaAcceptor extends EnergyAcceptorWrapper
    {
        private ITeslaConsumer acceptor;
        
        public TeslaAcceptor(final ITeslaConsumer teslaConsumer) {
            this.acceptor = teslaConsumer;
        }
        
        @Override
        public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
            return TeslaIntegration.fromTesla(this.acceptor.givePower(TeslaIntegration.toTesla(amount), simulate));
        }
        
        @Override
        public boolean canReceiveEnergy(final EnumFacing side) {
            return this.acceptor.givePower(1L, true) > 0L;
        }
        
        @Override
        public boolean needsEnergy(final EnumFacing side) {
            return this.canReceiveEnergy(side);
        }
    }
    
    public static class ForgeAcceptor extends EnergyAcceptorWrapper
    {
        private IEnergyStorage acceptor;
        
        public ForgeAcceptor(final IEnergyStorage forgeConsumer) {
            this.acceptor = forgeConsumer;
        }
        
        @Override
        public double acceptEnergy(final EnumFacing side, final double amount, final boolean simulate) {
            return ForgeEnergyIntegration.fromForge(this.acceptor.receiveEnergy(ForgeEnergyIntegration.toForge(amount), simulate));
        }
        
        @Override
        public boolean canReceiveEnergy(final EnumFacing side) {
            return this.acceptor.canReceive();
        }
        
        @Override
        public boolean needsEnergy(final EnumFacing side) {
            return this.acceptor.receiveEnergy(1, true) > 0;
        }
    }
}
