// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal;

import java.util.HashMap;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.text.TextFormatting;
import com.google.gson.JsonObject;
import java.util.Iterator;
import com.google.gson.JsonArray;
import java.util.ArrayList;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.stream.JsonReader;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.Closeable;
import java.net.URL;
import java.io.Writer;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.logging.log4j.Level;
import java.io.Reader;
import org.apache.commons.io.IOUtils;
import java.io.FileReader;
import java.util.Date;
import java.io.File;
import net.minecraftforge.fml.common.ModMetadata;
import java.util.List;
import java.util.Map;

public class ModDescriptionEnhancer
{
    private static boolean hasInit;
    private static Map<String, List<String>> supporters;
    private static Map<String, ModMetadata> mods;
    private static long lastDownload;
    private static boolean shouldDownload;
    
    public static void init() {
        if (ModDescriptionEnhancer.hasInit) {
            return;
        }
        ModDescriptionEnhancer.hasInit = true;
        final File marker = new File("config/codechicken/supporters.marker");
        final File supporters_file = new File("config/codechicken/supporters.json");
        ModDescriptionEnhancer.shouldDownload = !supporters_file.exists();
        final Date date = new Date();
        if (marker.exists()) {
            try {
                final FileReader reader = new FileReader(marker);
                ModDescriptionEnhancer.lastDownload = Long.valueOf(IOUtils.toString((Reader)reader).trim());
                IOUtils.closeQuietly((Reader)reader);
            }
            catch (final IOException | NumberFormatException e) {
                CCLLog.log(Level.WARN, (Object)"Error reading supporters marker file. Deleting..");
                marker.delete();
                ModDescriptionEnhancer.lastDownload = 0L;
            }
        }
        else {
            ModDescriptionEnhancer.shouldDownload = true;
            try {
                if (!marker.getParentFile().exists()) {
                    marker.getParentFile().mkdirs();
                }
                if (!marker.exists()) {
                    marker.createNewFile();
                }
                final PrintWriter writer = new PrintWriter(new FileOutputStream(marker));
                writer.print(date.getTime());
                writer.flush();
                IOUtils.closeQuietly((Writer)writer);
            }
            catch (final IOException e2) {
                CCLLog.log(Level.WARN, e2, (Object)"Error writing supporters marker file.");
            }
        }
        final Thread thread = new Thread(() -> {
            try {
                if (ModDescriptionEnhancer.shouldDownload || date.getTime() >= ModDescriptionEnhancer.lastDownload + 86400000L) {
                    if (!supporters_file.exists()) {
                        supporters_file.createNewFile();
                    }
                    final URL url = new URL("http://chickenbones.net/Files/supporters.json");
                    final URLConnection connection = url.openConnection();
                    connection.setConnectTimeout(5000);
                    connection.setReadTimeout(5000);
                    connection.setRequestProperty("User-Agent", "CC Supporters Downloader.");
                    final InputStream is = connection.getInputStream();
                    final OutputStream fos = new FileOutputStream(supporters_file);
                    IOUtils.copy(is, fos);
                    IOUtils.closeQuietly(new Closeable[] { is, fos });
                }
                parse(supporters_file);
                applySupporters();
            }
            catch (final Exception e3) {
                e3.printStackTrace();
            }
            return;
        });
        thread.setDaemon(true);
        thread.setName("CC Supporters Downloader");
        thread.start();
    }
    
    private static void parse(final File supporters_file) throws IOException {
        final JsonReader reader = new JsonReader((Reader)new FileReader(supporters_file));
        reader.setLenient(true);
        final JsonParser parser = new JsonParser();
        final JsonArray array = parser.parse(reader).getAsJsonArray();
        for (final JsonElement element : array) {
            final JsonObject object = element.getAsJsonObject();
            final String mod = object.get("mod").getAsString();
            final List<String> supporters = new ArrayList<String>();
            for (final JsonElement s : object.get("supporters").getAsJsonArray()) {
                supporters.add(s.getAsString());
            }
            ModDescriptionEnhancer.supporters.put(mod, supporters);
        }
    }
    
    private static void applySupporters() {
        for (final Map.Entry<String, List<String>> entry : ModDescriptionEnhancer.supporters.entrySet()) {
            if (ModDescriptionEnhancer.mods.containsKey(entry.getKey())) {
                final ModMetadata metadata = ModDescriptionEnhancer.mods.get(entry.getKey());
                final String supporters_string = generateList(entry.getValue());
                if (metadata.description.contains("<supporters>")) {
                    metadata.description = metadata.description.replace("<supporters>", supporters_string);
                }
                else {
                    metadata.description += supporters_string;
                }
            }
        }
    }
    
    private static String generateList(final List<String> supporters) {
        final StringBuilder builder = new StringBuilder("\n");
        builder.append(TextFormatting.GOLD).append("Supporters:");
        for (final String supporter : supporters) {
            builder.append("\n").append("    ");
            builder.append(TextFormatting.AQUA).append(supporter);
        }
        return builder.toString();
    }
    
    public static void registerEnhancement(final String mod_id, final String json_name) {
        ModDescriptionEnhancer.mods.put(json_name, FMLCommonHandler.instance().findContainerFor((Object)mod_id).getMetadata());
    }
    
    @Deprecated
    public static void enhanceMod(final Object mod) {
        final ModContainer mc = FMLCommonHandler.instance().findContainerFor(mod);
        mc.getMetadata().description = enhanceDesc(mc.getMetadata().description);
    }
    
    @Deprecated
    public static String enhanceDesc(final String desc) {
        final int supportersIdx = desc.indexOf("Supporters:");
        if (supportersIdx < 0) {
            return desc;
        }
        String supportersList = desc.substring(supportersIdx);
        supportersList = supportersList.replaceAll("\\b(\\w+)\\b", TextFormatting.AQUA + "$1");
        return desc.substring(0, supportersIdx) + supportersList;
    }
    
    static {
        ModDescriptionEnhancer.hasInit = false;
        ModDescriptionEnhancer.supporters = new HashMap<String, List<String>>();
        ModDescriptionEnhancer.mods = new HashMap<String, ModMetadata>();
        ModDescriptionEnhancer.lastDownload = 0L;
    }
}
