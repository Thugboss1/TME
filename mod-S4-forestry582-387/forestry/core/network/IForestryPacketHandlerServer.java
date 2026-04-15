// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import java.io.IOException;
import net.minecraft.entity.player.EntityPlayerMP;

public interface IForestryPacketHandlerServer extends IForestryPacketHandler
{
    void onPacketData(final PacketBufferForestry p0, final EntityPlayerMP p1) throws IOException;
}
