// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import com.feed_the_beast.ftblib.lib.icon.PartIcon;
import java.util.Iterator;
import java.util.ArrayList;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.io.Bits;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import it.unimi.dsi.fastutil.booleans.BooleanArrayList;
import it.unimi.dsi.fastutil.booleans.BooleanStack;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.icon.ImageIcon;
import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class Theme
{
    public static final Theme DEFAULT;
    public static boolean renderDebugBoxes;
    public static final int DARK = 1;
    public static final int SHADOW = 2;
    public static final int CENTERED = 4;
    public static final int UNICODE = 8;
    public static final int MOUSE_OVER = 16;
    public static final int CENTERED_V = 32;
    private static final Color4I CONTENT_COLOR_MOUSE_OVER;
    private static final Color4I CONTENT_COLOR_DISABLED;
    private static final Color4I CONTENT_COLOR_DARK;
    public static final ImageIcon BACKGROUND_SQUARES;
    private static final ImageIcon TEXTURE_BEACON;
    private static final ImageIcon TEXTURE_WIDGETS;
    private static final ImageIcon TEXTURE_RECIPE_BOOK;
    private static final ImageIcon TEXTURE_ENCHANTING_TABLE;
    private static final Icon GUI;
    private static final Icon GUI_MOUSE_OVER;
    private static final Icon BUTTON;
    private static final Icon BUTTON_MOUSE_OVER;
    private static final Icon BUTTON_DISABLED;
    private static final Icon WIDGET;
    private static final Icon WIDGET_MOUSE_OVER;
    private static final Icon WIDGET_DISABLED;
    private static final Icon SLOT;
    private static final Icon SLOT_MOUSE_OVER;
    private static final Icon SCROLL_BAR_BG;
    private static final Icon SCROLL_BAR_BG_DISABLED;
    private static final Icon TEXT_BOX;
    private static final Icon TAB_H_UNSELECTED;
    private static final Icon TAB_H_SELECTED;
    private final BooleanStack fontUnicode;
    
    public Theme() {
        this.fontUnicode = (BooleanStack)new BooleanArrayList();
    }
    
    public Color4I getContentColor(final WidgetType type) {
        return (type == WidgetType.MOUSE_OVER) ? Theme.CONTENT_COLOR_MOUSE_OVER : ((type == WidgetType.DISABLED) ? Theme.CONTENT_COLOR_DISABLED : Color4I.WHITE);
    }
    
    public Color4I getInvertedContentColor() {
        return Theme.CONTENT_COLOR_DARK;
    }
    
    public void drawGui(final int x, final int y, final int w, final int h, final WidgetType type) {
        ((type == WidgetType.MOUSE_OVER) ? Theme.GUI_MOUSE_OVER : Theme.GUI).draw(x, y, w, h);
    }
    
    public void drawWidget(final int x, final int y, final int w, final int h, final WidgetType type) {
        ((type == WidgetType.MOUSE_OVER) ? Theme.WIDGET_MOUSE_OVER : ((type == WidgetType.DISABLED) ? Theme.WIDGET_DISABLED : Theme.WIDGET)).draw(x, y, w, h);
    }
    
    public void drawSlot(final int x, final int y, final int w, final int h, final WidgetType type) {
        ((type == WidgetType.MOUSE_OVER) ? Theme.SLOT_MOUSE_OVER : Theme.SLOT).draw(x, y, w, h);
    }
    
    public void drawContainerSlot(final int x, final int y, final int w, final int h) {
        Theme.SLOT.draw(x - 1, y - 1, w + 2, h + 2);
    }
    
    public void drawButton(final int x, final int y, final int w, final int h, final WidgetType type) {
        ((type == WidgetType.MOUSE_OVER) ? Theme.BUTTON_MOUSE_OVER : ((type == WidgetType.DISABLED) ? Theme.BUTTON_DISABLED : Theme.BUTTON)).draw(x, y, w, h);
    }
    
    public void drawScrollBarBackground(final int x, final int y, final int w, final int h, final WidgetType type) {
        ((type == WidgetType.DISABLED) ? Theme.SCROLL_BAR_BG_DISABLED : Theme.SCROLL_BAR_BG).draw(x, y, w, h);
    }
    
    public void drawScrollBar(final int x, final int y, final int w, final int h, final WidgetType type, final boolean vertical) {
        ((type == WidgetType.MOUSE_OVER) ? Theme.WIDGET_MOUSE_OVER : Theme.WIDGET).draw(x + 1, y + 1, w - 2, h - 2);
    }
    
    public void drawTextBox(final int x, final int y, final int w, final int h) {
        Theme.TEXT_BOX.draw(x, y, w, h);
    }
    
    public void drawCheckboxBackground(final int x, final int y, final int w, final int h, final boolean radioButton) {
        this.drawSlot(x, y, w, h, WidgetType.NORMAL);
    }
    
    public void drawCheckbox(final int x, final int y, final int w, final int h, final WidgetType type, final boolean selected, final boolean radioButton) {
        if (selected) {
            this.drawWidget(x, y, w, h, type);
        }
    }
    
    public void drawPanelBackground(final int x, final int y, final int w, final int h) {
        this.drawContainerSlot(x, y, w, h);
    }
    
    public void drawHorizontalTab(final int x, final int y, final int w, final int h, final boolean selected) {
        (selected ? Theme.TAB_H_SELECTED : Theme.TAB_H_UNSELECTED).draw(x, y, w, h);
    }
    
    public void drawContextMenuBackground(final int x, final int y, final int w, final int h) {
        this.drawGui(x, y, w, h, WidgetType.NORMAL);
        Color4I.BLACK.withAlpha(90).draw(x, y, w, h);
    }
    
    public FontRenderer getFont() {
        return Minecraft.func_71410_x().field_71466_p;
    }
    
    public final int getStringWidth(final String text) {
        return this.getFont().func_78256_a(text);
    }
    
    public final int getFontHeight() {
        return this.getFont().field_78288_b;
    }
    
    public final String trimStringToWidth(final String text, final int width) {
        return text.isEmpty() ? "" : this.getFont().func_78262_a(text, width, false);
    }
    
    public final String trimStringToWidthReverse(final String text, final int width) {
        return text.isEmpty() ? "" : this.getFont().func_78262_a(text, width, true);
    }
    
    public final List<String> listFormattedStringToWidth(final String text, final int width) {
        if (width <= 0 || text.isEmpty()) {
            return Collections.emptyList();
        }
        return this.getFont().func_78271_c(text, width);
    }
    
    public final int drawString(final String text, int x, final int y, final Color4I color, final int flags) {
        if (text.isEmpty() || color.isEmpty()) {
            return 0;
        }
        if (Bits.getFlag(flags, 4)) {
            x -= this.getStringWidth(text) / 2;
        }
        final int i = this.getFont().func_175065_a(text, (float)x, (float)y, color.rgba(), Bits.getFlag(flags, 2));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        return i;
    }
    
    public final int drawString(final String text, final int x, final int y, final int flags) {
        return this.drawString(text, x, y, this.getContentColor(WidgetType.mouseOver(Bits.getFlag(flags, 16))), flags);
    }
    
    public final int drawString(final String text, final int x, final int y) {
        return this.drawString(text, x, y, this.getContentColor(WidgetType.NORMAL), 0);
    }
    
    public void pushFontUnicode(final boolean flag) {
        this.fontUnicode.push(this.getFont().func_82883_a());
        this.getFont().func_78264_a(flag);
    }
    
    public void popFontUnicode() {
        this.getFont().func_78264_a((boolean)this.fontUnicode.pop());
    }
    
    public List<GuiBase.PositionedTextData> createDataFrom(final ITextComponent component, final int width) {
        if (width <= 0 || component.func_150260_c().isEmpty()) {
            return Collections.emptyList();
        }
        final List<GuiBase.PositionedTextData> list = new ArrayList<GuiBase.PositionedTextData>();
        int line = 0;
        int currentWidth = 0;
        for (final ITextComponent t : component.func_150259_f()) {
            final String text = t.func_150261_e();
            int textWidth = this.getStringWidth(text);
            while (textWidth > 0) {
                int w = textWidth;
                if (w > width - currentWidth) {
                    w = width - currentWidth;
                }
                list.add(new GuiBase.PositionedTextData(currentWidth, line * 10, w, 10, t.func_150256_b()));
                currentWidth += w;
                textWidth -= w;
                if (currentWidth >= width) {
                    currentWidth = 0;
                    ++line;
                }
            }
        }
        return list;
    }
    
    static {
        DEFAULT = new Theme();
        Theme.renderDebugBoxes = false;
        CONTENT_COLOR_MOUSE_OVER = Color4I.rgb(16777120);
        CONTENT_COLOR_DISABLED = Color4I.rgb(10526880);
        CONTENT_COLOR_DARK = Color4I.rgb(4210752);
        BACKGROUND_SQUARES = (ImageIcon)Icon.getIcon("ftblib:textures/gui/background_squares.png");
        TEXTURE_BEACON = (ImageIcon)Icon.getIcon("textures/gui/container/beacon.png");
        TEXTURE_WIDGETS = (ImageIcon)Icon.getIcon("textures/gui/widgets.png");
        TEXTURE_RECIPE_BOOK = (ImageIcon)Icon.getIcon("textures/gui/recipe_book.png");
        TEXTURE_ENCHANTING_TABLE = (ImageIcon)Icon.getIcon("textures/gui/container/enchanting_table.png");
        GUI = new PartIcon(Theme.TEXTURE_RECIPE_BOOK, 82, 208, 32, 32, 8);
        GUI_MOUSE_OVER = Theme.GUI.withTint(Color4I.rgb(11515610));
        BUTTON = new PartIcon(Theme.TEXTURE_WIDGETS, 0, 66, 200, 20, 4);
        BUTTON_MOUSE_OVER = new PartIcon(Theme.TEXTURE_WIDGETS, 0, 86, 200, 20, 4);
        BUTTON_DISABLED = new PartIcon(Theme.TEXTURE_WIDGETS, 0, 46, 200, 20, 4);
        WIDGET = new PartIcon(Theme.TEXTURE_BEACON, 0, 219, 22, 22, 6);
        WIDGET_MOUSE_OVER = new PartIcon(Theme.TEXTURE_BEACON, 66, 219, 22, 22, 6);
        WIDGET_DISABLED = new PartIcon(Theme.TEXTURE_BEACON, 44, 219, 22, 22, 6);
        SLOT = new PartIcon(Theme.TEXTURE_BEACON, 35, 136, 18, 18, 3);
        SLOT_MOUSE_OVER = Theme.SLOT.combineWith(Color4I.WHITE.withAlpha(33));
        SCROLL_BAR_BG = Theme.SLOT;
        SCROLL_BAR_BG_DISABLED = Theme.SCROLL_BAR_BG.withTint(Color4I.BLACK.withAlpha(100));
        TEXT_BOX = new PartIcon(Theme.TEXTURE_ENCHANTING_TABLE, 0, 185, 108, 19, 6);
        TAB_H_UNSELECTED = Theme.TEXTURE_RECIPE_BOOK.withUV(150.0, 2.0, 35.0, 26.0, 256.0, 256.0);
        TAB_H_SELECTED = Theme.TEXTURE_RECIPE_BOOK.withUV(188.0, 2.0, 35.0, 26.0, 256.0, 256.0);
    }
}
