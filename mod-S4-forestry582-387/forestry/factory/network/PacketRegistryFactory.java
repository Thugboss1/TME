// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.factory.network.packets.PacketRecipeTransferUpdate;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.factory.network.packets.PacketRecipeTransferRequest;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IPacketRegistry;

public class PacketRegistryFactory implements IPacketRegistry
{
    @Override
    public void registerPacketsServer() {
        PacketIdServer.RECIPE_TRANSFER_REQUEST.setPacketHandler(new PacketRecipeTransferRequest.Handler());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerPacketsClient() {
        PacketIdClient.RECIPE_TRANSFER_UPDATE.setPacketHandler(new PacketRecipeTransferUpdate.Handler());
    }
}
