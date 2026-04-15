// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.server.core;

import net.minecraft.entity.player.EntityPlayer;
import xaero.common.server.XaeroMinimapServer;

public class XaeroMinimapServerCore
{
    public static XaeroMinimapServer minimapServer;
    
    public static void onServerWorldInfo(final EntityPlayer player) {
        if (XaeroMinimapServerCore.minimapServer == null) {
            return;
        }
        XaeroMinimapServerCore.minimapServer.getServerEvents().onPlayerWorldJoin(player);
    }
}
