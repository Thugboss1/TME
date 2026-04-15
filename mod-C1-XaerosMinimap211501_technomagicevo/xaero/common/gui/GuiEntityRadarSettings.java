// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import xaero.common.graphics.CursorBox;
import java.util.function.BiFunction;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiEntityRadarSettings extends GuiMinimapSettings
{
    public GuiEntityRadarSettings(final IXaeroMinimap modMain, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_entity_radar_settings", new Object[0]), backScreen, escScreen);
        final ScreenSwitchSettingEntry entityRadarEntry = new ScreenSwitchSettingEntry("gui.xaero_entity_radar_categories", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiEntityRadarCategories(modMain, current, escape);
            }
        }, null, true);
        this.entries = new ISettingEntry[] { entityRadarEntry, new ConfigSettingEntry(ModOptions.DOTS_SIZE), new ConfigSettingEntry(ModOptions.DOTS_STYLE), new ConfigSettingEntry(ModOptions.HEADS_SCALE), new ConfigSettingEntry(ModOptions.SMOOTH_DOTS), new ConfigSettingEntry(ModOptions.DOT_NAME_SCALE), new ConfigSettingEntry(ModOptions.ENTITY_HEIGHT), new ConfigSettingEntry(ModOptions.HEIGHT_LIMIT), new ConfigSettingEntry(ModOptions.ENTITY_NAMETAGS), new ConfigSettingEntry(ModOptions.EAMOUNT), new ConfigSettingEntry(ModOptions.ICON_NAME_FALLBACK), new ConfigSettingEntry(ModOptions.RADAR_ITEM_FRAMES), new ConfigSettingEntry(ModOptions.MAIN_ENTITY_AS), new ConfigSettingEntry(ModOptions.ARROW_SCALE), new ConfigSettingEntry(ModOptions.ARROW_COLOUR), new ConfigSettingEntry(ModOptions.PLAYER_ARROW_OPACITY) };
    }
}
