// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.handlers;

import com.google.common.collect.Sets;
import com.google.gson.internal.Streams;
import java.io.Writer;
import com.google.gson.stream.JsonWriter;
import java.io.FileWriter;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.io.Reader;
import com.google.gson.stream.JsonReader;
import java.io.FileReader;
import com.google.gson.JsonObject;
import java.net.URLDecoder;
import java.net.HttpURLConnection;
import javax.annotation.Nullable;
import java.net.Proxy;
import java.net.URL;
import java.io.OutputStream;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import java.io.FileOutputStream;
import java.io.IOException;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.util.function.Predicate;
import java.util.Set;
import java.io.File;

public class FileHandler
{
    public static File rootConfigFolder;
    public static File brandon3055Folder;
    public static File mcDirectory;
    private static final Set<Character> ILLEGAL_CHARACTERS;
    public static final Predicate<String> FILE_NAME_VALIDATOR;
    
    public static void init(final FMLPreInitializationEvent event) {
        FileHandler.rootConfigFolder = event.getModConfigurationDirectory();
        FileHandler.brandon3055Folder = new File(FileHandler.rootConfigFolder, "brandon3055");
        if (!FileHandler.brandon3055Folder.exists() && !FileHandler.brandon3055Folder.mkdirs()) {
            LogHelperBC.error((Object)"Could not create config directory! Things are probably going to break!");
        }
        FileHandler.mcDirectory = FileHandler.rootConfigFolder.getParentFile();
    }
    
    public static void downloadFile(final String sourceUrl, final File output) throws IOException {
        if (!output.exists() && !output.createNewFile()) {
            throw new IOException("Could not create file, Reason unknown refresh ");
        }
        final InputStream is = openURLStream(sourceUrl);
        final OutputStream os = new FileOutputStream(output);
        IOUtils.copy(is, os);
        IOUtils.closeQuietly(is);
        IOUtils.closeQuietly(os);
    }
    
    public static InputStream openURLStream(final URL baseUrl) throws IOException {
        return openURLStream(baseUrl.toString());
    }
    
    public static InputStream openURLStream(final String url) throws IOException {
        return openConnection(url, null).getInputStream();
    }
    
    public static HttpURLConnection openConnection(String url, @Nullable final Proxy proxy) throws IOException {
        HttpURLConnection conn = null;
        int i = 0;
    Label_0177:
        while (i < 5) {
            url = url.replaceAll(" ", "%20");
            final URL resourceUrl = new URL(url);
            if (proxy != null) {
                conn = (HttpURLConnection)resourceUrl.openConnection(proxy);
            }
            else {
                conn = (HttpURLConnection)resourceUrl.openConnection();
            }
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(15000);
            conn.setInstanceFollowRedirects(true);
            conn.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.11 (KHTML, like Gecko) Chrome/23.0.1271.95 Safari/537.11");
            switch (conn.getResponseCode()) {
                case 301:
                case 302: {
                    String location = conn.getHeaderField("Location");
                    location = URLDecoder.decode(location, "UTF-8");
                    final URL base = new URL(url);
                    final URL next = new URL(base, location);
                    url = next.toExternalForm();
                    ++i;
                    continue;
                }
                default: {
                    break Label_0177;
                }
            }
        }
        return conn;
    }
    
    public static JsonObject readObj(final File file) throws IOException {
        try (final JsonReader reader = new JsonReader((Reader)new FileReader(file))) {
            final JsonParser parser = new JsonParser();
            reader.setLenient(true);
            final JsonElement element = parser.parse(reader);
            return element.getAsJsonObject();
        }
    }
    
    public static void writeJson(final JsonObject obj, final File file) throws IOException {
        try (final JsonWriter writer = new JsonWriter((Writer)new FileWriter(file))) {
            writer.setIndent("  ");
            Streams.write((JsonElement)obj, writer);
            writer.flush();
        }
    }
    
    static {
        ILLEGAL_CHARACTERS = Sets.newHashSet((Object[])new Character[] { '/', '\n', '\r', '\t', '\0', '\f', '`', '?', '*', '\\', '<', '>', '|', '\"', ':' });
        FILE_NAME_VALIDATOR = (s -> {
            if (s == null || s.isEmpty()) {
                return false;
            }
            else {
                s.toCharArray();
                final char[] array;
                final int length = array.length;
                int i = 0;
                while (i < length) {
                    final char c = array[i];
                    if (FileHandler.ILLEGAL_CHARACTERS.contains(c)) {
                        return false;
                    }
                    else {
                        ++i;
                    }
                }
                return true;
            }
        });
    }
}
