// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.world;

import de.keksuccino.fancymenu.FancyMenu;
import java.util.List;
import de.keksuccino.konkrete.properties.PropertiesSet;
import de.keksuccino.konkrete.properties.PropertiesSection;
import de.keksuccino.konkrete.properties.PropertiesSerializer;
import java.io.File;

public class LastWorldHandler
{
    public static final File LAST_WORLD_SAVE_FILE;
    protected static boolean isServer;
    protected static String lastWorld;
    
    public static void init() {
        readFile();
    }
    
    public static void setLastWorld(String world, final boolean isServer) {
        if (world == null) {
            world = "";
        }
        LastWorldHandler.lastWorld = world;
        LastWorldHandler.isServer = isServer;
        writeFile();
    }
    
    public static String getLastWorld() {
        return LastWorldHandler.lastWorld;
    }
    
    public static boolean isLastWorldServer() {
        return LastWorldHandler.isServer;
    }
    
    protected static void readFile() {
        try {
            if (!LastWorldHandler.LAST_WORLD_SAVE_FILE.isFile()) {
                writeFile();
            }
            final PropertiesSet set = PropertiesSerializer.getProperties(LastWorldHandler.LAST_WORLD_SAVE_FILE.getPath());
            if (set != null) {
                final List<PropertiesSection> secs = set.getPropertiesOfType("last_world");
                if (!secs.isEmpty()) {
                    final PropertiesSection sec = secs.get(0);
                    final String isServerString = sec.getEntryValue("is_server");
                    if (isServerString != null && isServerString.equals("true")) {
                        LastWorldHandler.isServer = true;
                    }
                    final String worldString = sec.getEntryValue("world");
                    if (worldString != null) {
                        LastWorldHandler.lastWorld = worldString;
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    protected static void writeFile() {
        try {
            if (!LastWorldHandler.LAST_WORLD_SAVE_FILE.isFile()) {
                LastWorldHandler.LAST_WORLD_SAVE_FILE.createNewFile();
            }
            final PropertiesSet set = new PropertiesSet("last_world");
            final PropertiesSection sec = new PropertiesSection("last_world");
            sec.addEntry("is_server", "" + LastWorldHandler.isServer);
            sec.addEntry("world", LastWorldHandler.lastWorld);
            set.addProperties(sec);
            PropertiesSerializer.writeProperties(set, LastWorldHandler.LAST_WORLD_SAVE_FILE.getPath());
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
    }
    
    static {
        LAST_WORLD_SAVE_FILE = new File(FancyMenu.INSTANCE_DATA_DIR.getPath() + "/last_world.fmdata");
        LastWorldHandler.isServer = false;
        LastWorldHandler.lastWorld = "";
    }
}
