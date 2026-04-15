// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.gui.filter.GuiOredictionificatorFilter;
import mekanism.client.gui.GuiOredictionificator;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import mekanism.api.TileNetworkList;
import net.minecraft.inventory.IContainerListener;
import mekanism.common.inventory.container.ContainerFilter;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.container.ContainerOredictionificator;
import mekanism.api.Coord4D;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.Mekanism;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.IBlockAccess;
import mekanism.common.tile.TileEntityOredictionificator;
import net.minecraftforge.fml.common.FMLCommonHandler;
import mekanism.common.PacketHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketOredictionificatorGui implements IMessageHandler<OredictionificatorGuiMessage, IMessage>
{
    public IMessage onMessage(final OredictionificatorGuiMessage message, final MessageContext context) {
        final EntityPlayer player = PacketHandler.getPlayer(context);
        PacketHandler.handlePacket(() -> {
            if (!player.field_70170_p.field_72995_K) {
                final World worldServer = (World)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(message.coord4D.dimensionId);
                if (message.coord4D.getTileEntity((IBlockAccess)worldServer) instanceof TileEntityOredictionificator) {
                    OredictionificatorGuiMessage.openServerGui(message.packetType, message.guiType, worldServer, (EntityPlayerMP)player, message.coord4D, message.index);
                }
            }
            else if (message.coord4D.getTileEntity((IBlockAccess)player.field_70170_p) instanceof TileEntityOredictionificator) {
                try {
                    if (message.packetType == OredictionificatorGuiPacket.CLIENT) {
                        FMLCommonHandler.instance().showGuiScreen((Object)OredictionificatorGuiMessage.getGui(message.packetType, message.guiType, player, player.field_70170_p, message.coord4D.getPos(), -1));
                    }
                    else if (message.packetType == OredictionificatorGuiPacket.CLIENT_INDEX) {
                        FMLCommonHandler.instance().showGuiScreen((Object)OredictionificatorGuiMessage.getGui(message.packetType, message.guiType, player, player.field_70170_p, message.coord4D.getPos(), message.index));
                    }
                    player.field_71070_bA.field_75152_c = message.windowId;
                }
                catch (final Exception e) {
                    Mekanism.logger.error("FIXME: Packet handling error", (Throwable)e);
                }
            }
            return;
        }, player);
        return null;
    }
    
    public enum OredictionificatorGuiPacket
    {
        SERVER, 
        CLIENT, 
        SERVER_INDEX, 
        CLIENT_INDEX;
    }
    
    public static class OredictionificatorGuiMessage implements IMessage
    {
        public Coord4D coord4D;
        public OredictionificatorGuiPacket packetType;
        public int guiType;
        public int windowId;
        public int index;
        
        public OredictionificatorGuiMessage() {
            this.windowId = -1;
            this.index = -1;
        }
        
        public OredictionificatorGuiMessage(final OredictionificatorGuiPacket type, final Coord4D coord, final int guiID, final int extra, final int extra2) {
            this.windowId = -1;
            this.index = -1;
            this.packetType = type;
            this.coord4D = coord;
            this.guiType = guiID;
            if (this.packetType == OredictionificatorGuiPacket.CLIENT) {
                this.windowId = extra;
            }
            else if (this.packetType == OredictionificatorGuiPacket.SERVER_INDEX) {
                this.index = extra;
            }
            else if (this.packetType == OredictionificatorGuiPacket.CLIENT_INDEX) {
                this.windowId = extra;
                this.index = extra2;
            }
        }
        
        public static void openServerGui(final OredictionificatorGuiPacket t, final int guiType, final World world, final EntityPlayerMP playerMP, final Coord4D obj, final int i) {
            Container container = null;
            playerMP.func_71128_l();
            if (guiType == 0) {
                container = new ContainerOredictionificator(playerMP.field_71071_by, (TileEntityOredictionificator)obj.getTileEntity((IBlockAccess)world));
            }
            else if (guiType == 1) {
                container = new ContainerFilter(playerMP.field_71071_by, (TileEntityContainerBlock)obj.getTileEntity((IBlockAccess)world));
            }
            playerMP.func_71117_bO();
            final int window = playerMP.field_71139_cq;
            if (t == OredictionificatorGuiPacket.SERVER) {
                Mekanism.packetHandler.sendTo((IMessage)new OredictionificatorGuiMessage(OredictionificatorGuiPacket.CLIENT, obj, guiType, window, 0), playerMP);
            }
            else if (t == OredictionificatorGuiPacket.SERVER_INDEX) {
                Mekanism.packetHandler.sendTo((IMessage)new OredictionificatorGuiMessage(OredictionificatorGuiPacket.CLIENT_INDEX, obj, guiType, window, i), playerMP);
            }
            playerMP.field_71070_bA = container;
            playerMP.field_71070_bA.field_75152_c = window;
            playerMP.field_71070_bA.func_75132_a((IContainerListener)playerMP);
            if (guiType == 0) {
                final TileEntityOredictionificator tile = (TileEntityOredictionificator)obj.getTileEntity((IBlockAccess)world);
                for (final EntityPlayer player : tile.playersUsing) {
                    Mekanism.packetHandler.sendTo((IMessage)new PacketTileEntity.TileEntityMessage(obj, tile.getFilterPacket(new TileNetworkList())), (EntityPlayerMP)player);
                }
            }
        }
        
        @SideOnly(Side.CLIENT)
        public static GuiScreen getGui(final OredictionificatorGuiPacket packetType, final int type, final EntityPlayer player, final World world, final BlockPos pos, final int index) {
            if (type == 0) {
                return (GuiScreen)new GuiOredictionificator(player.field_71071_by, (TileEntityOredictionificator)world.func_175625_s(pos));
            }
            if (packetType == OredictionificatorGuiPacket.CLIENT) {
                if (type == 1) {
                    return (GuiScreen)new GuiOredictionificatorFilter(player, (TileEntityOredictionificator)world.func_175625_s(pos));
                }
            }
            else if (packetType == OredictionificatorGuiPacket.CLIENT_INDEX && type == 1) {
                return (GuiScreen)new GuiOredictionificatorFilter(player, (TileEntityOredictionificator)world.func_175625_s(pos), index);
            }
            return null;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.packetType.ordinal());
            this.coord4D.write(dataStream);
            dataStream.writeInt(this.guiType);
            if (this.packetType == OredictionificatorGuiPacket.CLIENT || this.packetType == OredictionificatorGuiPacket.CLIENT_INDEX) {
                dataStream.writeInt(this.windowId);
            }
            if (this.packetType == OredictionificatorGuiPacket.SERVER_INDEX || this.packetType == OredictionificatorGuiPacket.CLIENT_INDEX) {
                dataStream.writeInt(this.index);
            }
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.packetType = OredictionificatorGuiPacket.values()[dataStream.readInt()];
            this.coord4D = Coord4D.read(dataStream);
            this.guiType = dataStream.readInt();
            if (this.packetType == OredictionificatorGuiPacket.CLIENT || this.packetType == OredictionificatorGuiPacket.CLIENT_INDEX) {
                this.windowId = dataStream.readInt();
            }
            if (this.packetType == OredictionificatorGuiPacket.SERVER_INDEX || this.packetType == OredictionificatorGuiPacket.CLIENT_INDEX) {
                this.index = dataStream.readInt();
            }
        }
    }
}
