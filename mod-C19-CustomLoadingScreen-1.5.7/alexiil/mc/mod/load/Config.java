// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load;

import net.minecraftforge.common.config.ConfigCategory;
import java.util.Iterator;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.ConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class Config extends GuiConfig
{
    public Config(final GuiScreen screen) {
        super(screen, (List)getConfigElements(), "customloadingscreen", false, false, "CustomLoadingScreen");
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> elements = new ArrayList<IConfigElement>();
        final Configuration cfg = CustomLoadingScreen.CONFIG;
        for (final String name : cfg.getCategoryNames()) {
            final ConfigCategory cat = cfg.getCategory(name);
            if (!cat.isChild()) {
                elements.add((IConfigElement)new ConfigElement(cfg.getCategory(name)));
            }
        }
        return elements;
    }
}
