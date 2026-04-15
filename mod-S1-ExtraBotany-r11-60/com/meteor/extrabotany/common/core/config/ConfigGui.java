// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.config;

import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraft.client.gui.GuiScreen;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;

public class ConfigGui implements IModGuiFactory
{
    public void initialize(final Minecraft minecraftInstance) {
    }
    
    public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return null;
    }
    
    public boolean hasConfigGui() {
        return true;
    }
    
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        return (GuiScreen)new GuiConfig(parentScreen, new ConfigElement(ConfigHandler.CONFIG.getCategory("general")).getChildElements(), "extrabotany", false, false, "extrabotany", GuiConfig.getAbridgedConfigPath(ConfigHandler.CONFIG.toString()));
    }
}
