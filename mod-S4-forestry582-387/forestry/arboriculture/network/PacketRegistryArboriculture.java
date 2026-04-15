// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.PacketIdClient;
import forestry.core.network.IPacketRegistry;

public class PacketRegistryArboriculture implements IPacketRegistry
{
    @Override
    public void registerPacketsServer() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerPacketsClient() {
        PacketIdClient.RIPENING_UPDATE.setPacketHandler(new PacketRipeningUpdate.Handler());
    }
}
