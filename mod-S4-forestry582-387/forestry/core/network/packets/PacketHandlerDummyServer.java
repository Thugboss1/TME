// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.IForestryPacketHandlerServer;

public class PacketHandlerDummyServer extends PacketHandlerDummy implements IForestryPacketHandlerServer
{
    public static final PacketHandlerDummyServer instance;
    
    private PacketHandlerDummyServer() {
    }
    
    @Override
    public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
    }
    
    static {
        instance = new PacketHandlerDummyServer();
    }
}
