// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiMinimapViewSettings extends GuiMinimapSettings
{
    public GuiMinimapViewSettings(final IXaeroMinimap modMain, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_minimap_view_settings", new Object[0]), backScreen, escScreen);
        this.entries = new ISettingEntry[] { new ConfigSettingEntry(ModOptions.SIZE), new ConfigSettingEntry(ModOptions.MINIMAP_SHAPE), new ConfigSettingEntry(ModOptions.NORTH), new ConfigSettingEntry(ModOptions.LIGHT), new ConfigSettingEntry(ModOptions.ZOOM), new ConfigSettingEntry(ModOptions.CAVE_ZOOM), new ConfigSettingEntry(ModOptions.OPACITY), new ConfigSettingEntry(ModOptions.MINIMAP_FRAME), new ConfigSettingEntry(ModOptions.ZOOMED_OUT_ENLARGED), new ConfigSettingEntry(ModOptions.MINIMAP_FRAME_COLOR), new ConfigSettingEntry(ModOptions.CENTERED_ENLARGED), new ConfigSettingEntry(ModOptions.BOSS_HEALTH_PUSHBOX), new ConfigSettingEntry(ModOptions.POTION_EFFECTS_PUSHBOX) };
    }
}
