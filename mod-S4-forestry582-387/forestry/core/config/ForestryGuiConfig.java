// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.config;

import net.minecraftforge.common.config.ConfigCategory;
import java.util.Iterator;
import net.minecraftforge.common.config.ConfigElement;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraftforge.fml.client.config.IConfigElement;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class ForestryGuiConfig extends GuiConfig
{
    public ForestryGuiConfig(final GuiScreen parent) {
        super(parent, (List)getConfigCategories(), "forestry", true, true, "forestry");
    }
    
    private static List<IConfigElement> getConfigCategories() {
        final List<IConfigElement> configElements = new ArrayList<IConfigElement>();
        final LocalizedConfiguration configCommon = Config.configCommon;
        if (configCommon != null) {
            final List<String> commonCategoryNames = Arrays.asList("crafting", "difficulty", "genetics", "performance", "structures", "tweaks", "world");
            for (final String categoryName : commonCategoryNames) {
                final ConfigCategory category = configCommon.getCategory(categoryName);
                configElements.add((IConfigElement)new ConfigElement(category));
            }
        }
        final LocalizedConfiguration configFluid = Config.configFluid;
        if (configFluid != null) {
            final List<String> fluidCategoryNames = Arrays.asList("enableFluid", "enableFluidBlock");
            for (final String categoryName2 : fluidCategoryNames) {
                final ConfigCategory category2 = configFluid.getCategory(categoryName2);
                configElements.add((IConfigElement)new ConfigElement(category2));
            }
        }
        return configElements;
    }
}
