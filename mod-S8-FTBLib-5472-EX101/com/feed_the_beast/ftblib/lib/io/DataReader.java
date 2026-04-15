// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import java.awt.image.BufferedImage;
import com.google.gson.JsonNull;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.util.Collections;
import java.util.List;
import java.io.Reader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import java.net.URI;
import java.io.InputStream;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.IResource;
import java.io.File;
import java.net.Proxy;
import javax.annotation.Nullable;
import java.net.URL;

public abstract class DataReader
{
    public static final String TEXT = "text/plain; charset=utf-8";
    public static final String JSON = "application/json; charset=utf-8";
    public static final String HTML = "text/html; charset=utf-8";
    public static final String XML = "text/xml; charset=utf-8";
    public static final String PNG = "image/png";
    
    public static HttpDataReader get(final URL url, final RequestMethod requestMethod, final String contentType, @Nullable final HttpDataReader.HttpDataOutput data, final Proxy proxy) {
        return new HttpDataReader(url, requestMethod, contentType, data, proxy);
    }
    
    public static HttpDataReader get(final URL url, final String contentType, final Proxy proxy) {
        return get(url, RequestMethod.GET, contentType, null, proxy);
    }
    
    public static FileDataReader get(final File file) {
        return new FileDataReader(file);
    }
    
    public static StringDataReader get(@Nullable final String string) {
        return new StringDataReader(string);
    }
    
    @SideOnly(Side.CLIENT)
    public static ResourceDataReader get(final IResource resource) {
        return new ResourceDataReader(resource);
    }
    
    public static StreamDataReader get(final InputStream stream) {
        return new StreamDataReader(stream);
    }
    
    public static DataReader get(final URI uri, final Proxy proxy) {
        final String scheme = uri.getScheme();
        switch (scheme) {
            case "http":
            case "https": {
                try {
                    return get(uri.toURL(), "", proxy);
                }
                catch (final Exception ex) {
                    ex.printStackTrace();
                }
            }
            case "file": {
                return get(new File(uri.getPath()));
            }
            case "string": {
                return get(uri.getPath());
            }
            case "mcresource": {
                return getMCResource(uri);
            }
            default: {
                throw new IllegalArgumentException("Unknown URI scheme: " + uri.getScheme() + "!");
            }
        }
    }
    
    private static DataReader getMCResource(final URI uri) {
        try {
            return get(Minecraft.func_71410_x().func_110442_L().func_110536_a(new ResourceLocation(uri.getPath())));
        }
        catch (final Throwable ex) {
            throw new IllegalArgumentException("Failed to load minecraft resource: " + uri.getPath() + "!");
        }
    }
    
    public boolean canRead() {
        return true;
    }
    
    public String string() throws Exception {
        return this.string(64);
    }
    
    public String safeString() {
        if (!this.canRead()) {
            return "";
        }
        try {
            return this.string();
        }
        catch (final Exception ex) {
            return "";
        }
    }
    
    protected static String readStringFromStream(final InputStream stream, final int bufferSize) throws Exception {
        try (final Reader in = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
            final char[] buffer = new char[bufferSize];
            final StringBuilder out = new StringBuilder();
            int read;
            do {
                read = in.read(buffer, 0, bufferSize);
                if (read > 0) {
                    out.append(buffer, 0, read);
                }
            } while (read >= 0);
            return out.toString();
        }
    }
    
    public abstract String string(final int p0) throws Exception;
    
    public abstract List<String> stringList() throws Exception;
    
    public List<String> safeStringList() {
        if (!this.canRead()) {
            return Collections.emptyList();
        }
        try {
            return this.stringList();
        }
        catch (final Exception ex) {
            return Collections.emptyList();
        }
    }
    
    protected static List<String> readStringListFromStream(final InputStream stream) throws Exception {
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            final List<String> list = new ArrayList<String>();
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(line);
            }
            return list;
        }
    }
    
    public abstract JsonElement json() throws Exception;
    
    public JsonElement safeJson() {
        if (!this.canRead()) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        try {
            return this.json();
        }
        catch (final Exception ex) {
            return (JsonElement)JsonNull.INSTANCE;
        }
    }
    
    public abstract BufferedImage image() throws Exception;
}
