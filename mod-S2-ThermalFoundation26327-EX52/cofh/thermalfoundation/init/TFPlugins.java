// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.init;

import java.util.Iterator;
import cofh.thermalfoundation.plugins.PluginTConstruct;
import cofh.core.util.core.IInitializer;
import java.util.ArrayList;

public class TFPlugins
{
    private static ArrayList<IInitializer> initList;
    private static PluginTConstruct pluginTConstruct;
    
    private TFPlugins() {
    }
    
    public static void preInit() {
        TFPlugins.pluginTConstruct = new PluginTConstruct();
        TFPlugins.initList.add((IInitializer)TFPlugins.pluginTConstruct);
        for (final IInitializer init : TFPlugins.initList) {
            init.preInit();
        }
    }
    
    public static void initialize() {
        for (final IInitializer init : TFPlugins.initList) {
            init.initialize();
        }
    }
    
    static {
        TFPlugins.initList = new ArrayList<IInitializer>();
    }
}
