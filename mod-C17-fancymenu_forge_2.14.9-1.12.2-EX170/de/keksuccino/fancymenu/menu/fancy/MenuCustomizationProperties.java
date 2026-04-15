// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy;

import java.util.Iterator;
import net.minecraftforge.fml.common.Loader;
import de.keksuccino.konkrete.Konkrete;
import de.keksuccino.konkrete.math.MathUtils;
import de.keksuccino.konkrete.input.StringUtils;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import java.util.ArrayList;
import java.io.File;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.properties.PropertiesSet;
import java.util.List;

public class MenuCustomizationProperties
{
    private static List<PropertiesSet> properties;
    private static List<PropertiesSet> disabled;
    
    public static void loadProperties() {
        final File f = FancyMenu.getCustomizationPath();
        MenuCustomizationProperties.properties = parsePropertiesFromDir(f);
        final File f2 = new File(FancyMenu.getCustomizationPath().getPath() + "/.disabled");
        MenuCustomizationProperties.disabled = parsePropertiesFromDir(f2);
    }
    
    public static List<PropertiesSet> parsePropertiesFromDir(final File dir) {
        final List<PropertiesSet> props = new ArrayList<PropertiesSet>();
        if (!dir.exists()) {
            dir.mkdirs();
        }
        for (final File f2 : dir.listFiles()) {
            if (f2.getPath().toLowerCase().endsWith(".txt")) {
                final PropertiesSet s = PropertiesSerializer.getProperties(f2.getAbsolutePath().replace("\\", "/"));
                if (s != null && s.getPropertiesType().equalsIgnoreCase("menu")) {
                    List<PropertiesSection> l = s.getPropertiesOfType("customization-meta");
                    if (l.isEmpty()) {
                        l = s.getPropertiesOfType("type-meta");
                    }
                    if (!l.isEmpty()) {
                        final String s2 = l.get(0).getEntryValue("identifier");
                        final String s3 = l.get(0).getEntryValue("requiredmods");
                        final String s4 = l.get(0).getEntryValue("minimumfmversion");
                        final String s5 = l.get(0).getEntryValue("maximumfmversion");
                        final String s6 = l.get(0).getEntryValue("minimummcversion");
                        final String s7 = l.get(0).getEntryValue("maximummcversion");
                        if (s2 != null) {
                            if (isVersionCompatible(s4, s5, "2.14.9")) {
                                if (isVersionCompatible(s6, s7, "1.12.2")) {
                                    if (allRequiredModsLoaded(s3)) {
                                        l.get(0).removeEntry("identifier");
                                        l.get(0).addEntry("identifier", MenuCustomization.getValidMenuIdentifierFor(s2));
                                        l.get(0).addEntry("path", f2.getPath());
                                        props.add(s);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return props;
    }
    
    private static String fillUpToLength(final String s, final String fillWith, final int length) {
        String out = s;
        for (int add = length - s.length(), i = 1; i <= add; ++i) {
            out += fillWith;
        }
        return out;
    }
    
    private static boolean isVersionCompatible(final String minimum, final String maximum, final String version) {
        if (version == null) {
            return true;
        }
        final String versionRaw = fillUpToLength(StringUtils.replaceAllExceptOf(version, "", new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" }), "0", 9);
        if (MathUtils.isInteger(versionRaw)) {
            final int ver = Integer.parseInt(versionRaw);
            if (minimum != null) {
                final String minShort = StringUtils.replaceAllExceptOf(minimum, "", new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" });
                if (minShort.length() > 0 && MathUtils.isInteger(minShort)) {
                    final String minRaw = fillUpToLength(minShort, "0", 9);
                    final int min = Integer.parseInt(minRaw);
                    if (ver < min) {
                        return false;
                    }
                }
            }
            if (maximum != null) {
                final String maxShort = StringUtils.replaceAllExceptOf(maximum, "", new String[] { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" });
                if (maxShort.length() > 0 && MathUtils.isInteger(maxShort)) {
                    final String maxRaw = fillUpToLength(maxShort, "0", 9);
                    final int max = Integer.parseInt(maxRaw);
                    if (ver > max) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    private static boolean allRequiredModsLoaded(final String requiredMods) {
        if (requiredMods == null || requiredMods.replace(" ", "").length() == 0) {
            return true;
        }
        final List<String> mods = new ArrayList<String>();
        if (requiredMods.contains(",")) {
            for (final String s : requiredMods.replace(" ", "").split("[,]")) {
                if (s.length() > 0) {
                    mods.add(s);
                }
            }
        }
        else {
            mods.add(requiredMods.replace(" ", ""));
        }
        for (final String s2 : mods) {
            if (s2.equals("optifine")) {
                if (!Konkrete.isOptifineLoaded) {
                    return false;
                }
                continue;
            }
            else {
                if (!Loader.isModLoaded(s2)) {
                    return false;
                }
                continue;
            }
        }
        return true;
    }
    
    public static List<PropertiesSet> getProperties() {
        return MenuCustomizationProperties.properties;
    }
    
    public static List<PropertiesSet> getDisabledProperties() {
        return MenuCustomizationProperties.disabled;
    }
    
    public static List<PropertiesSet> getPropertiesWithIdentifier(final String identifier) {
        final List<PropertiesSet> l = new ArrayList<PropertiesSet>();
        for (final PropertiesSet s : getProperties()) {
            List<PropertiesSection> l2 = s.getPropertiesOfType("customization-meta");
            if (l2.isEmpty()) {
                l2 = s.getPropertiesOfType("type-meta");
            }
            if (l2.isEmpty()) {
                continue;
            }
            final String s2 = l2.get(0).getEntryValue("identifier");
            if (s2 == null) {
                continue;
            }
            if (s2.equalsIgnoreCase(identifier)) {
                l.add(s);
            }
            else {
                if (!s2.equals("%fancymenu:universal_layout%")) {
                    continue;
                }
                final String whitelistRaw = l2.get(0).getEntryValue("universal_layout_whitelist");
                final String blacklistRaw = l2.get(0).getEntryValue("universal_layout_blacklist");
                final List<String> whitelist = new ArrayList<String>();
                final List<String> blacklist = new ArrayList<String>();
                if (whitelistRaw != null && whitelistRaw.contains(";")) {
                    for (final String s3 : whitelistRaw.split("[;]")) {
                        if (s3.length() > 0) {
                            whitelist.add(MenuCustomization.getValidMenuIdentifierFor(s3));
                        }
                    }
                }
                if (blacklistRaw != null && blacklistRaw.contains(";")) {
                    for (final String s3 : blacklistRaw.split("[;]")) {
                        if (s3.length() > 0) {
                            blacklist.add(MenuCustomization.getValidMenuIdentifierFor(s3));
                        }
                    }
                }
                if (!whitelist.isEmpty() || !blacklist.isEmpty()) {
                    if (!whitelist.isEmpty() && whitelist.contains(identifier)) {
                        l.add(s);
                    }
                    else {
                        if (blacklist.isEmpty() || blacklist.contains(identifier)) {
                            continue;
                        }
                        l.add(s);
                    }
                }
                else {
                    l.add(s);
                }
            }
        }
        return l;
    }
    
    public static List<PropertiesSet> getDisabledPropertiesWithIdentifier(final String identifier) {
        final List<PropertiesSet> l = new ArrayList<PropertiesSet>();
        for (final PropertiesSet s : getDisabledProperties()) {
            List<PropertiesSection> l2 = s.getPropertiesOfType("customization-meta");
            if (l2.isEmpty()) {
                l2 = s.getPropertiesOfType("type-meta");
            }
            if (l2.isEmpty()) {
                continue;
            }
            final String s2 = l2.get(0).getEntryValue("identifier");
            if (!s2.equalsIgnoreCase(identifier)) {
                continue;
            }
            l.add(s);
        }
        return l;
    }
    
    public static List<LayoutProperties> getAsLayoutProperties(final List<PropertiesSet> propsList) {
        final List<LayoutProperties> l = new ArrayList<LayoutProperties>();
        propsList.forEach(props -> l.add(new LayoutProperties(props)));
        return l;
    }
    
    static {
        MenuCustomizationProperties.properties = new ArrayList<PropertiesSet>();
        MenuCustomizationProperties.disabled = new ArrayList<PropertiesSet>();
    }
    
    public static class LayoutProperties
    {
        public PropertiesSet properties;
        public String menuIdentifier;
        public String path;
        
        public LayoutProperties(final PropertiesSet props) {
            final List<PropertiesSection> l = props.getPropertiesOfType("customization-meta");
            if (!l.isEmpty()) {
                final PropertiesSection meta = l.get(0);
                this.path = meta.getEntryValue("path");
                this.menuIdentifier = meta.getEntryValue("identifier");
            }
        }
    }
}
