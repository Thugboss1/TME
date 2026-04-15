// 
// Decompiled by Procyon v0.6.0
// 

package cofh.redstonearsenal.gui;

import net.minecraftforge.common.config.ConfigElement;
import cofh.redstonearsenal.RedstoneArsenal;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiConfigRA extends GuiConfig
{
    public static final String[] CATEGORIES;
    
    public GuiConfigRA(final GuiScreen parentScreen) {
        super(parentScreen, (List)getConfigElements(parentScreen), "redstonearsenal", false, false, "Redstone Arsenal");
    }
    
    private static List<IConfigElement> getConfigElements(final GuiScreen parent) {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String element : GuiConfigRA.CATEGORIES) {
            list.add((IConfigElement)new ConfigElement(RedstoneArsenal.CONFIG.getCategory(element)));
        }
        return list;
    }
    
    static {
        CATEGORIES = new String[] { "Equipment", "Storage" };
    }
}
