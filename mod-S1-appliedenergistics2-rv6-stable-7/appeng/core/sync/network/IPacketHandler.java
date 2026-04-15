// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.network;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import net.minecraft.network.INetHandler;

public interface IPacketHandler
{
    void onPacketData(final INetworkInfo p0, final INetHandler p1, final FMLProxyPacket p2, final EntityPlayer p3);
}
