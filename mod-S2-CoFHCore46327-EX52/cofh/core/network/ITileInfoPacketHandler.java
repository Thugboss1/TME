// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraft.entity.player.EntityPlayer;

public interface ITileInfoPacketHandler
{
    void handleTileInfoPacket(final PacketBase p0, final boolean p1, final EntityPlayer p2);
}
