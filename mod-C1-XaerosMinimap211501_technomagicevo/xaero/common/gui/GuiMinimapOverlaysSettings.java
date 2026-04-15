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

public class GuiMinimapOverlaysSettings extends GuiMinimapSettings
{
    public GuiMinimapOverlaysSettings(final IXaeroMinimap modMain, final GuiScreen backScreen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_overlay_settings", new Object[0]), backScreen, escScreen);
        final ScreenSwitchSettingEntry lightOverlayEntry = new ScreenSwitchSettingEntry("gui.xaero_light_overlay", new BiFunction<GuiScreen, GuiScreen, GuiScreen>() {
            @Override
            public GuiScreen apply(final GuiScreen current, final GuiScreen escape) {
                return new GuiLightOverlay(modMain, current, escape);
            }
        }, null, true);
        this.entries = new ISettingEntry[] { new ConfigSettingEntry(ModOptions.CHUNK_GRID), lightOverlayEntry, new ConfigSettingEntry(ModOptions.SLIME_CHUNKS) };
    }
}
