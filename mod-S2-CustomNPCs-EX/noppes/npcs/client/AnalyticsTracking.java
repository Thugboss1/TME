// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client;

import java.io.OutputStream;
import java.util.UUID;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.entity.player.EntityPlayer;

public class AnalyticsTracking
{
    public static void sendData(final EntityPlayer player, final String event, final String data) {
        new Thread(() -> {
            try {
                final UUID uuid = player.func_110124_au();
                final String analyticsPostData = "v=1&tid=UA-29079943-5&cid=" + uuid.toString() + "&t=event&ec=customnpcs_1.12&ea=" + event + "&el=" + data + "&ev=300";
                final URL url = new URL("https://www.google-analytics.com/collect");
                final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
                connection.setConnectTimeout(10000);
                connection.setReadTimeout(10000);
                connection.setDoOutput(true);
                connection.setUseCaches(false);
                connection.setRequestMethod("POST");
                connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                connection.setRequestProperty("Content-Length", Integer.toString(analyticsPostData.getBytes().length));
                final OutputStream dataOutput = connection.getOutputStream();
                dataOutput.write(analyticsPostData.getBytes());
                dataOutput.close();
                connection.getInputStream().close();
            }
            catch (final IOException ex) {}
        }).start();
    }
}
