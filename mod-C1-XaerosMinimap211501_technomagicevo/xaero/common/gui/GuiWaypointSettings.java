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

public class GuiWaypointSettings extends GuiMinimapSettings
{
    public GuiWaypointSettings(final IXaeroMinimap modMain, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_waypoint_settings", new Object[0]), backScreen, escScreen);
        final ScreenSwitchSettingEntry waypointDefaultTPEntry = new ScreenSwitchSettingEntry("gui.xaero_teleport_default_command", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiDefaultTpCommand(modMain, current, escape);
            }
        }, new CursorBox("gui.xaero_box_teleport_default_command"), true);
        this.entries = new ISettingEntry[] { new ConfigSettingEntry(ModOptions.WAYPOINTS), new ConfigSettingEntry(ModOptions.INGAME_WAYPOINTS), new ConfigSettingEntry(ModOptions.DEATHPOINTS), new ConfigSettingEntry(ModOptions.OLD_DEATHPOINTS), new ConfigSettingEntry(ModOptions.WAYPOINTS_CLAMP_DEPTH), new ConfigSettingEntry(ModOptions.WAYPOINTS_SCALE), new ConfigSettingEntry(ModOptions.DISTANCE), new ConfigSettingEntry(ModOptions.WAYPOINTS_DISTANCE_SCALE), new ConfigSettingEntry(ModOptions.KEEP_WP_NAMES), new ConfigSettingEntry(ModOptions.WAYPOINTS_NAME_SCALE), new ConfigSettingEntry(ModOptions.ALWAYS_SHOW_DISTANCE), new ConfigSettingEntry(ModOptions.WAYPOINTS_ALL_SETS), new ConfigSettingEntry(ModOptions.WAYPOINT_VERTICAL_LOOKING_ANGLE), new ConfigSettingEntry(ModOptions.WAYPOINT_LOOKING_ANGLE), new ConfigSettingEntry(ModOptions.WAYPOINTS_DISTANCE), new ConfigSettingEntry(ModOptions.WAYPOINTS_DISTANCE_MIN), new ConfigSettingEntry(ModOptions.WAYPOINT_OPACITY_INGAME), new ConfigSettingEntry(ModOptions.WAYPOINT_OPACITY_MAP), waypointDefaultTPEntry, new ConfigSettingEntry(ModOptions.WAYPOINTS_BOTTOM), new ConfigSettingEntry(ModOptions.COMPASS), new ConfigSettingEntry(ModOptions.COMPASS_LOCATION), new ConfigSettingEntry(ModOptions.COMPASS_SCALE), new ConfigSettingEntry(ModOptions.COMPASS_COLOR), new ConfigSettingEntry(ModOptions.HIDE_WORLD_NAMES), new ConfigSettingEntry(ModOptions.HIDE_WP_COORDS) };
    }
}
