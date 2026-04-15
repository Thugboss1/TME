// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import net.minecraft.world.World;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import mekanism.api.TileNetworkList;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.Mekanism;
import mekanism.common.base.ITileNetwork;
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

public class PacketTileEntity implements IMessageHandler<TileEntityMessage, IMessage>
{
    public IMessage onMessage(final TileEntityMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        if (player == null) {
            return null;
        }
        PacketHandler.handlePacket(() -> {
            final TileEntity tileEntity = message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p);
            if (CapabilityUtils.hasCapability((ICapabilityProvider)tileEntity, Capabilities.TILE_NETWORK_CAPABILITY, null)) {
                final ITileNetwork network = CapabilityUtils.getCapability((ICapabilityProvider)tileEntity, Capabilities.TILE_NETWORK_CAPABILITY, null);
                try {
                    network.handlePacketData(message.storedBuffer);
                }
                catch (final Exception e) {
                    Mekanism.logger.error("FIXME: Packet handling error", (Throwable)e);
                }
                message.storedBuffer.release();
            }
            return;
        }, player);
        return null;
    }
    
    public static class TileEntityMessage implements IMessage
    {
        public Coord4D coord4D;
        public TileNetworkList parameters;
        public ByteBuf storedBuffer;
        
        public TileEntityMessage() {
            this.storedBuffer = null;
        }
        
        public <TILE extends TileEntity & ITileNetwork> TileEntityMessage(final TILE tile) {
            this(Coord4D.get(tile), tile.getNetworkedData());
        }
        
        public TileEntityMessage(final TileEntity tile, final TileNetworkList params) {
            this(Coord4D.get(tile), params);
        }
        
        public TileEntityMessage(final Coord4D coord, final TileNetworkList params) {
            this.storedBuffer = null;
            this.coord4D = coord;
            this.parameters = params;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
            final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
            if (server != null) {
                final World world = (World)server.func_71218_a(this.coord4D.dimensionId);
                PacketHandler.log("Sending TileEntity packet from coordinate " + this.coord4D + " (" + this.coord4D.getTileEntity((IBlockAccess)world) + ")");
            }
            PacketHandler.encode(this.parameters.toArray(), dataStream);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
            this.storedBuffer = dataStream.copy();
        }
    }
}
