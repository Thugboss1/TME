// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.remote;

import biomesoplenty.core.BiomesOPlenty;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import net.minecraft.util.ResourceLocation;
import java.util.UUID;
import java.util.HashMap;

public class TrailManager
{
    private static final String REMOTE_TRAILS_FILE = "https://raw.githubusercontent.com/Glitchfiend/BiomesOPlenty/master/trails.txt";
    public static HashMap<UUID, String> trailsMap;
    public static HashMap<String, ResourceLocation> trailTextures;
    
    public static void retrieveTrails() {
        try {
            final URL url = new URL("https://raw.githubusercontent.com/Glitchfiend/BiomesOPlenty/master/trails.txt");
            final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
            connection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows; U; Windows NT 6.0; ru; rv:1.9.0.11) Gecko/2009060215 Firefox/3.0.11 (.NET CLR 3.5.30729)");
            connection.connect();
            final BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.startsWith("//")) {
                    if (line.isEmpty()) {
                        continue;
                    }
                    final String[] split = line.split(":");
                    TrailManager.trailsMap.put(UUID.fromString(split[0]), split[1]);
                    if (TrailManager.trailTextures.containsKey(split[1])) {
                        continue;
                    }
                    TrailManager.trailTextures.put(split[1], null);
                }
            }
            reader.close();
        }
        catch (final Exception e) {
            BiomesOPlenty.logger.warn("There was an issue retrieving trail info from remote!");
        }
    }
    
    static {
        TrailManager.trailsMap = new HashMap<UUID, String>();
        TrailManager.trailTextures = new HashMap<String, ResourceLocation>();
    }
    
    public enum TrailVisibilityMode
    {
        ALL, 
        OTHERS, 
        NOBODY;
    }
}
