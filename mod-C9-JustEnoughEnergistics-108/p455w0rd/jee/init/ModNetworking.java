// 
// Decompiled by Procyon v0.6.0
// 

package p455w0rd.jee.init;

import net.minecraftforge.fml.relauncher.Side;
import p455w0rd.jee.packets.PacketJEIPatternRecipe;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class ModNetworking
{
    private static final SimpleNetworkWrapper INSTANCE;
    
    public static SimpleNetworkWrapper getInstance() {
        return ModNetworking.INSTANCE;
    }
    
    public static void init() {
        getInstance().registerMessage((Class)PacketJEIPatternRecipe.class, (Class)PacketJEIPatternRecipe.class, 0, Side.SERVER);
    }
    
    static {
        INSTANCE = new SimpleNetworkWrapper("jee");
    }
}
