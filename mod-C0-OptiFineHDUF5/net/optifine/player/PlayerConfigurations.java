// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

import java.util.HashMap;
import net.optifine.http.IFileDownloadListener;
import net.optifine.http.FileDownloadThread;
import net.optifine.http.HttpUtils;
import java.util.Map;

public class PlayerConfigurations
{
    private static Map mapConfigurations;
    private static boolean reloadPlayerItems;
    private static long timeReloadPlayerItemsMs;
    
    public static void renderPlayerItems(final bpx modelBiped, final bua player, final float scale, final float partialTicks) {
        final PlayerConfiguration cfg = getPlayerConfiguration(player);
        if (cfg != null) {
            cfg.renderPlayerItems(modelBiped, player, scale, partialTicks);
        }
    }
    
    public static synchronized PlayerConfiguration getPlayerConfiguration(final bua player) {
        if (PlayerConfigurations.reloadPlayerItems && System.currentTimeMillis() > PlayerConfigurations.timeReloadPlayerItemsMs + 5000L) {
            final bua currentPlayer = (bua)bib.z().h;
            if (currentPlayer != null) {
                setPlayerConfiguration(currentPlayer.getNameClear(), null);
                PlayerConfigurations.timeReloadPlayerItemsMs = System.currentTimeMillis();
            }
        }
        final String name = player.getNameClear();
        if (name == null) {
            return null;
        }
        PlayerConfiguration pc = getMapConfigurations().get(name);
        if (pc == null) {
            pc = new PlayerConfiguration();
            getMapConfigurations().put(name, pc);
            final PlayerConfigurationReceiver pcl = new PlayerConfigurationReceiver(name);
            final String url = HttpUtils.getPlayerItemsUrl() + "/users/" + name + ".cfg";
            final FileDownloadThread fdt = new FileDownloadThread(url, pcl);
            fdt.start();
        }
        return pc;
    }
    
    public static synchronized void setPlayerConfiguration(final String player, final PlayerConfiguration pc) {
        getMapConfigurations().put(player, pc);
    }
    
    private static Map getMapConfigurations() {
        if (PlayerConfigurations.mapConfigurations == null) {
            PlayerConfigurations.mapConfigurations = new HashMap();
        }
        return PlayerConfigurations.mapConfigurations;
    }
    
    static {
        PlayerConfigurations.mapConfigurations = null;
        PlayerConfigurations.reloadPlayerItems = Boolean.getBoolean("player.models.reload");
        PlayerConfigurations.timeReloadPlayerItemsMs = System.currentTimeMillis();
    }
}
