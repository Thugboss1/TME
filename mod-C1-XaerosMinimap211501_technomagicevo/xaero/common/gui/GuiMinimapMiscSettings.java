// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiMinimapMiscSettings extends GuiMinimapSettings
{
    public GuiMinimapMiscSettings(final IXaeroMinimap modMain, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_minimap_misc_settings", new Object[0]), backScreen, escScreen);
        this.entries = new ISettingEntry[] { new ConfigSettingEntry(ModOptions.SAFE_MAP), new ConfigSettingEntry(ModOptions.RENDER_LAYER), new ConfigSettingEntry(ModOptions.UI_SCALE), new ConfigSettingEntry(ModOptions.CAPES) };
    }
}
