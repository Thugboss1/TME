// 
// Decompiled by Procyon v0.6.0
// 

package com.artemis.artemislib.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkHandler
{
    public static final SimpleNetworkWrapper INSTANCE;
    private static int ID;
    
    private static int nextId() {
        return NetworkHandler.ID++;
    }
    
    public static void init() {
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("artemislib".toLowerCase());
        NetworkHandler.ID = 0;
    }
}
