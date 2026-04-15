// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.proxy;

import net.minecraftforge.fml.common.SidedProxy;

public class Proxies
{
    @SidedProxy(clientSide = "forestry.core.proxy.ProxyClient", serverSide = "forestry.core.proxy.ProxyCommon")
    public static ProxyCommon common;
    @SidedProxy(clientSide = "forestry.core.proxy.ProxyRenderClient", serverSide = "forestry.core.proxy.ProxyRender")
    public static ProxyRender render;
}
