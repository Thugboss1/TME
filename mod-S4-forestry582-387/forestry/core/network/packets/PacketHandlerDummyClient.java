// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.PacketBufferForestry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;

@SideOnly(Side.CLIENT)
public class PacketHandlerDummyClient extends PacketHandlerDummy implements IForestryPacketHandlerClient
{
    public static final PacketHandlerDummyClient INSTANCE;
    
    private PacketHandlerDummyClient() {
    }
    
    @Override
    public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
    }
    
    static {
        INSTANCE = new PacketHandlerDummyClient();
    }
}
