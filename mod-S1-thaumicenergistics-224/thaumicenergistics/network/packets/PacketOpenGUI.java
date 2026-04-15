// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network.packets;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.entity.player.EntityPlayer;
import thaumicenergistics.client.gui.GuiHandler;
import net.minecraft.util.IThreadListener;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import io.netty.buffer.ByteBuf;
import thaumicenergistics.init.ModGUIs;
import appeng.api.util.AEPartLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketOpenGUI implements IMessage
{
    public int gui;
    public BlockPos pos;
    public AEPartLocation side;
    
    public PacketOpenGUI() {
    }
    
    public PacketOpenGUI(final ModGUIs gui, final BlockPos pos, final AEPartLocation side) {
        this.gui = gui.ordinal();
        this.pos = pos;
        this.side = side;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.gui = buf.readByte();
        this.pos = new BlockPos(buf.readInt(), buf.readInt(), buf.readInt());
        this.side = AEPartLocation.fromOrdinal((int)buf.readByte());
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeByte(this.gui);
        buf.writeInt(this.pos.func_177958_n());
        buf.writeInt(this.pos.func_177956_o());
        buf.writeInt(this.pos.func_177952_p());
        buf.writeByte(this.side.ordinal());
    }
    
    public static class Handler implements IMessageHandler<PacketOpenGUI, IMessage>
    {
        public IMessage onMessage(final PacketOpenGUI message, final MessageContext ctx) {
            final NetHandlerPlayServer handler = ctx.getServerHandler();
            final EntityPlayerMP player = handler.field_147369_b;
            final IThreadListener thread = (IThreadListener)player.field_70170_p;
            thread.func_152344_a(() -> GuiHandler.openGUI(ModGUIs.values()[message.gui], (EntityPlayer)ctx.getServerHandler().field_147369_b, message.pos, message.side));
            return null;
        }
    }
}
