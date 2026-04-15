// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModSettings;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.LinkedHashSet;
import com.google.common.collect.Lists;
import xaero.common.settings.ModOptions;
import xaero.common.XaeroMinimapSession;
import xaero.common.graphics.CursorBox;
import java.util.function.BiFunction;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiMinimapMain extends GuiMinimapSettings
{
    private ISettingEntry[] mainEntries;
    private ISettingEntry[] searchableEntries;
    
    public GuiMinimapMain(final IXaeroMinimap modMain, final GuiScreen par1GuiScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_minimap_settings", new Object[0]), par1GuiScreen, escScreen);
        final ScreenSwitchSettingEntry changePositionEntry = new ScreenSwitchSettingEntry("gui.xaero_change_position", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiEditMode(modMain, current, escape, "gui.xaero_minimap_guide", false);
            }
        }, null, true);
        final ScreenSwitchSettingEntry viewSettingsEntry = new ScreenSwitchSettingEntry("gui.xaero_minimap_view_settings", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiMinimapViewSettings(modMain, current, escape);
            }
        }, null, true);
        final ScreenSwitchSettingEntry entityRadarSettingsEntry = new ScreenSwitchSettingEntry("gui.xaero_entity_radar_settings", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiEntityRadarSettings(modMain, current, escape);
            }
        }, null, true);
        final ScreenSwitchSettingEntry blockMapSettingsEntry = new ScreenSwitchSettingEntry("gui.xaero_minimap_block_map_settings", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiMinimapBlockMapSettings(modMain, current, escape);
            }
        }, null, true);
        final ScreenSwitchSettingEntry overlaySettingsEntry = new ScreenSwitchSettingEntry("gui.xaero_overlay_settings", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiMinimapOverlaysSettings(modMain, current, escape);
            }
        }, null, true);
        final ScreenSwitchSettingEntry infoSettingsEntry = new ScreenSwitchSettingEntry("gui.xaero_minimap_info_settings", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiMinimapInfoSettings(modMain, current, escape);
            }
        }, null, true);
        final ScreenSwitchSettingEntry waypointSettingsEntry = new ScreenSwitchSettingEntry("gui.xaero_waypoint_settings", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiWaypointSettings(modMain, current, escape);
            }
        }, null, true);
        final ScreenSwitchSettingEntry miscSettingsEntry = new ScreenSwitchSettingEntry("gui.xaero_minimap_misc_settings", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiMinimapMiscSettings(modMain, current, escape);
            }
        }, null, true);
        final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
        final ScreenSwitchSettingEntry waypointsEntry = new ScreenSwitchSettingEntry("gui.xaero_waypoints", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                final XaeroMinimapSession minimapSession2 = XaeroMinimapSession.getCurrentSession();
                if (minimapSession2 != null && modMain.getSettings().waypointsGUI(minimapSession2.getWaypointsManager())) {
                    return new GuiWaypoints(modMain, minimapSession2, GuiMinimapMain.this, escape);
                }
                return null;
            }
        }, null, minimapSession != null && modMain.getSettings().waypointsGUI(minimapSession.getWaypointsManager()));
        final List<ISettingEntry> mainEntriesBuilder = Lists.newArrayList((Object[])new ISettingEntry[] { new ConfigSettingEntry(ModOptions.MINIMAP), changePositionEntry, viewSettingsEntry, blockMapSettingsEntry, entityRadarSettingsEntry, overlaySettingsEntry, infoSettingsEntry, waypointSettingsEntry, miscSettingsEntry, waypointsEntry });
        if (modMain.isStandalone()) {
            mainEntriesBuilder.add(new ScreenSwitchSettingEntry("gui.xaero_reset_defaults", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
                @Override
                public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                    return (GuiScreen)new GuiReset(modMain, current, escape);
                }
            }, null, true));
        }
        this.mainEntries = mainEntriesBuilder.toArray(new ISettingEntry[0]);
        final LinkedHashSet<ISettingEntry> searchableEntriesBuilder = new LinkedHashSet<ISettingEntry>();
        for (final ISettingEntry entry : this.mainEntries) {
            if (entry instanceof ScreenSwitchSettingEntry) {
                final ScreenSwitchSettingEntry screenSwitchEntry = (ScreenSwitchSettingEntry)entry;
                final GuiScreen tempScreen = screenSwitchEntry.getScreenFactory().apply(this, this);
                if (tempScreen instanceof GuiSettings) {
                    final GuiSettings tempSettingsScreen = (GuiSettings)tempScreen;
                    final ISettingEntry[] settingsScreenEntries = tempSettingsScreen.getEntriesCopy();
                    if (settingsScreenEntries != null) {
                        searchableEntriesBuilder.addAll((Collection<?>)Arrays.asList(settingsScreenEntries));
                    }
                }
                else {
                    searchableEntriesBuilder.add(entry);
                }
            }
            else {
                searchableEntriesBuilder.add(entry);
            }
        }
        this.searchableEntries = searchableEntriesBuilder.toArray(new ISettingEntry[0]);
    }
    
    @Override
    public void func_73866_w_() {
        if (this.entryFilter.isEmpty()) {
            this.entries = this.mainEntries;
        }
        else {
            this.entries = this.searchableEntries;
        }
        super.func_73866_w_();
        if (ModSettings.serverSettings != ModSettings.defaultSettings) {
            this.screenTitle = "§e" + I18n.func_135052_a("gui.xaero_server_disabled", new Object[0]);
        }
    }
}
