// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiMinimapInfoSettings extends GuiMinimapSettings
{
    public GuiMinimapInfoSettings(final IXaeroMinimap modMain, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_minimap_info_settings", new Object[0]), backScreen, escScreen);
        this.entries = new ISettingEntry[] { new ConfigSettingEntry(ModOptions.COORDS), new ConfigSettingEntry(ModOptions.SHOW_DIMENSION_NAME), new ConfigSettingEntry(ModOptions.BIOME), new ConfigSettingEntry(ModOptions.SHOW_LIGHT_LEVEL), new ConfigSettingEntry(ModOptions.SHOW_TIME), new ConfigSettingEntry(ModOptions.SHOW_ANGLES), new ConfigSettingEntry(ModOptions.MINIMAP_TEXT_ALIGN) };
    }
}
