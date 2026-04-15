// 
// Decompiled by Procyon v0.6.0
// 

package forestry.database.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.database.network.packets.PacketExtractItem;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.database.network.packets.PacketInsertItem;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IPacketRegistry;

public class PacketRegistryDatabase implements IPacketRegistry
{
    @Override
    public void registerPacketsServer() {
        PacketIdServer.INSERT_ITEM.setPacketHandler(new PacketInsertItem.Handler());
        PacketIdServer.EXTRACT_ITEM.setPacketHandler(new PacketExtractItem.Handler());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerPacketsClient() {
    }
}
