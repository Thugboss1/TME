// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.advanced;

import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.net.URLConnection;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import de.keksuccino.konkrete.web.WebUtils;
import java.util.Iterator;
import de.keksuccino.konkrete.json.JsonUtils;
import net.minecraft.client.Minecraft;
import java.io.File;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class JsonPlaceholder extends Placeholder
{
    private static final Logger LOGGER;
    protected static volatile Map<String, List<String>> cachedPlaceholders;
    protected static volatile List<String> currentlyUpdatingPlaceholders;
    protected static volatile List<String> invalidWebPlaceholderLinks;
    protected static boolean eventsRegistered;
    
    public JsonPlaceholder() {
        super("json");
        if (!JsonPlaceholder.eventsRegistered) {
            MinecraftForge.EVENT_BUS.register((Object)JsonPlaceholder.class);
            JsonPlaceholder.eventsRegistered = true;
        }
    }
    
    @SubscribeEvent
    public static void onReload(final MenuReloadedEvent e) {
        try {
            JsonPlaceholder.cachedPlaceholders.clear();
            JsonPlaceholder.invalidWebPlaceholderLinks.clear();
            JsonPlaceholder.LOGGER.info("V2 JsonPlaceholder cache successfully cleared!");
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        String source = dps.values.get("source");
        final String jsonPath = dps.values.get("json_path");
        if (source != null && jsonPath != null) {
            source = StringUtils.convertFormatCodes(source, "§", "&");
            File f = new File(source);
            if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                final String linkTemp = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + source;
                f = new File(linkTemp);
            }
            if (f.isFile()) {
                final List<String> json = JsonUtils.getJsonValueByPath(f, jsonPath);
                if (json != null) {
                    return formatJsonToString(json);
                }
            }
            else if (!isInvalidWebPlaceholderLink(source)) {
                final List<String> json = getCachedWebPlaceholder(dps.originalString);
                if (json != null) {
                    return formatJsonToString(json);
                }
                if (!isWebPlaceholderUpdating(dps.originalString)) {
                    cacheWebPlaceholder(dps.originalString, source, jsonPath);
                }
                return "";
            }
        }
        return null;
    }
    
    protected static String formatJsonToString(final List<String> json) {
        if (json.isEmpty()) {
            return "§c[error while formatting JSON string]";
        }
        if (json.size() == 1) {
            return json.get(0);
        }
        String rep = "";
        for (final String s2 : json) {
            if (rep.length() == 0) {
                rep += s2;
            }
            else {
                rep = rep + "%n%" + s2;
            }
        }
        return rep;
    }
    
    protected static boolean isInvalidWebPlaceholderLink(final String link) {
        try {
            return JsonPlaceholder.invalidWebPlaceholderLinks.contains(link);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return true;
        }
    }
    
    protected static List<String> getCachedWebPlaceholder(final String placeholder) {
        try {
            return JsonPlaceholder.cachedPlaceholders.get(placeholder);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected static boolean isWebPlaceholderUpdating(final String placeholder) {
        try {
            return JsonPlaceholder.currentlyUpdatingPlaceholders.contains(placeholder);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return true;
        }
    }
    
    protected static void cacheWebPlaceholder(final String placeholder, final String source, final String jsonPath) {
        try {
            if (!JsonPlaceholder.currentlyUpdatingPlaceholders.contains(placeholder)) {
                JsonPlaceholder.currentlyUpdatingPlaceholders.add(placeholder);
                new Thread(() -> {
                    try {
                        if (WebUtils.isValidUrl(source)) {
                            JsonPlaceholder.cachedPlaceholders.put(placeholder, JsonUtils.getJsonValueByPath(getJsonStringFromURL(source), jsonPath));
                        }
                        else {
                            JsonPlaceholder.invalidWebPlaceholderLinks.add(source);
                        }
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        JsonPlaceholder.currentlyUpdatingPlaceholders.remove(placeholder);
                    }
                    catch (final Exception e3) {
                        e3.printStackTrace();
                    }
                }).start();
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected static String getJsonStringFromURL(final String url) {
        BufferedReader in = null;
        final StringBuilder contentBuilder = new StringBuilder();
        try {
            final URL u = new URL(url);
            final URLConnection con = u.openConnection();
            con.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 5.1; rv:19.0) Gecko/20100101 Firefox/19.0");
            in = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
            String line;
            while ((line = in.readLine()) != null) {
                contentBuilder.append(line);
            }
            in.close();
            final String html = contentBuilder.toString();
            return html;
        }
        catch (final Exception e) {
            try {
                if (in != null) {
                    in.close();
                }
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
            e.printStackTrace();
            return null;
        }
    }
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("source");
        l.add("json_path");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.json", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.json.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.advanced", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        dps.values.put("source", "path_or_link_to_json");
        dps.values.put("json_path", "$.some.json.path");
        return dps;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        JsonPlaceholder.cachedPlaceholders = new HashMap<String, List<String>>();
        JsonPlaceholder.currentlyUpdatingPlaceholders = new ArrayList<String>();
        JsonPlaceholder.invalidWebPlaceholderLinks = new ArrayList<String>();
        JsonPlaceholder.eventsRegistered = false;
    }
}
