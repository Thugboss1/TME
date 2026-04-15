// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v1.placeholders;

import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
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
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.api.placeholder.PlaceholderTextContainer;

public class JsonPlaceholder extends PlaceholderTextContainer
{
    private static final Logger LOGGER;
    protected static volatile Map<String, List<String>> cachedPlaceholders;
    protected static volatile List<String> currentlyUpdatingPlaceholders;
    protected static volatile List<String> invalidWebPlaceholderLinks;
    protected static boolean eventsRegistered;
    
    public JsonPlaceholder() {
        super("fancymenu_placeholder_json");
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
            JsonPlaceholder.LOGGER.info("JsonPlaceholder cache successfully cleared!");
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public String replacePlaceholders(final String rawIn) {
        String s = rawIn;
        try {
            if (s.contains("%json:")) {
                final List<List<String>> placeholders = getJsonPlaceholders(rawIn);
                for (final List<String> l : placeholders) {
                    final String raw = l.get(0);
                    final String link = l.get(1);
                    final String jsonPath = l.get(2);
                    File f = new File(link);
                    if (!f.exists() || !f.getAbsolutePath().replace("\\", "/").startsWith(Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/"))) {
                        final String linkTemp = Minecraft.func_71410_x().field_71412_D.getAbsolutePath().replace("\\", "/") + "/" + link;
                        f = new File(linkTemp);
                    }
                    if (f.isFile()) {
                        final List<String> json = JsonUtils.getJsonValueByPath(f, jsonPath);
                        if (json == null) {
                            continue;
                        }
                        s = replace(s, raw, json);
                    }
                    else {
                        if (isInvalidWebPlaceholderLink(link)) {
                            continue;
                        }
                        final List<String> json = getCachedWebPlaceholder(raw);
                        if (json != null) {
                            s = replace(s, raw, json);
                        }
                        else {
                            if (!isWebPlaceholderUpdating(raw)) {
                                cacheWebPlaceholder(raw, link, jsonPath);
                            }
                            s = s.replace(raw, "");
                        }
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return s;
    }
    
    protected static String replace(String s, final String raw, final List<String> json) {
        if (!json.isEmpty()) {
            if (json.size() == 1) {
                s = s.replace(raw, json.get(0));
            }
            else {
                String rep = "";
                for (final String s2 : json) {
                    if (rep.length() == 0) {
                        rep += s2;
                    }
                    else {
                        rep = rep + "%n%" + s2;
                    }
                }
                s = s.replace(raw, rep);
            }
        }
        return s;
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
    
    protected static void cacheWebPlaceholder(final String placeholder, final String link, final String jsonPath) {
        try {
            if (!JsonPlaceholder.currentlyUpdatingPlaceholders.contains(placeholder)) {
                JsonPlaceholder.currentlyUpdatingPlaceholders.add(placeholder);
                new Thread(() -> {
                    try {
                        if (WebUtils.isValidUrl(link)) {
                            JsonPlaceholder.cachedPlaceholders.put(placeholder, JsonUtils.getJsonValueByPath(getJsonStringFromURL(link), jsonPath));
                        }
                        else {
                            JsonPlaceholder.invalidWebPlaceholderLinks.add(link);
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
    
    protected static List<List<String>> getJsonPlaceholders(final String rawIn) {
        final List<List<String>> l = new ArrayList<List<String>>();
        if (rawIn.contains("%json:")) {
            for (final String s : rawIn.split("%json:")) {
                if (s.contains(";path:")) {
                    final String link = s.split(";", 2)[0];
                    String jsonPath = s.split(";", 2)[1].replace("path:", "");
                    if (jsonPath.contains("%")) {
                        jsonPath = jsonPath.split("%", 2)[0];
                    }
                    final String rawPlaceholder = "%json:" + link + ";path:" + jsonPath + "%";
                    final List<String> values = new ArrayList<String>();
                    values.add(rawPlaceholder);
                    values.add(link);
                    values.add(jsonPath);
                    l.add(values);
                }
            }
        }
        return l;
    }
    
    @Override
    public String getPlaceholder() {
        return "%json:<link_or_path_to_JSON_file>;path:<JSON_path>%";
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.json", new String[0]);
    }
    
    @Override
    public String[] getDescription() {
        return StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.json.desc", new String[0]), "%n%");
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/JsonPlaceholder");
        JsonPlaceholder.cachedPlaceholders = new HashMap<String, List<String>>();
        JsonPlaceholder.currentlyUpdatingPlaceholders = new ArrayList<String>();
        JsonPlaceholder.invalidWebPlaceholderLinks = new ArrayList<String>();
        JsonPlaceholder.eventsRegistered = false;
    }
}
