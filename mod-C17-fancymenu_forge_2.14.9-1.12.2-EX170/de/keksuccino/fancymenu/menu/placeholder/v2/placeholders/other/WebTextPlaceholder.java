// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.placeholder.v2.placeholders.other;

import java.util.HashMap;
import org.apache.logging.log4j.LogManager;
import javax.annotation.Nonnull;
import java.util.Arrays;
import de.keksuccino.konkrete.localization.Locals;
import javax.annotation.Nullable;
import java.util.ArrayList;
import java.net.URL;
import de.keksuccino.konkrete.web.WebUtils;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.fancymenu.menu.placeholder.v2.DeserializedPlaceholderString;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import de.keksuccino.fancymenu.menu.fancy.helper.MenuReloadedEvent;
import net.minecraftforge.common.MinecraftForge;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.Logger;
import de.keksuccino.fancymenu.menu.placeholder.v2.Placeholder;

public class WebTextPlaceholder extends Placeholder
{
    private static final Logger LOGGER;
    protected static volatile Map<String, List<String>> cachedPlaceholders;
    protected static volatile List<String> currentlyUpdatingPlaceholders;
    protected static volatile List<String> invalidWebPlaceholderLinks;
    protected static boolean eventsRegistered;
    
    public WebTextPlaceholder() {
        super("webtext");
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
            WebTextPlaceholder.LOGGER.info("V2 WebTextPlaceholder cache successfully cleared!");
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
    
    @Override
    public String getReplacementFor(final DeserializedPlaceholderString dps) {
        String link = dps.values.get("link");
        if (link != null) {
            link = StringUtils.convertFormatCodes(link, "§", "&");
            if (!isInvalidWebPlaceholderLink(link)) {
                final List<String> lines = getCachedWebPlaceholder(dps.originalString);
                if (lines == null) {
                    if (!isWebPlaceholderUpdating(dps.originalString)) {
                        cacheWebPlaceholder(dps.originalString, link);
                    }
                    return "";
                }
                if (!lines.isEmpty()) {
                    return lines.get(0);
                }
            }
        }
        return null;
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
    
    @Nullable
    @Override
    public List<String> getValueNames() {
        final List<String> l = new ArrayList<String>();
        l.add("link");
        return l;
    }
    
    @Override
    public String getDisplayName() {
        return Locals.localize("fancymenu.helper.placeholder.webtext", new String[0]);
    }
    
    @Override
    public List<String> getDescription() {
        return Arrays.asList(StringUtils.splitLines(Locals.localize("fancymenu.helper.placeholder.webtext.desc", new String[0]), "%n%"));
    }
    
    @Override
    public String getCategory() {
        return Locals.localize("fancymenu.helper.ui.dynamicvariabletextfield.categories.other", new String[0]);
    }
    
    @Nonnull
    @Override
    public DeserializedPlaceholderString getDefaultPlaceholderString() {
        final DeserializedPlaceholderString dps = new DeserializedPlaceholderString();
        dps.placeholder = this.getIdentifier();
        dps.values.put("link", "http://somewebsite.com/textfile.txt");
        return dps;
    }
    
    static {
        LOGGER = LogManager.getLogger();
        WebTextPlaceholder.cachedPlaceholders = new HashMap<String, List<String>>();
        WebTextPlaceholder.currentlyUpdatingPlaceholders = new ArrayList<String>();
        WebTextPlaceholder.invalidWebPlaceholderLinks = new ArrayList<String>();
        WebTextPlaceholder.eventsRegistered = false;
    }
}
