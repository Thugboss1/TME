// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.gui;

import net.minecraftforge.common.config.ConfigElement;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiConfigTE extends GuiConfig
{
    public static final String[] CATEGORIES_CLIENT;
    public static final String[] CATEGORIES_COMMON;
    
    public GuiConfigTE(final GuiScreen parentScreen) {
        super(parentScreen, (List)getConfigElements(parentScreen), "thermalexpansion", false, true, "Thermal Expansion");
    }
    
    private static List<IConfigElement> getConfigElements(final GuiScreen parent) {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Client", "config.client", (List)getClientConfigElements()));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Common", "config.common", (List)getCommonConfigElements()));
        return list;
    }
    
    private static List<IConfigElement> getClientConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String category : GuiConfigTE.CATEGORIES_CLIENT) {
            list.add((IConfigElement)new ConfigElement(ThermalExpansion.CONFIG_CLIENT.getCategory(category)));
        }
        return list;
    }
    
    private static List<IConfigElement> getCommonConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String category : GuiConfigTE.CATEGORIES_COMMON) {
            list.add((IConfigElement)new ConfigElement(ThermalExpansion.CONFIG.getCategory(category)));
        }
        return list;
    }
    
    static {
        CATEGORIES_CLIENT = new String[0];
        CATEGORIES_COMMON = new String[0];
    }
}
