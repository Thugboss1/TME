// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.opf.gui;

import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.gui.client.style.ColoredDisplayStyle;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import com.google.common.collect.Lists;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.ArrayList;
import com.creativemd.opf.OPFrame;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.controls.gui.GuiTextfield;

public class GuiUrlTextfield extends GuiTextfield
{
    public static final Style DISABLED;
    public static final Style WARNING;
    private final SubGuiPic gui;
    
    public GuiUrlTextfield(final SubGuiPic gui, final String name, final String text, final int x, final int y, final int width, final int height) {
        super(name, text, x, y, width, height);
        this.gui = gui;
    }
    
    protected void renderBackground(final GuiRenderHelper helper, Style style) {
        if (!this.canUse(true)) {
            style = (OPFrame.CONFIG.whitelistEnabled ? GuiUrlTextfield.DISABLED : GuiUrlTextfield.WARNING);
        }
        super.renderBackground(helper, style);
    }
    
    public boolean onKeyPressed(final char character, final int key) {
        final boolean pressed = super.onKeyPressed(character, key);
        this.gui.save.setEnabled(this.canUse(false));
        return pressed;
    }
    
    public ArrayList<String> getTooltip() {
        if (!this.canUse(false)) {
            return Lists.newArrayList((Object[])new String[] { TextFormatting.RED.toString() + TextFormatting.BOLD + I18n.func_74838_a("label.opframe.not_whitelisted.name") });
        }
        if (!this.canUse(true)) {
            return Lists.newArrayList((Object[])new String[] { TextFormatting.GOLD + I18n.func_74838_a("label.opframe.whitelist_warning.name") });
        }
        return Lists.newArrayList();
    }
    
    protected boolean canUse(final boolean ignoreToggle) {
        return OPFrame.CONFIG.canUse((EntityPlayer)GuiUrlTextfield.mc.field_71439_g, this.text, ignoreToggle);
    }
    
    static {
        DISABLED = new Style("disabled", (DisplayStyle)new ColoredDisplayStyle(50, 0, 0), (DisplayStyle)new ColoredDisplayStyle(150, 90, 90), (DisplayStyle)new ColoredDisplayStyle(180, 100, 100), (DisplayStyle)new ColoredDisplayStyle(220, 198, 198), (DisplayStyle)new ColoredDisplayStyle(50, 0, 0, 100));
        WARNING = new Style("warning", (DisplayStyle)new ColoredDisplayStyle(50, 50, 0), (DisplayStyle)new ColoredDisplayStyle(150, 150, 90), (DisplayStyle)new ColoredDisplayStyle(180, 180, 100), (DisplayStyle)new ColoredDisplayStyle(220, 220, 198), (DisplayStyle)new ColoredDisplayStyle(50, 50, 0, 100));
    }
}
