// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.io.InputStream;
import net.minecraft.client.ClientBrandRetriever;
import java.net.HttpURLConnection;
import java.net.URL;

public class VersionCheckThread extends Thread
{
    public VersionCheckThread() {
        super("VersionCheck");
    }
    
    @Override
    public void run() {
        HttpURLConnection conn = null;
        try {
            Config.dbg("Checking for new version");
            final URL url = new URL("http://optifine.net/version/1.12.2/HD_U.txt");
            conn = (HttpURLConnection)url.openConnection();
            if (Config.getGameSettings().t) {
                conn.setRequestProperty("OF-MC-Version", "1.12.2");
                conn.setRequestProperty("OF-MC-Brand", "" + ClientBrandRetriever.getClientModName());
                conn.setRequestProperty("OF-Edition", "HD_U");
                conn.setRequestProperty("OF-Release", "F5");
                conn.setRequestProperty("OF-Java-Version", "" + System.getProperty("java.version"));
                conn.setRequestProperty("OF-CpuCount", "" + Config.getAvailableProcessors());
                conn.setRequestProperty("OF-OpenGL-Version", "" + Config.openGlVersion);
                conn.setRequestProperty("OF-OpenGL-Vendor", "" + Config.openGlVendor);
            }
            conn.setDoInput(true);
            conn.setDoOutput(false);
            conn.connect();
            try {
                final InputStream in = conn.getInputStream();
                final String verStr = Config.readInputStream(in);
                in.close();
                final String[] verLines = Config.tokenize(verStr, "\n\r");
                if (verLines.length < 1) {
                    return;
                }
                final String newVer = verLines[0].trim();
                Config.dbg("Version found: " + newVer);
                if (Config.compareRelease(newVer, "F5") <= 0) {
                    return;
                }
                Config.setNewRelease(newVer);
            }
            finally {
                if (conn != null) {
                    conn.disconnect();
                }
            }
        }
        catch (final Exception e) {
            Config.dbg(e.getClass().getName() + ": " + e.getMessage());
        }
    }
}
