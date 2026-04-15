// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network;

import binnie.core.machines.IMachine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.Machine;
import binnie.core.network.packet.MessageSyncTile;
import net.minecraft.network.NetHandlerPlayServer;
import binnie.core.gui.minecraft.ContainerCraftGUI;
import binnie.core.network.packet.MessageCraftGUI;
import net.minecraftforge.fml.relauncher.Side;
import binnie.core.block.TileEntityMetadata;
import binnie.core.network.packet.MessageMetadata;
import binnie.core.BinnieCore;
import binnie.core.network.packet.MessageUpdate;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import binnie.core.network.packet.MessageBinnie;

public enum BinnieCorePacketID implements IPacketID
{
    NETWORK_ENTITY_UPDATE, 
    TILE_METADATA, 
    CRAFT_GUI_ACTION, 
    TILE_DESCRIPTION_SYNC;
    
    @Override
    public void onMessage(final MessageBinnie message, final MessageContext context) {
        if (this == BinnieCorePacketID.NETWORK_ENTITY_UPDATE) {
            final MessageUpdate packet = new MessageUpdate(message);
            final TileEntity tile = packet.getTileEntity(BinnieCore.getBinnieProxy().getWorld());
            if (tile instanceof INetworkedEntity) {
                ((INetworkedEntity)tile).readFromPacket(packet.getPayload());
            }
        }
        else if (this == BinnieCorePacketID.TILE_METADATA) {
            final MessageMetadata packet2 = new MessageMetadata(message);
            final TileEntity tile = packet2.getTileEntity(BinnieCore.getBinnieProxy().getWorld());
            if (tile instanceof TileEntityMetadata) {
                ((TileEntityMetadata)tile).setTileMetadata(packet2.getMeta(), true);
            }
        }
        else if (this == BinnieCorePacketID.CRAFT_GUI_ACTION && context.side == Side.CLIENT) {
            final MessageCraftGUI packet3 = new MessageCraftGUI(message);
            final EntityPlayer player = BinnieCore.getBinnieProxy().getPlayer();
            if (player.field_71070_bA instanceof ContainerCraftGUI && packet3.getTagCompound() != null) {
                ((ContainerCraftGUI)player.field_71070_bA).receiveNBTClient(player, packet3.getTagCompound());
            }
        }
        else if (this == BinnieCorePacketID.CRAFT_GUI_ACTION && context.side == Side.SERVER && context.netHandler instanceof NetHandlerPlayServer) {
            final MessageCraftGUI packet3 = new MessageCraftGUI(message);
            final EntityPlayer player = (EntityPlayer)((NetHandlerPlayServer)context.netHandler).field_147369_b;
            if (player.field_71070_bA instanceof ContainerCraftGUI && packet3.getTagCompound() != null) {
                ((ContainerCraftGUI)player.field_71070_bA).receiveNBTServer(player, packet3.getTagCompound());
            }
        }
        else if (this == BinnieCorePacketID.TILE_DESCRIPTION_SYNC && context.side == Side.CLIENT) {
            final MessageSyncTile packet4 = new MessageSyncTile(message);
            final TileEntity tile = packet4.getTarget(BinnieCore.getBinnieProxy().getWorld());
            if (tile != null && packet4.getTagCompound() != null) {
                final IMachine machine = Machine.getMachine(tile);
                if (machine instanceof INetwork.TilePacketSync) {
                    ((INetwork.TilePacketSync)machine).syncFromNBT(packet4.getTagCompound());
                }
            }
        }
    }
}
