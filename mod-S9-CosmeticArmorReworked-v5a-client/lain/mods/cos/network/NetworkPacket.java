// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.network;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.player.EntityPlayerMP;

public abstract class NetworkPacket
{
    public abstract void handlePacketClient();
    
    public abstract void handlePacketServer(final EntityPlayerMP p0);
    
    public abstract void readFromBuffer(final ByteBuf p0);
    
    public abstract void writeToBuffer(final ByteBuf p0);
}
