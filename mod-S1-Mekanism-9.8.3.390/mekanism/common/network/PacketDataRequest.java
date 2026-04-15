// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.common.Mekanism;
import mekanism.common.base.ITileNetwork;
import mekanism.api.transmitters.IGridTransmitter;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.tile.TileEntityMultiblock;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.DimensionManager;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketDataRequest implements IMessageHandler<DataRequestMessage, IMessage>
{
    public IMessage onMessage(final DataRequestMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final World worldServer = (World)DimensionManager.getWorld(message.coord4D.dimensionId);
            if (worldServer != null) {
                final TileEntity tileEntity = message.coord4D.getTileEntity((IBlockAccess)worldServer);
                if (tileEntity instanceof TileEntityMultiblock) {
                    ((TileEntityMultiblock)tileEntity).sendStructure = true;
                }
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, null)) {
                    final IGridTransmitter transmitter = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.GRID_TRANSMITTER_CAPABILITY, null);
                    transmitter.setRequestsUpdate();
                    if (transmitter.hasTransmitterNetwork()) {
                        transmitter.getTransmitterNetwork().addUpdate(player);
                    }
                }
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.TILE_NETWORK_CAPABILITY, null)) {
                    final ITileNetwork network = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.TILE_NETWORK_CAPABILITY, null);
                    Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(tileEntity, network.getNetworkedData()), (EntityPlayerMP)player);
                }
            }
            return;
        }, player);
        return null;
    }
    
    public static class DataRequestMessage implements IMessage
    {
        public Coord4D coord4D;
        
        public DataRequestMessage() {
        }
        
        public DataRequestMessage(final Coord4D coord) {
            this.coord4D = coord;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
        }
    }
}
