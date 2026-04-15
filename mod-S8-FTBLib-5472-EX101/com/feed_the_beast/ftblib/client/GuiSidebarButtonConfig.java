// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import java.util.List;
import com.feed_the_beast.ftblib.lib.gui.SimpleTextButton;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiButtonListBase;

public class GuiSidebarButtonConfig extends GuiButtonListBase
{
    private static final Color4I COLOR_ENABLED;
    private static final Color4I COLOR_UNAVAILABLE;
    private static final Color4I COLOR_DISABLED;
    
    public GuiSidebarButtonConfig() {
        this.setTitle(I18n.func_135052_a("sidebar_button", new Object[0]));
    }
    
    @Override
    public void addButtons(final Panel panel) {
        for (final SidebarButtonGroup group : SidebarButtonManager.INSTANCE.groups) {
            for (final SidebarButton button : group.getButtons()) {
                panel.add(new ButtonConfigSidebarButton(panel, button));
            }
        }
    }
    
    @Override
    public void onClosed() {
        super.onClosed();
        SidebarButtonManager.INSTANCE.saveConfig();
    }
    
    static {
        COLOR_ENABLED = Color4I.rgba(1430765377);
        COLOR_UNAVAILABLE = Color4I.rgba(1426101503);
        COLOR_DISABLED = Color4I.rgba(1438401090);
    }
    
    private class ButtonConfigSidebarButton extends SimpleTextButton
    {
        private final SidebarButton sidebarButton;
        private String tooltip;
        
        public ButtonConfigSidebarButton(final Panel panel, final SidebarButton s) {
            super(panel, I18n.func_135052_a(s.getLangKey(), new Object[0]), s.getIcon());
            this.tooltip = "";
            this.sidebarButton = s;
            if (I18n.func_188566_a(s.getTooltipLangKey())) {
                this.tooltip = I18n.func_135052_a(s.getTooltipLangKey(), new Object[0]);
            }
        }
        
        @Override
        public void addMouseOverText(final List<String> list) {
            list.add(this.sidebarButton.getConfig() ? I18n.func_135052_a("addServer.resourcePack.enabled", new Object[0]) : I18n.func_135052_a("addServer.resourcePack.disabled", new Object[0]));
            if (!this.tooltip.isEmpty()) {
                list.add(this.tooltip);
            }
        }
        
        @Override
        public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
            super.drawBackground(theme, x, y, w, h);
            (this.sidebarButton.getConfig() ? (this.sidebarButton.isVisible() ? GuiSidebarButtonConfig.COLOR_ENABLED : GuiSidebarButtonConfig.COLOR_UNAVAILABLE) : GuiSidebarButtonConfig.COLOR_DISABLED).draw(x, y, w, h);
        }
        
        @Override
        public void onClicked(final MouseButton button) {
            GuiHelper.playClickSound();
            if (isCtrlKeyDown()) {
                this.sidebarButton.onClicked(Widget.isShiftKeyDown());
            }
            else {
                this.sidebarButton.setConfig(!this.sidebarButton.getConfig());
            }
        }
    }
}
