// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import xaero.common.graphics.CursorBox;
import xaero.common.IXaeroMinimap;
import java.util.function.Function;
import net.minecraft.client.gui.GuiScreen;
import java.util.function.BiFunction;

public class ScreenSwitchSettingEntry implements ISettingEntry
{
    private String name;
    private BiFunction<GuiScreen, GuiScreen, GuiScreen> screenFactory;
    private Function<IXaeroMinimap, CursorBox> tooltipSupplier;
    private boolean active;
    
    public ScreenSwitchSettingEntry(final String name, final BiFunction<GuiScreen, GuiScreen, GuiScreen> screenFactoryFromCurrentAndEscape, final CursorBox tooltip, final boolean active) {
        this.name = name;
        this.screenFactory = screenFactoryFromCurrentAndEscape;
        this.tooltipSupplier = new Function<IXaeroMinimap, CursorBox>() {
            @Override
            public CursorBox apply(final IXaeroMinimap t) {
                return tooltip;
            }
        };
        this.active = active;
    }
    
    @Override
    public String getStringForSearch(final IXaeroMinimap modMain) {
        final CursorBox entryTooltip = (this.tooltipSupplier == null) ? null : this.tooltipSupplier.apply(modMain);
        return I18n.func_135052_a(this.name, new Object[0]) + " " + this.name.replace("gui.xaero", "") + ((entryTooltip != null) ? (" " + entryTooltip.getFullCode().replace("gui.xaero", "") + " " + I18n.func_135052_a(entryTooltip.getFullCode(), new Object[0])) : "");
    }
    
    @Override
    public GuiButton createWidget(final int x, final int y, final int w, final IXaeroMinimap modMain, final int width, final boolean canEditIngameSettings) {
        final TooltipButton button = new TooltipButton(x, y, w, 20, I18n.func_135052_a(this.name, new Object[0]), this.tooltipSupplier) {
            @Override
            protected void onPress() {
                final Minecraft mc = Minecraft.func_71410_x();
                final GuiScreen current = mc.field_71462_r;
                final GuiScreen currentEscScreen = (current instanceof ScreenBase) ? ((ScreenBase)current).escape : null;
                mc.func_147108_a((GuiScreen)ScreenSwitchSettingEntry.this.screenFactory.apply(current, currentEscScreen));
            }
        };
        button.field_146124_l = this.active;
        return button;
    }
    
    public BiFunction<GuiScreen, GuiScreen, GuiScreen> getScreenFactory() {
        return this.screenFactory;
    }
}
