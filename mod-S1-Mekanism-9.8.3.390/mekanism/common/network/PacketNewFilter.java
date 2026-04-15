// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.common.content.miner.MinerFilter;
import mekanism.common.content.transporter.TransporterFilter;
import mekanism.api.Coord4D;
import mekanism.common.PacketHandler;
import java.util.Iterator;
import net.minecraft.world.WorldServer;
import mekanism.common.tile.TileEntityOredictionificator;
import mekanism.common.tile.TileEntityDigitalMiner;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.TileNetworkList;
import mekanism.common.Mekanism;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.IBlockAccess;
import mekanism.common.tile.TileEntityLogisticalSorter;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketNewFilter implements IMessageHandler<NewFilterMessage, IMessage>
{
    public IMessage onMessage(final NewFilterMessage message, final MessageContext context) {
        final WorldServer worldServer = FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(message.coord4D.dimensionId);
        worldServer.func_152344_a(() -> {
            if (message.type == 0 && message.coord4D.getTileEntity((IBlockAccess)worldServer) instanceof TileEntityLogisticalSorter) {
                final TileEntityLogisticalSorter sorter = (TileEntityLogisticalSorter)message.coord4D.getTileEntity((IBlockAccess)worldServer);
                sorter.filters.add(message.tFilter);
                sorter.playersUsing.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final EntityPlayer iterPlayer = iterator.next();
                    final PacketHandler packetHandler = Mekanism.packetHandler;
                    new PacketTileEntity.TileEntityMessage(sorter, sorter.getFilterPacket(new TileNetworkList()));
                    final PacketTileEntity.TileEntityMessage message2;
                    packetHandler.sendTo((IMessage)message2, (EntityPlayerMP)iterPlayer);
                }
            }
            else if (message.type == 1 && message.coord4D.getTileEntity((IBlockAccess)worldServer) instanceof TileEntityDigitalMiner) {
                final TileEntityDigitalMiner miner = (TileEntityDigitalMiner)message.coord4D.getTileEntity((IBlockAccess)worldServer);
                miner.filters.add(message.mFilter);
                miner.playersUsing.iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final EntityPlayer iterPlayer2 = iterator2.next();
                    final PacketHandler packetHandler2 = Mekanism.packetHandler;
                    new PacketTileEntity.TileEntityMessage(miner, miner.getFilterPacket(new TileNetworkList()));
                    final PacketTileEntity.TileEntityMessage message3;
                    packetHandler2.sendTo((IMessage)message3, (EntityPlayerMP)iterPlayer2);
                }
            }
            else if (message.type == 2 && message.coord4D.getTileEntity((IBlockAccess)worldServer) instanceof TileEntityOredictionificator) {
                final TileEntityOredictionificator oredictionificator = (TileEntityOredictionificator)message.coord4D.getTileEntity((IBlockAccess)worldServer);
                oredictionificator.filters.add(message.oFilter);
                oredictionificator.playersUsing.iterator();
                final Iterator iterator3;
                while (iterator3.hasNext()) {
                    final EntityPlayer iterPlayer3 = iterator3.next();
                    final PacketHandler packetHandler3 = Mekanism.packetHandler;
                    new PacketTileEntity.TileEntityMessage(oredictionificator, oredictionificator.getFilterPacket(new TileNetworkList()));
                    final PacketTileEntity.TileEntityMessage message4;
                    packetHandler3.sendTo((IMessage)message4, (EntityPlayerMP)iterPlayer3);
                }
            }
            return;
        });
        return null;
    }
    
    public static class NewFilterMessage implements IMessage
    {
        public Coord4D coord4D;
        public TransporterFilter tFilter;
        public MinerFilter mFilter;
        public TileEntityOredictionificator.OredictionificatorFilter oFilter;
        public byte type;
        
        public NewFilterMessage() {
            this.type = -1;
        }
        
        public NewFilterMessage(final Coord4D coord, final Object filter) {
            this.type = -1;
            this.coord4D = coord;
            if (filter instanceof TransporterFilter) {
                this.tFilter = (TransporterFilter)filter;
                this.type = 0;
            }
            else if (filter instanceof MinerFilter) {
                this.mFilter = (MinerFilter)filter;
                this.type = 1;
            }
            else if (filter instanceof TileEntityOredictionificator.OredictionificatorFilter) {
                this.oFilter = (TileEntityOredictionificator.OredictionificatorFilter)filter;
                this.type = 2;
            }
        }
        
        public void toBytes(final ByteBuf dataStream) {
            this.coord4D.write(dataStream);
            dataStream.writeByte((int)this.type);
            final TileNetworkList data = new TileNetworkList();
            if (this.type == 0) {
                this.tFilter.write(data);
            }
            else if (this.type == 1) {
                this.mFilter.write(data);
            }
            else if (this.type == 2) {
                this.oFilter.write(data);
            }
            PacketHandler.encode(data.toArray(), dataStream);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.coord4D = Coord4D.read(dataStream);
            this.type = dataStream.readByte();
            if (this.type == 0) {
                this.tFilter = TransporterFilter.readFromPacket(dataStream);
            }
            else if (this.type == 1) {
                this.mFilter = MinerFilter.readFromPacket(dataStream);
            }
            else if (this.type == 2) {
                this.oFilter = TileEntityOredictionificator.OredictionificatorFilter.readFromPacket(dataStream);
            }
        }
    }
}
