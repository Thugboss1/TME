// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.client.gui;

import java.util.Iterator;
import net.minecraftforge.common.config.ConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import thelm.packageddraconic.config.PackagedDraconicConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiPackagedDraconicConfig extends GuiConfig
{
    public GuiPackagedDraconicConfig(final GuiScreen parent) {
        super(parent, (List)getConfigElements(), "packagedDraconic", false, false, getAbridgedConfigPath(PackagedDraconicConfig.config.toString()));
    }
    
    private static List<IConfigElement> getConfigElements() {
        final ArrayList<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String category : PackagedDraconicConfig.config.getCategoryNames()) {
            list.add((IConfigElement)new ConfigElement(PackagedDraconicConfig.config.getCategory(category)));
        }
        return list;
    }
}
