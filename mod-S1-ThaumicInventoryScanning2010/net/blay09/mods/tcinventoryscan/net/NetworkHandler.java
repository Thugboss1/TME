// 
// Decompiled by Procyon v0.6.0
// 

package net.blay09.mods.tcinventoryscan.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkHandler
{
    public static final SimpleNetworkWrapper instance;
    
    public static void init() {
        NetworkHandler.instance.registerMessage((Class)HandlerScanSlot.class, (Class)MessageScanSlot.class, 0, Side.SERVER);
        NetworkHandler.instance.registerMessage((Class)HandlerScanSelf.class, (Class)MessageScanSelf.class, 1, Side.SERVER);
    }
    
    static {
        instance = new SimpleNetworkWrapper("tcinventoryscan");
    }
}
