// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.api.Coord4D;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.base.IRedstoneControl;
import net.minecraft.world.IBlockAccess;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketRedstoneControl implements IMessageHandler<RedstoneControlMessage, IMessage>
{
    public IMessage onMessage(final RedstoneControlMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            final TileEntity tileEntity = message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p);
            if (tileEntity instanceof IRedstoneControl) {
                ((IRedstoneControl)tileEntity).setControlType(message.value);
            }
            return;
        }, player);
        return null;
    }
    
    public static class RedstoneControlMessage implements IMessage
    {
        public Coord4D coord4D;
        public IRedstoneControl.RedstoneControl value;
        
        public RedstoneControlMessage() {
        }
        
        public RedstoneControlMessage(final Coord4D coord, final IRedstoneControl.RedstoneControl control) {
            this.coord4D = coord;
            this.value = control;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
            dataStream.writeInt(this.value.ordinal());
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
            this.value = IRedstoneControl.RedstoneControl.values()[dataStream.readInt()];
        }
    }
}
