// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.io.Bits;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.Collection;
import java.util.Collections;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import java.util.List;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class TextField extends Widget
{
    public String[] text;
    public int textFlags;
    public int maxWidth;
    public int textSpacing;
    public float scale;
    public Color4I textColor;
    private List<GuiBase.PositionedTextData> textData;
    
    public TextField(final Panel panel) {
        super(panel);
        this.textFlags = 0;
        this.maxWidth = 0;
        this.textSpacing = 10;
        this.scale = 1.0f;
        this.textColor = Icon.EMPTY;
    }
    
    public TextField addFlags(final int flags) {
        this.textFlags |= flags;
        return this;
    }
    
    public TextField setMaxWidth(final int width) {
        this.maxWidth = width;
        return this;
    }
    
    public TextField setColor(final Color4I color) {
        this.textColor = color;
        return this;
    }
    
    public TextField setScale(final float s) {
        this.scale = s;
        return this;
    }
    
    public TextField setSpacing(final int s) {
        this.textSpacing = s;
        return this;
    }
    
    public TextField setText(String txt) {
        this.text = null;
        this.textData = null;
        txt = txt.trim();
        final Theme theme = this.getGui().getTheme();
        if (!txt.isEmpty()) {
            if (this.maxWidth == 0) {
                this.text = txt.split("\n");
            }
            else {
                this.text = theme.listFormattedStringToWidth(txt, this.maxWidth).toArray(StringUtils.EMPTY_ARRAY);
            }
        }
        if (this.text == null || this.text.length == 0) {
            this.text = StringUtils.EMPTY_ARRAY;
        }
        return this.resize(theme);
    }
    
    public TextField resize(final Theme theme) {
        if (this.maxWidth == 0) {
            this.setWidth(0);
            for (final String s : this.text) {
                this.setWidth(Math.max(this.width, (int)(theme.getStringWidth(s) * this.scale)));
            }
        }
        else {
            this.setWidth(this.maxWidth);
        }
        this.setHeight((int)((Math.max(1, this.text.length) * this.textSpacing - (this.textSpacing - theme.getFontHeight() + 1)) * this.scale));
        return this;
    }
    
    public TextField setText(final ITextComponent component) {
        this.setText(component.func_150254_d());
        this.textData = this.getGui().getTheme().createDataFrom(component, this.width);
        if (this.textData.isEmpty()) {
            this.textData = null;
        }
        return this;
    }
    
    @Nullable
    private GuiBase.PositionedTextData getDataAtMouse() {
        if (this.textData == null) {
            return null;
        }
        final int x = this.getX();
        final int y = this.getY();
        for (final GuiBase.PositionedTextData data : this.textData) {
            if (this.getGui().isMouseOver(data.posX + x, data.posY + y, data.width, data.height)) {
                return data;
            }
        }
        return null;
    }
    
    @Override
    public void addMouseOverText(final List<String> list) {
        final GuiBase.PositionedTextData data = this.getDataAtMouse();
        if (data != null && data.hoverEvent != null) {
            Collections.addAll(list, data.hoverEvent.func_150702_b().func_150254_d().split("\n"));
        }
    }
    
    @Override
    public boolean mousePressed(final MouseButton button) {
        if (this.isMouseOver()) {
            final GuiBase.PositionedTextData data = this.getDataAtMouse();
            if (data != null && data.clickEvent != null && this.handleClick(GuiHelper.clickEventToString(data.clickEvent))) {
                GuiHelper.playClickSound();
                return true;
            }
        }
        return false;
    }
    
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
    }
    
    @Override
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
        this.drawBackground(theme, x, y, w, h);
        if (this.text.length == 0) {
            return;
        }
        final boolean centered = Bits.getFlag(this.textFlags, 4);
        final boolean centeredV = Bits.getFlag(this.textFlags, 32);
        Color4I col = this.textColor;
        if (col.isEmpty()) {
            col = theme.getContentColor(WidgetType.mouseOver(Bits.getFlag(this.textFlags, 16)));
        }
        final int tx = x + (centered ? (w / 2) : 0);
        final int ty = y + (centeredV ? ((h - theme.getFontHeight()) / 2) : 0);
        if (this.scale == 1.0f) {
            for (int i = 0; i < this.text.length; ++i) {
                theme.drawString(this.text[i], tx, ty + i * this.textSpacing, col, this.textFlags);
            }
        }
        else {
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)tx, (float)ty, 0.0f);
            GlStateManager.func_179152_a(this.scale, this.scale, 1.0f);
            for (int i = 0; i < this.text.length; ++i) {
                theme.drawString(this.text[i], 0, i * this.textSpacing, col, this.textFlags);
            }
            GlStateManager.func_179121_F();
        }
    }
}
