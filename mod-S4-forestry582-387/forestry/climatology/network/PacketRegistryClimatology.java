// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.climatology.network.packets.PacketSelectClimateTargeted;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IPacketRegistry;

public class PacketRegistryClimatology implements IPacketRegistry
{
    @Override
    public void registerPacketsServer() {
        PacketIdServer.SELECT_CLIMATE_TARGETED.setPacketHandler(new PacketSelectClimateTargeted.Handler());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerPacketsClient() {
    }
}
