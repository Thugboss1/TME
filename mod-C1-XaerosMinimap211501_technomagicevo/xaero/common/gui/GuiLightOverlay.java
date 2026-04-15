// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.settings.ModOptions;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import xaero.common.IXaeroMinimap;

public class GuiLightOverlay extends GuiSettings
{
    public GuiLightOverlay(final IXaeroMinimap modMain, final GuiScreen par1Screen, final GuiScreen escScreen) {
        super(modMain, I18n.func_135052_a("gui.xaero_light_overlay", new Object[0]), par1Screen, escScreen);
        this.entries = GuiSettings.entriesFromOptions(new ModOptions[] { ModOptions.LIGHT_OVERLAY_TYPE, ModOptions.LIGHT_OVERLAY_MAX_LIGHT, ModOptions.LIGHT_OVERLAY_COLOR, ModOptions.LIGHT_OVERLAY_MIN_LIGHT });
    }
}
