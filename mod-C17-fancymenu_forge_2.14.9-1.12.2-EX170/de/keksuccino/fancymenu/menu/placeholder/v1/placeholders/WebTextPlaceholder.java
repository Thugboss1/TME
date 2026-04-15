// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v1.placeholders;

import java.util.ArrayList;
import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.localization.Locals;
import java.net.URL;
import de.keksuccino.konkrete.web.WebUtils;
import java.util.Iterator;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.api.placeholder.PlaceholderTextContainer;

public class WebTextPlaceholder extends PlaceholderTextContainer
{
    private static final Logger LOGGER;
    protected static volatile Map<String, List<String>> cachedPlaceholders;
    protected static volatile List<String> currentlyUpdatingPlaceholders;
    protected static volatile List<String> invalidWebPlaceholderLinks;
    protected static boolean eventsRegistered;
    
    public WebTextPlaceholder() {
        super("fancymenu_placeholder_web_text");
        if (!WebTextPlaceholder.eventsRegistered) {
            MinecraftForge.EVENT_BUS.register((Object)WebTextPlaceholder.class);
            WebTextPlaceholder.eventsRegistered = true;
        }
    }
    
    @SubscribeEvent
    public static void onReload(final MenuReloadedEvent e) {
        try {
            WebTextPlaceholder.cachedPlaceholders.clear();
            WebTextPlaceholder.invalidWebPlaceholderLinks.clear();
            WebTextPlaceholder.LOGGER.info("WebTextPlaceholder cache successfully cleared!");
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public String replacePlaceholders(final String rawIn) {
        String s = rawIn;
        final List<String> l = PlaceholderTextContainer.getPlaceholdersWithValue(s, "%webtext:");
        for (final String s2 : l) {
            if (s2.contains(":")) {
                final String blank = PlaceholderTextContainer.getPlaceholderWithoutPercentPrefixSuffix(s2);
                final String link = blank.split("[:]", 2)[1];
                if (isInvalidWebPlaceholderLink(link)) {
                    continue;
                }
                final List<String> lines = getCachedWebPlaceholder(s2);
                if (lines != null) {
                    if (lines.isEmpty()) {
                        continue;
                    }
                    s = s.replace(s2, lines.get(0));
                }
                else {
                    if (!isWebPlaceholderUpdating(s2)) {
                        cacheWebPlaceholder(s2, link);
                    }
                    s = s.replace(s2, "");
                }
            }
        }
        return s;
    }
    
    protected static boolean isInvalidWebPlaceholderLink(final String link) {
        try {
            return WebTextPlaceholder.invalidWebPlaceholderLinks.contains(link);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return true;
        }
    }
    
    protected static List<String> getCachedWebPlaceholder(final String placeholder) {
        try {
            return WebTextPlaceholder.cachedPlaceholders.get(placeholder);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    protected static boolean isWebPlaceholderUpdating(final String placeholder) {
        try {
            return WebTextPlaceholder.currentlyUpdatingPlaceholders.contains(placeholder);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return true;
        }
    }
    
    protected static void cacheWebPlaceholder(final String placeholder, final String link) {
        try {
            if (!WebTextPlaceholder.currentlyUpdatingPlaceholders.contains(placeholder)) {
                WebTextPlaceholder.currentlyUpdatingPlaceholders.add(placeholder);
                new Thread(() -> {
                    try {
                        if (WebUtils.isValidUrl(link)) {
                            WebTextPlaceholder.cachedPlaceholders.put(placeholder, WebUtils.getPlainTextContentOfPage(new URL(link)));
                        }
                        else {
                            WebTextPlaceholder.invalidWebPlaceholderLinks.add(link);
                        }
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                    try {
                        WebTextPlaceholder.currentlyUpdatingPlaceholders.remove(placeholder);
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
    
    @Override
    public String getPlaceholder() {
        return "%webtext:<link_to_text>%";
    }
    
    @Override
    public String getCategory() {
        return null;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.webtext", new String[0]);
    }
    
    @Override
    public String[] getDescription() {
        return StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.webtext.desc", new String[0]), "%n%");
    }
    
    static {
        LOGGER = LogManager.getLogger("fancymenu/WebTextPlaceholder");
        WebTextPlaceholder.cachedPlaceholders = new HashMap<String, List<String>>();
        WebTextPlaceholder.currentlyUpdatingPlaceholders = new ArrayList<String>();
        WebTextPlaceholder.invalidWebPlaceholderLinks = new ArrayList<String>();
        WebTextPlaceholder.eventsRegistered = false;
    }
}
