// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.guicreator;

import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.client.gui.GuiScreen;
import java.util.Iterator;
import java.io.File;
import de.keksuccino.konkrete.file.FileUtils;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.properties.PropertiesSection;
import java.util.Map;

public class CustomGuiLoader
{
    private static Map<String, PropertiesSection> screens;
    
    public static void loadCustomGuis() {
        CustomGuiLoader.screens.clear();
        for (final String s : FileUtils.getFiles(FancyMenu.getCustomGuiPath().getPath())) {
            final File f = new File(s);
            String identifier = null;
            String title = null;
            boolean allowesc = false;
            for (final String s2 : FileUtils.getFileLines(f)) {
                if (s2.contains("=")) {
                    final String variable = s2.replace(" ", "").split("[=]", 2)[0].toLowerCase();
                    String value = "";
                    final String rawvalue = s2.split("[=]", 2)[1];
                    for (int i = 0; i < rawvalue.length(); ++i) {
                        if (rawvalue.charAt(i) != " ".charAt(0)) {
                            value = rawvalue.substring(i);
                            break;
                        }
                    }
                    if (variable.equals("identifier")) {
                        identifier = value;
                    }
                    if (variable.equals("title")) {
                        title = value;
                    }
                    if (!variable.equals("allowesc") || !value.equalsIgnoreCase("true")) {
                        continue;
                    }
                    allowesc = true;
                }
            }
            if (identifier != null) {
                final PropertiesSection sec = new PropertiesSection("customgui");
                sec.addEntry("identifier", identifier);
                sec.addEntry("title", title);
                sec.addEntry("allowesc", "" + allowesc);
                CustomGuiLoader.screens.put(identifier, sec);
            }
        }
    }
    
    public static boolean guiExists(final String identifier) {
        return CustomGuiLoader.screens.containsKey(identifier);
    }
    
    public static CustomGuiBase getGui(final String identifier, @Nullable final GuiScreen parent, @Nullable final GuiScreen overrides) {
        if (guiExists(identifier)) {
            final PropertiesSection sec = CustomGuiLoader.screens.get(identifier);
            boolean esc = true;
            if (sec.getEntryValue("allowesc").equalsIgnoreCase("false")) {
                esc = false;
            }
            return new CustomGuiBase(sec.getEntryValue("title"), identifier, esc, parent, overrides);
        }
        return null;
    }
    
    public static CustomGuiBase getGui(final String identifier, @Nullable final GuiScreen parent, @Nullable final GuiScreen overrides, final Consumer<CustomGuiBase> onClose) {
        if (guiExists(identifier)) {
            final PropertiesSection sec = CustomGuiLoader.screens.get(identifier);
            boolean esc = true;
            if (sec.getEntryValue("allowesc").equalsIgnoreCase("false")) {
                esc = false;
            }
            return new CustomGuiBase(sec.getEntryValue("title"), identifier, esc, parent, overrides) {
                public void func_146281_b() {
                    onClose.accept(this);
                }
            };
        }
        return null;
    }
    
    public static List<String> getCustomGuis() {
        final List<String> l = new ArrayList<String>();
        l.addAll(CustomGuiLoader.screens.keySet());
        return l;
    }
    
    static {
        CustomGuiLoader.screens = new HashMap<String, PropertiesSection>();
    }
}
