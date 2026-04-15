// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiMinimapBlockMapSettings extends GuiMinimapSettings
{
    public GuiMinimapBlockMapSettings(final IXaeroMinimap modMain, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_minimap_block_map_settings", new Object[0]), backScreen, escScreen);
        this.entries = new ISettingEntry[] { new ConfigSettingEntry(ModOptions.COLOURS), new ConfigSettingEntry(ModOptions.BIOMES_VANILLA), new ConfigSettingEntry(ModOptions.CAVE_MAPS), new ConfigSettingEntry(ModOptions.CAVE_MAPS_DEPTH), new ConfigSettingEntry(ModOptions.TERRAIN_DEPTH), new ConfigSettingEntry(ModOptions.TERRAIN_SLOPES), new ConfigSettingEntry(ModOptions.REDSTONE), new ConfigSettingEntry(ModOptions.FLOWERS), new ConfigSettingEntry(ModOptions.BLOCK_TRANSPARENCY), new ConfigSettingEntry(ModOptions.IGNORE_HEIGHTMAPS), new ConfigSettingEntry(ModOptions.AA), new ConfigSettingEntry(ModOptions.WORLD_MAP) };
    }
}
