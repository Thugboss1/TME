// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.client.gui;

import java.util.Iterator;
import net.minecraftforge.common.config.Configuration;
import net.minecraftforge.common.config.ConfigCategory;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Property;
import pl.asie.foamfix.shared.FoamFixShared;
import java.util.Collection;
import net.minecraftforge.fml.client.config.DummyConfigElement;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.client.config.GuiConfig;
import java.util.Set;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.client.IModGuiFactory;

public class FoamFixGuiFactory implements IModGuiFactory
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
    
    public static class ConfigGui extends GuiConfig
    {
        public ConfigGui(final GuiScreen parentScreen) {
            super(parentScreen, (List)getConfigElements(), "foamfix", "FoamFix", false, false, I18n.func_135052_a("FoamFix Configuration", new Object[0]));
        }
        
        private static List<IConfigElement> getConfigElements() {
            final List<IConfigElement> elements = new ArrayList<IConfigElement>();
            elements.add((IConfigElement)new DummyConfigElement.DummyCategoryElement("Load Time Options (Restart required)", "foamfix.config.restartRequired", (List)getChildElements(true)));
            elements.addAll(getChildElements(false));
            return elements;
        }
        
        private static List<IConfigElement> getChildElements(final boolean restartRequired) {
            final List<IConfigElement> elements = new ArrayList<IConfigElement>();
            final Configuration c = FoamFixShared.config.getConfig();
            for (final String s : c.getCategoryNames()) {
                final boolean isExperimental = "experimental".equals(s);
                final ConfigCategory category = c.getCategory(s);
                for (final Property p : category.values()) {
                    if (FoamFixShared.config.isApplicable(p) && p.showInGui() && p.requiresMcRestart() == restartRequired) {
                        if (isExperimental) {
                            elements.add((IConfigElement)new ConfigElement(p) {
                                public String getName() {
                                    return "[EXPERIMENTAL] " + super.getName();
                                }
                            });
                        }
                        else {
                            elements.add((IConfigElement)new ConfigElement(p) {
                                public String getName() {
                                    return category.getName() + "." + super.getName();
                                }
                            });
                        }
                    }
                }
            }
            return elements;
        }
    }
}
