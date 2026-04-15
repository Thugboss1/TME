// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui;

import net.minecraftforge.common.config.ConfigElement;
import cofh.thermaldynamics.ThermalDynamics;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiConfigTD extends GuiConfig
{
    public static final String[] CATEGORIES_CLIENT;
    public static final String[] CATEGORIES_COMMON;
    
    public GuiConfigTD(final GuiScreen parentScreen) {
        super(parentScreen, (List)getConfigElements(parentScreen), "thermaldynamics", false, false, "Thermal Dynamics");
    }
    
    private static List<IConfigElement> getConfigElements(final GuiScreen parent) {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Client", "config.Client", (List)getClientConfigElements()));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Common", "config.Common", (List)getCommonConfigElements()));
        return list;
    }
    
    private static List<IConfigElement> getClientConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (int i = 0; i < GuiConfigTD.CATEGORIES_CLIENT.length; ++i) {
            list.add((IConfigElement)new ConfigElement(ThermalDynamics.CONFIG_CLIENT.getCategory(GuiConfigTD.CATEGORIES_CLIENT[i])));
        }
        return list;
    }
    
    private static List<IConfigElement> getCommonConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (int i = 0; i < GuiConfigTD.CATEGORIES_COMMON.length; ++i) {
            list.add((IConfigElement)new ConfigElement(ThermalDynamics.CONFIG.getCategory(GuiConfigTD.CATEGORIES_COMMON[i])));
        }
        return list;
    }
    
    static {
        CATEGORIES_CLIENT = new String[] { "Duct" };
        CATEGORIES_COMMON = new String[] { "Duct" };
    }
}
