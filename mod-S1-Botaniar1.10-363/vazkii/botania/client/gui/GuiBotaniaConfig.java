// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.gui;

import net.minecraftforge.common.config.ConfigElement;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiBotaniaConfig extends GuiConfig
{
    public GuiBotaniaConfig(final GuiScreen parentScreen) {
        super(parentScreen, new ConfigElement(ConfigHandler.config.getCategory("general")).getChildElements(), "botania", false, false, GuiConfig.getAbridgedConfigPath(ConfigHandler.config.toString()));
    }
}
