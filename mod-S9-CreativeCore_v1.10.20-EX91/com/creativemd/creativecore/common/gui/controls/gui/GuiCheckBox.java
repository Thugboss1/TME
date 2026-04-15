// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.gui;

import com.creativemd.creativecore.common.gui.client.style.ColoredDisplayStyle;
import com.creativemd.creativecore.common.utils.mc.ColorUtils;
import org.lwjgl.util.Color;
import com.creativemd.creativecore.common.gui.event.ControlEvent;
import com.creativemd.creativecore.common.gui.event.gui.GuiControlChangedEvent;
import net.minecraft.init.SoundEvents;
import com.creativemd.creativecore.common.gui.client.style.Style;
import com.creativemd.creativecore.common.gui.GuiRenderHelper;
import com.creativemd.creativecore.common.gui.client.style.DisplayStyle;
import com.creativemd.creativecore.common.gui.GuiControl;

public class GuiCheckBox extends GuiControl
{
    public static final int disabledColor;
    public static final DisplayStyle partialStyle;
    public static final int checkBoxWidth = 7;
    public boolean value;
    public String title;
    public boolean partial;
    
    public GuiCheckBox(final String name, final String title, final int x, final int y, final boolean value) {
        super(name, x, y, 7 + GuiRenderHelper.instance.getStringWidth(title) + 3, 8);
        this.value = false;
        this.partial = false;
        this.value = value;
        this.title = title;
    }
    
    public GuiCheckBox(final String title, final int x, final int y, final boolean value) {
        this(title, title, x, y, value);
    }
    
    @Override
    protected void renderContent(final GuiRenderHelper helper, final Style style, final int width, final int height) {
        final int yoffset = 0;
        if (!this.enabled) {
            style.getDisableEffect(this).renderStyle(0, yoffset, helper, 7, 7);
        }
        style.getBorder(this).renderStyle(0, yoffset, helper, 7, 7);
        style.getBackground(this).renderStyle(1, yoffset + 1, helper, 5, 5);
        if (this.value) {
            helper.font.func_78276_b("x", 1, yoffset - 1, this.enabled ? -1 : GuiCheckBox.disabledColor);
        }
        else if (this.partial) {
            GuiCheckBox.partialStyle.renderStyle(2, yoffset + 2, helper, 3, 3);
        }
        helper.font.func_175063_a(this.title, 10.0f, (float)yoffset, this.enabled ? -1 : GuiCheckBox.disabledColor);
    }
    
    @Override
    public boolean hasBorder() {
        return false;
    }
    
    @Override
    public boolean hasBackground() {
        return false;
    }
    
    @Override
    public boolean mousePressed(final int posX, final int posY, final int button) {
        GuiControl.playSound(SoundEvents.field_187909_gi);
        this.value = !this.value;
        this.raiseEvent(new GuiControlChangedEvent(this));
        return true;
    }
    
    @Override
    protected void renderForeground(final GuiRenderHelper helper, final Style style) {
    }
    
    static {
        disabledColor = ColorUtils.RGBAToInt(new Color(100, 100, 100));
        partialStyle = new ColoredDisplayStyle(-1);
    }
}
