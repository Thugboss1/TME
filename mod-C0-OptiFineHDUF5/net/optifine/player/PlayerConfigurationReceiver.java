// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.player;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import net.optifine.http.IFileDownloadListener;

public class PlayerConfigurationReceiver implements IFileDownloadListener
{
    private String player;
    
    public PlayerConfigurationReceiver(final String player) {
        this.player = null;
        this.player = player;
    }
    
    @Override
    public void fileDownloadFinished(final String url, final byte[] bytes, final Throwable exception) {
        if (bytes == null) {
            return;
        }
        try {
            final String str = new String(bytes, "ASCII");
            final JsonParser jp = new JsonParser();
            final JsonElement je = jp.parse(str);
            final PlayerConfigurationParser pcp = new PlayerConfigurationParser(this.player);
            final PlayerConfiguration pc = pcp.parsePlayerConfiguration(je);
            if (pc != null) {
                pc.setInitialized(true);
                PlayerConfigurations.setPlayerConfiguration(this.player, pc);
            }
        }
        catch (final Exception e) {
            Config.dbg("Error parsing configuration: " + url + ", " + e.getClass().getName() + ": " + e.getMessage());
        }
    }
}
