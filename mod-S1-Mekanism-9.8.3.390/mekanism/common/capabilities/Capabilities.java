// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaProducer;
import net.darkhax.tesla.api.ITeslaConsumer;
import mekanism.common.base.ILogisticalTransporter;
import mekanism.common.base.ITileNetwork;
import mekanism.api.lasers.ILaserReceptor;
import mekanism.api.IEvaporationSolar;
import mekanism.api.IConfigCardAccess;
import mekanism.api.gas.ITubeConnection;
import mekanism.api.IAlloyInteraction;
import mekanism.api.transmitters.IGridTransmitter;
import mekanism.api.transmitters.IBlockableConnection;
import mekanism.api.IHeatTransfer;
import mekanism.api.gas.IGasHandler;
import mekanism.api.IConfigurable;
import mekanism.api.energy.IStrictEnergyOutputter;
import mekanism.api.energy.IStrictEnergyAcceptor;
import net.minecraftforge.common.capabilities.CapabilityInject;
import mekanism.api.energy.IStrictEnergyStorage;
import net.minecraftforge.common.capabilities.Capability;

public class Capabilities
{
    @CapabilityInject(IStrictEnergyStorage.class)
    public static Capability<IStrictEnergyStorage> ENERGY_STORAGE_CAPABILITY;
    @CapabilityInject(IStrictEnergyAcceptor.class)
    public static Capability<IStrictEnergyAcceptor> ENERGY_ACCEPTOR_CAPABILITY;
    @CapabilityInject(IStrictEnergyOutputter.class)
    public static Capability<IStrictEnergyOutputter> ENERGY_OUTPUTTER_CAPABILITY;
    @CapabilityInject(IConfigurable.class)
    public static Capability<IConfigurable> CONFIGURABLE_CAPABILITY;
    @CapabilityInject(IGasHandler.class)
    public static Capability<IGasHandler> GAS_HANDLER_CAPABILITY;
    @CapabilityInject(IHeatTransfer.class)
    public static Capability<IHeatTransfer> HEAT_TRANSFER_CAPABILITY;
    @CapabilityInject(IBlockableConnection.class)
    public static Capability<IBlockableConnection> BLOCKABLE_CONNECTION_CAPABILITY;
    @CapabilityInject(IGridTransmitter.class)
    public static Capability<IGridTransmitter> GRID_TRANSMITTER_CAPABILITY;
    @CapabilityInject(IAlloyInteraction.class)
    public static Capability<IAlloyInteraction> ALLOY_INTERACTION_CAPABILITY;
    @Deprecated
    @CapabilityInject(ITubeConnection.class)
    public static Capability<ITubeConnection> TUBE_CONNECTION_CAPABILITY;
    @CapabilityInject(IConfigCardAccess.class)
    public static Capability<IConfigCardAccess> CONFIG_CARD_CAPABILITY;
    @CapabilityInject(IConfigCardAccess.ISpecialConfigData.class)
    public static Capability<IConfigCardAccess.ISpecialConfigData> SPECIAL_CONFIG_DATA_CAPABILITY;
    @CapabilityInject(IEvaporationSolar.class)
    public static Capability<IEvaporationSolar> EVAPORATION_SOLAR_CAPABILITY;
    @CapabilityInject(ILaserReceptor.class)
    public static Capability<ILaserReceptor> LASER_RECEPTOR_CAPABILITY;
    @CapabilityInject(ITileNetwork.class)
    public static Capability<ITileNetwork> TILE_NETWORK_CAPABILITY;
    @CapabilityInject(ILogisticalTransporter.class)
    public static Capability<ILogisticalTransporter> LOGISTICAL_TRANSPORTER_CAPABILITY;
    @CapabilityInject(ITeslaConsumer.class)
    public static Capability<ITeslaConsumer> TESLA_CONSUMER_CAPABILITY;
    @CapabilityInject(ITeslaProducer.class)
    public static Capability<ITeslaProducer> TESLA_PRODUCER_CAPABILITY;
    @CapabilityInject(ITeslaHolder.class)
    public static Capability<ITeslaHolder> TESLA_HOLDER_CAPABILITY;
    
    public static void registerCapabilities() {
        DefaultStrictEnergyStorage.register();
        DefaultStrictEnergyAcceptor.register();
        DefaultCableOutputter.register();
        DefaultGridTransmitter.register();
        DefaultLogisticalTransporter.register();
        DefaultBlockableConnection.register();
        DefaultGasHandler.register();
        DefaultTubeConnection.register();
        DefaultConfigurable.register();
        DefaultTileNetwork.register();
        DefaultAlloyInteraction.register();
        DefaultHeatTransfer.register();
        DefaultConfigCardAccess.register();
        DefaultSpecialConfigData.register();
        DefaultEvaporationSolar.register();
        DefaultLaserReceptor.register();
    }
    
    static {
        Capabilities.ENERGY_STORAGE_CAPABILITY = null;
        Capabilities.ENERGY_ACCEPTOR_CAPABILITY = null;
        Capabilities.ENERGY_OUTPUTTER_CAPABILITY = null;
        Capabilities.CONFIGURABLE_CAPABILITY = null;
        Capabilities.GAS_HANDLER_CAPABILITY = null;
        Capabilities.HEAT_TRANSFER_CAPABILITY = null;
        Capabilities.BLOCKABLE_CONNECTION_CAPABILITY = null;
        Capabilities.GRID_TRANSMITTER_CAPABILITY = null;
        Capabilities.ALLOY_INTERACTION_CAPABILITY = null;
        Capabilities.TUBE_CONNECTION_CAPABILITY = null;
        Capabilities.CONFIG_CARD_CAPABILITY = null;
        Capabilities.SPECIAL_CONFIG_DATA_CAPABILITY = null;
        Capabilities.EVAPORATION_SOLAR_CAPABILITY = null;
        Capabilities.LASER_RECEPTOR_CAPABILITY = null;
        Capabilities.TILE_NETWORK_CAPABILITY = null;
        Capabilities.LOGISTICAL_TRANSPORTER_CAPABILITY = null;
        Capabilities.TESLA_CONSUMER_CAPABILITY = null;
        Capabilities.TESLA_PRODUCER_CAPABILITY = null;
        Capabilities.TESLA_HOLDER_CAPABILITY = null;
    }
}
