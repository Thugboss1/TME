// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.config;

import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.server.MinecraftServer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.network.NetworkManager;
import javax.annotation.Nullable;

public final class ServerInfo
{
    private static boolean jeiOnServer;
    @Nullable
    private static String worldUid;
    
    private ServerInfo() {
    }
    
    public static boolean isJeiOnServer() {
        return ServerInfo.jeiOnServer;
    }
    
    public static void onConnectedToServer(final boolean jeiOnServer) {
        ServerInfo.jeiOnServer = jeiOnServer;
        ServerInfo.worldUid = null;
    }
    
    public static String getWorldUid(@Nullable final NetworkManager networkManager) {
        if (ServerInfo.worldUid == null) {
            if (networkManager == null) {
                ServerInfo.worldUid = "default";
            }
            else if (networkManager.func_150731_c()) {
                final FMLClientHandler fmlClientHandler = FMLClientHandler.instance();
                final MinecraftServer minecraftServer = fmlClientHandler.getServer();
                if (minecraftServer != null) {
                    ServerInfo.worldUid = minecraftServer.func_71270_I();
                }
            }
            else {
                final ServerData serverData = Minecraft.func_71410_x().func_147104_D();
                if (serverData != null) {
                    ServerInfo.worldUid = serverData.field_78845_b + ' ' + serverData.field_78847_a;
                }
            }
            if (ServerInfo.worldUid == null) {
                ServerInfo.worldUid = "default";
            }
            ServerInfo.worldUid = "world" + ServerInfo.worldUid.hashCode();
        }
        return ServerInfo.worldUid;
    }
    
    static {
        ServerInfo.jeiOnServer = false;
        ServerInfo.worldUid = null;
    }
}
