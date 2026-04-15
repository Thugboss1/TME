// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import java.util.Iterator;
import java.util.Set;
import java.util.Properties;
import net.optifine.util.StrUtils;
import net.optifine.config.ConnectedParser;
import net.optifine.util.PropertiesOrdered;
import net.optifine.shaders.config.MacroProcessor;
import java.io.IOException;
import net.optifine.reflect.ReflectorForge;
import java.io.InputStream;
import java.util.List;
import java.util.ArrayList;
import net.optifine.reflect.Reflector;

public class ItemAliases
{
    private static int[] itemAliases;
    private static boolean updateOnResourcesReloaded;
    private static final int NO_ALIAS = Integer.MIN_VALUE;
    
    public static int getItemAliasId(final int itemId) {
        if (ItemAliases.itemAliases == null) {
            return itemId;
        }
        if (itemId < 0 || itemId >= ItemAliases.itemAliases.length) {
            return itemId;
        }
        final int aliasId = ItemAliases.itemAliases[itemId];
        if (aliasId == Integer.MIN_VALUE) {
            return itemId;
        }
        return aliasId;
    }
    
    public static void resourcesReloaded() {
        if (!ItemAliases.updateOnResourcesReloaded) {
            return;
        }
        ItemAliases.updateOnResourcesReloaded = false;
        update(Shaders.getShaderPack());
    }
    
    public static void update(final IShaderPack shaderPack) {
        reset();
        if (shaderPack == null) {
            return;
        }
        if (Reflector.Loader_getActiveModList.exists() && Config.getResourceManager() == null) {
            Config.dbg("[Shaders] Delayed loading of item mappings after resources are loaded");
            ItemAliases.updateOnResourcesReloaded = true;
            return;
        }
        final List<Integer> listItemAliases = new ArrayList<Integer>();
        final String path = "/shaders/item.properties";
        final InputStream in = shaderPack.getResourceAsStream(path);
        if (in != null) {
            loadItemAliases(in, path, listItemAliases);
        }
        loadModItemAliases(listItemAliases);
        if (listItemAliases.size() <= 0) {
            return;
        }
        ItemAliases.itemAliases = toArray(listItemAliases);
    }
    
    private static void loadModItemAliases(final List<Integer> listItemAliases) {
        final String[] modIds = ReflectorForge.getForgeModIds();
        for (int i = 0; i < modIds.length; ++i) {
            final String modId = modIds[i];
            try {
                final nf loc = new nf(modId, "shaders/item.properties");
                final InputStream in = Config.getResourceStream(loc);
                loadItemAliases(in, loc.toString(), listItemAliases);
            }
            catch (final IOException ex) {}
        }
    }
    
    private static void loadItemAliases(InputStream in, final String path, final List<Integer> listItemAliases) {
        if (in == null) {
            return;
        }
        try {
            in = MacroProcessor.process(in, path);
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            Config.dbg("[Shaders] Parsing item mappings: " + path);
            final ConnectedParser cp = new ConnectedParser("Shaders");
            final Set keys = props.keySet();
            for (final String key : keys) {
                final String val = props.getProperty(key);
                final String prefix = "item.";
                if (!key.startsWith(prefix)) {
                    Config.warn("[Shaders] Invalid item ID: " + key);
                }
                else {
                    final String aliasIdStr = StrUtils.removePrefix(key, prefix);
                    final int aliasId = Config.parseInt(aliasIdStr, -1);
                    if (aliasId < 0) {
                        Config.warn("[Shaders] Invalid item alias ID: " + aliasId);
                    }
                    else {
                        final int[] itemIds = cp.parseItems(val);
                        if (itemIds == null || itemIds.length < 1) {
                            Config.warn("[Shaders] Invalid item ID mapping: " + key + "=" + val);
                        }
                        else {
                            for (int i = 0; i < itemIds.length; ++i) {
                                final int itemId = itemIds[i];
                                addToList(listItemAliases, itemId, aliasId);
                            }
                        }
                    }
                }
            }
        }
        catch (final IOException e) {
            Config.warn("[Shaders] Error reading: " + path);
        }
    }
    
    private static void addToList(final List<Integer> list, final int index, final int val) {
        while (list.size() <= index) {
            list.add(Integer.MIN_VALUE);
        }
        list.set(index, val);
    }
    
    private static int[] toArray(final List<Integer> list) {
        final int[] arr = new int[list.size()];
        for (int i = 0; i < arr.length; ++i) {
            arr[i] = list.get(i);
        }
        return arr;
    }
    
    public static void reset() {
        ItemAliases.itemAliases = null;
    }
    
    static {
        ItemAliases.itemAliases = null;
    }
}
