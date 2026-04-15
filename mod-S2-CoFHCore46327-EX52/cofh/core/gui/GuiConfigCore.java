// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui;

import net.minecraftforge.common.config.ConfigElement;
import cofh.CoFHCore;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiConfigCore extends GuiConfig
{
    public static final String[] CATEGORIES_CLIENT;
    public static final String[] CATEGORIES_CORE;
    public static final String[] CATEGORIES_LOOT;
    
    public GuiConfigCore(final GuiScreen parentScreen) {
        super(parentScreen, (List)getConfigElements(parentScreen), "cofhcore", false, false, "CoFH Core");
    }
    
    private static List<IConfigElement> getConfigElements(final GuiScreen parent) {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Client", "config.client", (List)getClientConfigElements()));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Core", "config.core", (List)getCoreModuleConfigElements()));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Loot", "config.loot", (List)getLootModuleConfigElements()));
        return list;
    }
    
    private static List<IConfigElement> getClientConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String category : GuiConfigCore.CATEGORIES_CLIENT) {
            list.add((IConfigElement)new ConfigElement(CoFHCore.CONFIG_CLIENT.getCategory(category)));
        }
        return list;
    }
    
    private static List<IConfigElement> getCoreModuleConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String category : GuiConfigCore.CATEGORIES_CORE) {
            list.add((IConfigElement)new ConfigElement(CoFHCore.CONFIG_CORE.getCategory(category)));
        }
        return list;
    }
    
    private static List<IConfigElement> getLootModuleConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String category : GuiConfigCore.CATEGORIES_LOOT) {
            list.add((IConfigElement)new ConfigElement(CoFHCore.CONFIG_LOOT.getCategory(category)));
        }
        return list;
    }
    
    static {
        CATEGORIES_CLIENT = new String[] { "General", "Global", "Interface", "Security", "Tab" };
        CATEGORIES_CORE = new String[0];
        CATEGORIES_LOOT = new String[] { "General", "Heads" };
    }
}
