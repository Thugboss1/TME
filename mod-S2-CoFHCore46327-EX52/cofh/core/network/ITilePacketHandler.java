// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface ITilePacketHandler
{
    @SideOnly(Side.CLIENT)
    void handleTilePacket(final PacketBase p0);
}
