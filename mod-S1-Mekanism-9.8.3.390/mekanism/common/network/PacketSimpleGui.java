// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.IContainerListener;
import mekanism.common.Mekanism;
import mekanism.api.Coord4D;
import java.util.ArrayList;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraftforge.fml.common.FMLCommonHandler;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import mekanism.common.base.IGuiProvider;
import java.util.List;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketSimpleGui implements IMessageHandler<SimpleGuiMessage, IMessage>
{
    public static List<IGuiProvider> handlers;
    
    public IMessage onMessage(final SimpleGuiMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            if (!player.field_70170_p.field_72995_K) {
                final World worldServer = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(message.coord4D.dimensionId);
                if (message.coord4D.getTileEntity((IBlockAccess)worldServer) instanceof TileEntityBasicBlock) {
                    if (message.guiId != -1) {
                        SimpleGuiMessage.openServerGui(message.guiHandler, message.guiId, (EntityPlayerMP)player, player.field_70170_p, message.coord4D);
                    }
                }
            }
            else {
                FMLCommonHandler.instance().showGuiScreen((Object)SimpleGuiMessage.getGui(message.guiHandler, message.guiId, player, player.field_70170_p, message.coord4D));
                player.field_71070_bA.field_75152_c = message.windowId;
            }
            return;
        }, player);
        return null;
    }
    
    static {
        PacketSimpleGui.handlers = new ArrayList<IGuiProvider>();
    }
    
    public static class SimpleGuiMessage implements IMessage
    {
        public Coord4D coord4D;
        public int guiHandler;
        public int guiId;
        public int windowId;
        
        public SimpleGuiMessage() {
        }
        
        public SimpleGuiMessage(final Coord4D coord, final int handler, final int gui) {
            this.coord4D = coord;
            this.guiHandler = handler;
            this.guiId = gui;
        }
        
        public SimpleGuiMessage(final Coord4D coord, final int handler, final int gui, final int id) {
            this(coord, handler, gui);
            this.windowId = id;
        }
        
        public static void openServerGui(final int handler, final int id, final EntityPlayerMP playerMP, final World world, final Coord4D obj) {
            playerMP.func_71128_l();
            playerMP.func_71117_bO();
            final int window = playerMP.field_71139_cq;
            Mekanism.packetHandler.sendTo((IMessage)new SimpleGuiMessage(obj, handler, id, window), playerMP);
            playerMP.field_71070_bA = PacketSimpleGui.handlers.get(handler).getServerGui(id, (EntityPlayer)playerMP, world, obj.getPos());
            playerMP.field_71070_bA.field_75152_c = window;
            playerMP.field_71070_bA.func_75132_a((IContainerListener)playerMP);
        }
        
        @SideOnly(Side.CLIENT)
        public static GuiScreen getGui(final int handler, final int id, final EntityPlayer player, final World world, final Coord4D obj) {
            return (GuiScreen)PacketSimpleGui.handlers.get(handler).getClientGui(id, player, world, obj.getPos());
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
            dataStream.writeInt(this.guiHandler);
            dataStream.writeInt(this.guiId);
            dataStream.writeInt(this.windowId);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
            this.guiHandler = dataStream.readInt();
            this.guiId = dataStream.readInt();
            this.windowId = dataStream.readInt();
        }
    }
}
