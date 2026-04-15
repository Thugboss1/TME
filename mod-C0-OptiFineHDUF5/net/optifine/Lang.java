// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Iterator;
import com.google.common.collect.Iterables;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.Charsets;
import java.io.InputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import java.util.regex.Pattern;
import com.google.common.base.Splitter;

public class Lang
{
    private static final Splitter splitter;
    private static final Pattern pattern;
    
    public static void resourcesReloaded() {
        final Map localeProperties = cey.getLocaleProperties();
        final List<String> listFiles = new ArrayList<String>();
        final String PREFIX = "optifine/lang/";
        final String EN_US = "en_us";
        final String SUFFIX = ".lang";
        listFiles.add(PREFIX + EN_US + SUFFIX);
        if (!Config.getGameSettings().aJ.equals(EN_US)) {
            listFiles.add(PREFIX + Config.getGameSettings().aJ + SUFFIX);
        }
        final String[] files = listFiles.toArray(new String[listFiles.size()]);
        loadResources((cer)Config.getDefaultResourcePack(), files, localeProperties);
        final cer[] resourcePacks = Config.getResourcePacks();
        for (int i = 0; i < resourcePacks.length; ++i) {
            final cer rp = resourcePacks[i];
            loadResources(rp, files, localeProperties);
        }
    }
    
    private static void loadResources(final cer rp, final String[] files, final Map localeProperties) {
        try {
            for (int i = 0; i < files.length; ++i) {
                final String file = files[i];
                final nf loc = new nf(file);
                if (rp.b(loc)) {
                    final InputStream in = rp.a(loc);
                    if (in != null) {
                        loadLocaleData(in, localeProperties);
                    }
                }
            }
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public static void loadLocaleData(final InputStream is, final Map localeProperties) throws IOException {
        for (final String line : IOUtils.readLines(is, Charsets.UTF_8)) {
            if (!line.isEmpty() && line.charAt(0) != '#') {
                final String[] parts = (String[])Iterables.toArray(Lang.splitter.split((CharSequence)line), (Class)String.class);
                if (parts == null || parts.length != 2) {
                    continue;
                }
                final String key = parts[0];
                final String value = Lang.pattern.matcher(parts[1]).replaceAll("%$1s");
                localeProperties.put(key, value);
            }
        }
    }
    
    public static String get(final String key) {
        return cey.a(key, new Object[0]);
    }
    
    public static String get(final String key, final String def) {
        final String str = cey.a(key, new Object[0]);
        if (str == null || str.equals(key)) {
            return def;
        }
        return str;
    }
    
    public static String getOn() {
        return cey.a("options.on", new Object[0]);
    }
    
    public static String getOff() {
        return cey.a("options.off", new Object[0]);
    }
    
    public static String getFast() {
        return cey.a("options.graphics.fast", new Object[0]);
    }
    
    public static String getFancy() {
        return cey.a("options.graphics.fancy", new Object[0]);
    }
    
    public static String getDefault() {
        return cey.a("generator.default", new Object[0]);
    }
    
    static {
        splitter = Splitter.on('=').limit(2);
        pattern = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
    }
}
