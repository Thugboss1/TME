// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.api.transmitters.TransmissionType;
import mekanism.api.Coord4D;
import java.util.Iterator;
import mekanism.common.tile.component.TileComponentEjector;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import mekanism.api.EnumColor;
import mekanism.common.util.TransporterUtils;
import mekanism.common.Mekanism;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.base.ITileNetwork;
import mekanism.common.base.ISideConfiguration;
import net.minecraft.world.IBlockAccess;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketConfigurationUpdate implements IMessageHandler<ConfigurationUpdateMessage, IMessage>
{
    public IMessage onMessage(final ConfigurationUpdateMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final TileEntity tile = message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p);
            if (tile instanceof ISideConfiguration) {
                final ITileNetwork network = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.TILE_NETWORK_CAPABILITY, null);
                final ISideConfiguration config = (ISideConfiguration)tile;
                if (message.packetType == ConfigurationPacket.EJECT) {
                    config.getConfig().setEjecting(message.transmission, !config.getConfig().isEjecting(message.transmission));
                }
                else if (message.packetType == ConfigurationPacket.SIDE_DATA) {
                    if (message.clickType == 0) {
                        MekanismUtils.incrementOutput(config, message.transmission, message.configIndex);
                    }
                    else if (message.clickType == 1) {
                        MekanismUtils.decrementOutput(config, message.transmission, message.configIndex);
                    }
                    else if (message.clickType == 2) {
                        config.getConfig().getConfig(message.transmission).set(message.configIndex, (byte)0);
                    }
                    tile.func_70296_d();
                    Mekanism.packetHandler.sendToAllTracking((IMessage)new PacketTileEntity.TileEntityMessage(message.coord4D, network.getNetworkedData()), message.coord4D);
                    MekanismUtils.notifyNeighborOfChange(tile.func_145831_w(), message.configIndex, tile.func_174877_v());
                }
                else if (message.packetType == ConfigurationPacket.EJECT_COLOR) {
                    final TileComponentEjector ejector = config.getEjector();
                    if (message.clickType == 0) {
                        ejector.setOutputColor(TransporterUtils.increment(ejector.getOutputColor()));
                    }
                    else if (message.clickType == 1) {
                        ejector.setOutputColor(TransporterUtils.decrement(ejector.getOutputColor()));
                    }
                    else if (message.clickType == 2) {
                        ejector.setOutputColor(null);
                    }
                }
                else if (message.packetType == ConfigurationPacket.INPUT_COLOR) {
                    final EnumFacing side = EnumFacing.func_82600_a(message.inputSide);
                    final TileComponentEjector ejector2 = config.getEjector();
                    if (message.clickType == 0) {
                        ejector2.setInputColor(side, TransporterUtils.increment(ejector2.getInputColor(side)));
                    }
                    else if (message.clickType == 1) {
                        ejector2.setInputColor(side, TransporterUtils.decrement(ejector2.getInputColor(side)));
                    }
                    else if (message.clickType == 2) {
                        ejector2.setInputColor(side, null);
                    }
                }
                else if (message.packetType == ConfigurationPacket.STRICT_INPUT) {
                    config.getEjector().setStrictInput(!config.getEjector().hasStrictInput());
                }
                ((TileEntityBasicBlock)config).playersUsing.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final EntityPlayer p = iterator.next();
                    Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(message.coord4D, network.getNetworkedData()), (EntityPlayerMP)p);
                }
            }
            return;
        }, player);
        return null;
    }
    
    public enum ConfigurationPacket
    {
        EJECT, 
        SIDE_DATA, 
        EJECT_COLOR, 
        INPUT_COLOR, 
        STRICT_INPUT;
    }
    
    public static class ConfigurationUpdateMessage implements IMessage
    {
        public Coord4D coord4D;
        public EnumFacing configIndex;
        public int inputSide;
        public TransmissionType transmission;
        public int clickType;
        public ConfigurationPacket packetType;
        
        public ConfigurationUpdateMessage() {
        }
        
        public ConfigurationUpdateMessage(final ConfigurationPacket type, final Coord4D coord, final int click, final int extra, final TransmissionType trans) {
            this.packetType = type;
            this.coord4D = coord;
            if (this.packetType == ConfigurationPacket.EJECT) {
                this.transmission = trans;
            }
            if (this.packetType == ConfigurationPacket.EJECT_COLOR) {
                this.clickType = click;
            }
            if (this.packetType == ConfigurationPacket.SIDE_DATA) {
                this.clickType = click;
                this.configIndex = EnumFacing.func_82600_a(extra);
                this.transmission = trans;
            }
            if (this.packetType == ConfigurationPacket.INPUT_COLOR) {
                this.clickType = click;
                this.inputSide = extra;
            }
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            this.coord4D.write(dataStream);
            if (this.packetType != ConfigurationPacket.EJECT && this.packetType != ConfigurationPacket.STRICT_INPUT) {
                dataStream.writeInt(this.clickType);
            }
            if (this.packetType == ConfigurationPacket.EJECT) {
                dataStream.writeInt(this.transmission.ordinal());
            }
            if (this.packetType == ConfigurationPacket.SIDE_DATA) {
                dataStream.writeInt(this.configIndex.ordinal());
                dataStream.writeInt(this.transmission.ordinal());
            }
            if (this.packetType == ConfigurationPacket.INPUT_COLOR) {
                dataStream.writeInt(this.inputSide);
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = ConfigurationPacket.values()[dataStream.readInt()];
            this.coord4D = Coord4D.read(dataStream);
            if (this.packetType == ConfigurationPacket.EJECT) {
                this.transmission = TransmissionType.values()[dataStream.readInt()];
            }
            else if (this.packetType == ConfigurationPacket.SIDE_DATA) {
                this.clickType = dataStream.readInt();
                this.configIndex = EnumFacing.func_82600_a(dataStream.readInt());
                this.transmission = TransmissionType.values()[dataStream.readInt()];
            }
            else if (this.packetType == ConfigurationPacket.EJECT_COLOR) {
                this.clickType = dataStream.readInt();
            }
            else if (this.packetType == ConfigurationPacket.INPUT_COLOR) {
                this.clickType = dataStream.readInt();
                this.inputSide = dataStream.readInt();
            }
        }
    }
}
