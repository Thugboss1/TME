// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import java.util.List;
import com.google.common.collect.Lists;
import net.minecraftforge.common.config.ConfigElement;
import lain.mods.cos.ModConfigs;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.config.GuiConfig;

public class GuiConfigCos extends GuiConfig
{
    public GuiConfigCos(final GuiScreen parent) {
        super(parent, (List)Lists.newArrayList((Iterable)new ConfigElement(ModConfigs.getLastConfig().getCategory("general")).getChildElements()), "cosmeticarmorreworked", false, false, GuiConfig.getAbridgedConfigPath(ModConfigs.getLastConfig().getConfigFile().toString()));
    }
}
