// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import xaero.common.graphics.CursorBox;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import xaero.common.IXaeroMinimap;
import xaero.common.settings.ModOptions;

public class ConfigSettingEntry implements ISettingEntry
{
    private ModOptions option;
    
    public ConfigSettingEntry(final ModOptions option) {
        this.option = option;
    }
    
    @Override
    public GuiButton createWidget(final int x, final int y, final int w, final IXaeroMinimap modMain, final int width, final boolean canEditIngameSettings) {
        GuiButton widget;
        if (!this.option.getEnumFloat()) {
            widget = new ModOptionButton(this.option, this.option.returnEnumOrdinal(), x, y, w, 20, modMain.getSettings().getKeyBinding(this.option));
        }
        else {
            widget = new ModOptionSlider(this.option, modMain, this.option.returnEnumOrdinal(), x, y, w, 20, width);
        }
        widget.field_146124_l = (!this.option.isIngameOnly() || canEditIngameSettings);
        return widget;
    }
    
    @Override
    public String getStringForSearch(final IXaeroMinimap modMain) {
        final CursorBox optionTooltip = this.option.getTooltip(modMain);
        final String mainText = modMain.getSettings().getKeyBinding(this.option);
        return mainText + " " + this.option.getEnumStringRaw().replace("gui.xaero", "") + ((optionTooltip != null) ? (" " + optionTooltip.getFullCode().replace("gui.xaero", "") + " " + I18n.func_135052_a(optionTooltip.getFullCode(), new Object[0])) : "");
    }
    
    @Override
    public int hashCode() {
        return this.option.hashCode();
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof ConfigSettingEntry && ((ConfigSettingEntry)obj).option == this.option;
    }
}
