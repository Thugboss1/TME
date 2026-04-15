// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.variables;

import java.util.HashMap;
import java.util.Iterator;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSet;
import javax.annotation.Nullable;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import de.keksuccino.fancymenu.FancyMenu;
import java.util.Map;
import java.io.File;

public class VariableHandler
{
    protected static final File VARIABLES_FILE;
    protected static Map<String, String> variables;
    
    public static void init() {
        readFromFile();
        final String variablesToResetOnLaunch = ((String)FancyMenu.config.getOrDefault("variables_to_reset_on_launch", (Object)"")).replace(" ", "");
        if (variablesToResetOnLaunch.contains(",")) {
            for (final String s : variablesToResetOnLaunch.split(",")) {
                if (s.length() > 0) {
                    removeVariable(s);
                }
            }
        }
    }
    
    public static List<String> getVariableNames() {
        final List<String> l = new ArrayList<String>();
        l.addAll(VariableHandler.variables.keySet());
        return l;
    }
    
    @Nullable
    public static String getVariable(final String name) {
        return VariableHandler.variables.get(name);
    }
    
    public static void setVariable(final String name, final String value) {
        VariableHandler.variables.put(name, value);
        writeToFile();
    }
    
    public static void removeVariable(final String name) {
        VariableHandler.variables.remove(name);
        writeToFile();
    }
    
    public static void clearVariables() {
        VariableHandler.variables.clear();
        writeToFile();
    }
    
    protected static void writeToFile() {
        try {
            if (!VariableHandler.VARIABLES_FILE.exists()) {
                VariableHandler.VARIABLES_FILE.createNewFile();
            }
            final PropertiesSet set = new PropertiesSet("cached_variables");
            final PropertiesSection sec = new PropertiesSection("variables");
            for (final Map.Entry<String, String> m : VariableHandler.variables.entrySet()) {
                sec.addEntry((String)m.getKey(), (String)m.getValue());
            }
            set.addProperties(sec);
            PropertiesSerializer.writeProperties(set, VariableHandler.VARIABLES_FILE.getPath());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected static void readFromFile() {
        try {
            if (!VariableHandler.VARIABLES_FILE.exists()) {
                writeToFile();
            }
            VariableHandler.variables.clear();
            final PropertiesSet set = PropertiesSerializer.getProperties(VariableHandler.VARIABLES_FILE.getPath());
            if (set != null) {
                final List<PropertiesSection> secs = set.getPropertiesOfType("variables");
                if (!secs.isEmpty()) {
                    final PropertiesSection sec = secs.get(0);
                    for (final Map.Entry<String, String> m : sec.getEntries().entrySet()) {
                        VariableHandler.variables.put(m.getKey(), m.getValue());
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        VARIABLES_FILE = new File(FancyMenu.MOD_DIR.getPath() + "/user_variables.db");
        VariableHandler.variables = new HashMap<String, String>();
    }
}
