// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import mekanism.api.gas.GasRegistry;
import java.util.HashSet;
import net.minecraft.nbt.NBTTagCompound;
import io.netty.buffer.ByteBuf;
import java.util.Collection;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import java.util.Iterator;
import mekanism.api.transmitters.DynamicNetwork;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.transmitters.grid.FluidNetwork;
import mekanism.common.transmitters.grid.GasNetwork;
import mekanism.common.transmitters.grid.EnergyNetwork;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.config.MekanismConfig;
import mekanism.api.Coord4D;
import mekanism.api.transmitters.IGridTransmitter;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import net.minecraft.world.IBlockAccess;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketTransmitterUpdate implements IMessageHandler<TransmitterUpdateMessage, IMessage>
{
    public IMessage onMessage(final TransmitterUpdateMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        if (player == null) {
            return null;
        }
        PacketHandler.handlePacket(() -> {
            if (message.coord4D == null) {
                return;
            }
            else {
                final TileEntity tileEntity = message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p);
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, null)) {
                    final IGridTransmitter transmitter = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, null);
                    if (transmitter != null) {
                        if (message.packetType == PacketType.UPDATE) {
                            final DynamicNetwork network = (transmitter.hasTransmitterNetwork() && !message.newNetwork) ? transmitter.getTransmitterNetwork() : transmitter.createEmptyNetwork();
                            network.register();
                            transmitter.setTransmitterNetwork(network);
                            message.transmitterCoords.iterator();
                            final Iterator iterator;
                            while (iterator.hasNext()) {
                                final Coord4D coord = iterator.next();
                                final TileEntity tile = coord.getTileEntity((IBlockAccess)player.field_70170_p);
                                if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, null)) {
                                    CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.GRID_TRANSMITTER_CAPABILITY, null).setTransmitterNetwork(network);
                                }
                            }
                            network.updateCapacity();
                        }
                        else if (!MekanismConfig.current().client.opaqueTransmitters.val() && transmitter.hasTransmitterNetwork()) {
                            final TransmissionType transmissionType = transmitter.getTransmissionType();
                            if (message.packetType == PacketType.ENERGY) {
                                if (transmissionType == TransmissionType.ENERGY) {
                                    transmitter.getTransmitterNetwork().clientEnergyScale = message.power;
                                }
                            }
                            else if (message.packetType == PacketType.GAS) {
                                if (transmissionType == TransmissionType.GAS) {
                                    final GasNetwork net = transmitter.getTransmitterNetwork();
                                    if (message.gasType != null) {
                                        net.refGas = message.gasType;
                                    }
                                    net.buffer = message.gasStack;
                                    net.didTransfer = message.didGasTransfer;
                                }
                            }
                            else if (message.packetType == PacketType.FLUID && transmissionType == TransmissionType.FLUID) {
                                final FluidNetwork net2 = transmitter.getTransmitterNetwork();
                                if (message.fluidType != null) {
                                    net2.refFluid = message.fluidType;
                                }
                                net2.buffer = message.fluidStack;
                                net2.didTransfer = message.didFluidTransfer;
                            }
                        }
                    }
                }
                return;
            }
        }, player);
        return null;
    }
    
    public enum PacketType
    {
        UPDATE, 
        ENERGY, 
        GAS, 
        FLUID;
    }
    
    public static class TransmitterUpdateMessage implements IMessage
    {
        public PacketType packetType;
        public Coord4D coord4D;
        public double power;
        public GasStack gasStack;
        public Gas gasType;
        public boolean didGasTransfer;
        public FluidStack fluidStack;
        public Fluid fluidType;
        public float fluidScale;
        public boolean didFluidTransfer;
        public int amount;
        public boolean newNetwork;
        public Collection<IGridTransmitter> transmittersAdded;
        public Collection<Coord4D> transmitterCoords;
        
        public TransmitterUpdateMessage() {
        }
        
        public TransmitterUpdateMessage(final PacketType type, final Coord4D coord, final Object... data) {
            this.packetType = type;
            this.coord4D = coord;
            switch (this.packetType) {
                case UPDATE: {
                    this.newNetwork = (boolean)data[0];
                    this.transmittersAdded = (Collection)data[1];
                    break;
                }
                case ENERGY: {
                    this.power = (double)data[0];
                    break;
                }
                case GAS: {
                    this.gasStack = (GasStack)data[0];
                    this.didGasTransfer = (boolean)data[1];
                    break;
                }
                case FLUID: {
                    this.fluidStack = (FluidStack)data[0];
                    this.didFluidTransfer = (boolean)data[1];
                    break;
                }
            }
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            this.coord4D.write(dataStream);
            PacketHandler.log("Sending '" + this.packetType + "' update message from coordinate " + this.coord4D);
            switch (this.packetType) {
                case UPDATE: {
                    dataStream.writeBoolean(this.newNetwork);
                    dataStream.writeInt(this.transmittersAdded.size());
                    for (final IGridTransmitter transmitter : this.transmittersAdded) {
                        transmitter.coord().write(dataStream);
                    }
                    break;
                }
                case ENERGY: {
                    dataStream.writeDouble(this.power);
                    break;
                }
                case GAS: {
                    dataStream.writeInt((this.gasStack != null) ? this.gasStack.getGas().getID() : -1);
                    dataStream.writeInt((this.gasStack != null) ? this.gasStack.amount : 0);
                    dataStream.writeBoolean(this.didGasTransfer);
                    break;
                }
                case FLUID: {
                    if (this.fluidStack != null) {
                        dataStream.writeBoolean(true);
                        PacketHandler.writeNBT(dataStream, this.fluidStack.writeToNBT(new NBTTagCompound()));
                    }
                    else {
                        dataStream.writeBoolean(false);
                    }
                    dataStream.writeBoolean(this.didFluidTransfer);
                    break;
                }
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = PacketType.values()[dataStream.readInt()];
            this.coord4D = Coord4D.read(dataStream);
            if (this.packetType == PacketType.UPDATE) {
                this.newNetwork = dataStream.readBoolean();
                this.transmitterCoords = new HashSet<Coord4D>();
                for (int numTransmitters = dataStream.readInt(), i = 0; i < numTransmitters; ++i) {
                    this.transmitterCoords.add(Coord4D.read(dataStream));
                }
            }
            else if (this.packetType == PacketType.ENERGY) {
                this.power = dataStream.readDouble();
            }
            else if (this.packetType == PacketType.GAS) {
                this.gasType = GasRegistry.getGas(dataStream.readInt());
                this.amount = dataStream.readInt();
                this.didGasTransfer = dataStream.readBoolean();
                if (this.gasType != null) {
                    this.gasStack = new GasStack(this.gasType, this.amount);
                }
            }
            else if (this.packetType == PacketType.FLUID) {
                if (dataStream.readBoolean()) {
                    this.fluidStack = FluidStack.loadFluidStackFromNBT(PacketHandler.readNBT(dataStream));
                    this.fluidType = ((this.fluidStack != null) ? this.fluidStack.getFluid() : null);
                }
                else {
                    this.fluidType = null;
                    this.amount = 0;
                    this.fluidStack = null;
                }
                this.didFluidTransfer = dataStream.readBoolean();
            }
        }
    }
}
