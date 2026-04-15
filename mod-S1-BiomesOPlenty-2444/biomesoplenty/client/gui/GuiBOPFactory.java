// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.client.gui;

import biomesoplenty.common.util.entity.PlayerUtil;
import biomesoplenty.common.remote.TrailManager;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import net.minecraft.util.text.translation.I18n;
import biomesoplenty.common.config.MiscConfigurationHandler;
import net.minecraftforge.common.config.ConfigElement;
import biomesoplenty.common.config.GameplayConfigurationHandler;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraftforge.fml.client.config.GuiConfig;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.DefaultGuiFactory;

public class GuiBOPFactory extends DefaultGuiFactory
{
    public GuiBOPFactory() {
        super("biomesoplenty", "Biomes O' Plenty");
    }
    
    public GuiScreen createConfigGui(final GuiScreen parentScreen) {
        return (GuiScreen)new GuiConfig(parentScreen, (List)getConfigElements(), this.modid, false, false, this.title);
    }
    
    private static List<IConfigElement> getConfigElements() {
        final List<IConfigElement> list = new ArrayList<IConfigElement>();
        final List<IConfigElement> convenience_settings = new ConfigElement(GameplayConfigurationHandler.config.getCategory("Convenience Settings")).getChildElements();
        final List<IConfigElement> gui_settings = new ConfigElement(MiscConfigurationHandler.config.getCategory("GUI Settings")).getChildElements();
        final List<IConfigElement> texture_settings = new ConfigElement(MiscConfigurationHandler.config.getCategory("Visual Settings")).getChildElements();
        final List<IConfigElement> trail_settings = new ConfigElement(MiscConfigurationHandler.config.getCategory("Trail Settings")).getChildElements();
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(I18n.func_74838_a("config.category.convenienceSettings.title"), "config.category.convenienceSettings", (List)convenience_settings));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(I18n.func_74838_a("config.category.guiSettings.title"), "config.category.guiSettings", (List)gui_settings));
        list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(I18n.func_74838_a("config.category.textureSettings.title"), "config.category.textureSettings", (List)texture_settings));
        if (TrailManager.trailsMap.containsKey(PlayerUtil.getClientPlayerUUID())) {
            list.add((IConfigElement)new DummyConfigElement.DummyCategoryElement(I18n.func_74838_a("config.category.trailSettings.title"), "config.category.trailSettings", (List)trail_settings));
        }
        return list;
    }
}
