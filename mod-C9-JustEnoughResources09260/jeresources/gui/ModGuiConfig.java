// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.gui;

import java.util.List;
import jeresources.config.ConfigHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class ModGuiConfig extends GuiConfig
{
    public ModGuiConfig(final GuiScreen guiScreen) {
        super(guiScreen, (List)ConfigHandler.getConfigElements(), "jeresources", false, false, GuiConfig.getAbridgedConfigPath(ConfigHandler.config.toString()));
    }
}
