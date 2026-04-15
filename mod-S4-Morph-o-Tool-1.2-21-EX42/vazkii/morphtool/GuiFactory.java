// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.morphtool;

import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraft.client.gui.GuiScreen;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;

public class GuiFactory implements IModGuiFactory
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
        return (GuiScreen)new ConfigGui(parentScreen);
    }
    
    public static class ConfigGui extends GuiConfig
    {
        public ConfigGui(final GuiScreen parentScreen) {
            super(parentScreen, new ConfigElement(ConfigHandler.config.getCategory("general")).getChildElements(), "morphtool", false, false, GuiConfig.getAbridgedConfigPath(ConfigHandler.config.toString()));
        }
    }
}
