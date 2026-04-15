// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network;

import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;

public interface IForestryPacket
{
    FMLProxyPacket getPacket();
    
    IPacketId getPacketId();
}
