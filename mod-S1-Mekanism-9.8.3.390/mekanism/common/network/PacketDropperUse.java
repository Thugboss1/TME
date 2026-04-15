// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.Mekanism;
import mekanism.common.base.ITankManager;
import net.minecraft.world.IBlockAccess;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketDropperUse implements IMessageHandler<DropperUseMessage, IMessage>
{
    public IMessage onMessage(final DropperUseMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final TileEntity tileEntity = message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p);
            if (tileEntity instanceof ITankManager) {
                try {
                    final Object tank = ((ITankManager)tileEntity).getTanks()[message.tankId];
                    if (tank != null) {
                        ITankManager.DropperHandler.useDropper(player, tank, message.mouseButton);
                    }
                }
                catch (final Exception e) {
                    Mekanism.logger.error("FIXME: Packet handling error", (Throwable)e);
                }
            }
            return;
        }, player);
        return null;
    }
    
    public static class DropperUseMessage implements IMessage
    {
        public Coord4D coord4D;
        public int mouseButton;
        public int tankId;
        
        public DropperUseMessage() {
        }
        
        public DropperUseMessage(final Coord4D coord, final int button, final int id) {
            this.coord4D = coord;
            this.mouseButton = button;
            this.tankId = id;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
            dataStream.writeInt(this.mouseButton);
            dataStream.writeInt(this.tankId);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
            this.mouseButton = dataStream.readInt();
            this.tankId = dataStream.readInt();
        }
    }
}
