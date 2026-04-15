// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.network.packets;

import java.io.IOException;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.PacketBuffer;

public interface IPacketJeiHandler
{
    void readPacketData(final PacketBuffer p0, final EntityPlayer p1) throws IOException;
}
