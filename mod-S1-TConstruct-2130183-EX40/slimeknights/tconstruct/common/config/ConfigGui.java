// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.common.config;

import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;
import net.minecraftforge.common.config.ConfigElement;
import com.google.common.collect.Lists;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import slimeknights.tconstruct.library.Util;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class ConfigGui extends GuiConfig
{
    public ConfigGui(final GuiScreen parentScreen) {
        super(parentScreen, (List)getConfigElements(), "tconstruct", false, false, Util.prefix("configgui.title"));
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = Lists.newArrayList();
        list.add((IConfigElement)new ConfigElement(Config.Modules));
        list.add((IConfigElement)new ConfigElement(Config.Gameplay));
        list.add((IConfigElement)new ConfigElement(Config.Worldgen));
        list.add((IConfigElement)new ConfigElement(Config.ClientSide));
        return list;
    }
    
    public static class ConfigGuiFactory implements IModGuiFactory
    {
        public void initialize(final Minecraft minecraftInstance) {
        }
        
        public boolean hasConfigGui() {
            return true;
        }
        
        public GuiScreen createConfigGui(final GuiScreen parentScreen) {
            return (GuiScreen)new ConfigGui(parentScreen);
        }
        
        public Set<IModGuiFactory.RuntimeOptionCategoryElement> runtimeGuiCategories() {
            return null;
        }
    }
}
