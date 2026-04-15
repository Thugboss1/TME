// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui.config;

import net.minecraftforge.common.config.ConfigCategory;
import java.util.Iterator;
import net.minecraftforge.common.config.ConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import appeng.core.AEConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class AEConfigGui extends GuiConfig
{
    public AEConfigGui(final GuiScreen parent) {
        super(parent, (List)getConfigElements(), "appliedenergistics2", false, false, GuiConfig.getAbridgedConfigPath(AEConfig.instance().getFilePath()));
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        for (final String cat : AEConfig.instance().getCategoryNames()) {
            if (cat.equals("versionchecker")) {
                continue;
            }
            if (cat.equals("settings")) {
                continue;
            }
            final ConfigCategory cc = AEConfig.instance().getCategory(cat);
            if (cc.isChild()) {
                continue;
            }
            final ConfigElement ce = new ConfigElement(cc);
            list.add((IConfigElement)ce);
        }
        return list;
    }
}
