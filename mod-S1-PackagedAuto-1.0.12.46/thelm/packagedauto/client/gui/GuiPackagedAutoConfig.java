// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import java.util.Iterator;
import net.minecraftforge.common.config.ConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import thelm.packagedauto.config.PackagedAutoConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiPackagedAutoConfig extends GuiConfig
{
    public GuiPackagedAutoConfig(final GuiScreen parent) {
        super(parent, (List)getConfigElements(), "packagedauto", false, false, getAbridgedConfigPath(PackagedAutoConfig.config.toString()));
    }
    
    private static List<IConfigElement> getConfigElements() {
        final ArrayList<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String category : PackagedAutoConfig.config.getCategoryNames()) {
            list.add((IConfigElement)new ConfigElement(PackagedAutoConfig.config.getCategory(category)));
        }
        return list;
    }
}
