// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.config;

import java.util.Iterator;
import net.minecraftforge.common.config.ConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class ModConfigGui extends GuiConfig
{
    public ModConfigGui(final GuiScreen parentScreen) {
        super(parentScreen, (List)getConfigElements(), "moreoverlays", false, false, I18n.func_74838_a("gui.config.moreoverlays.tile"));
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> elements = new ArrayList<IConfigElement>();
        for (final String category : ConfigHandler.categories) {
            elements.add((IConfigElement)new ConfigElement(ConfigHandler.config.getCategory(category).setLanguageKey("config.moreoverlays.category." + category)));
        }
        return elements;
    }
}
