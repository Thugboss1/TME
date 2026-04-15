// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.property;

import net.minecraft.client.renderer.BufferBuilder;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.icon.Icon;

public interface ThemeProperties
{
    public static final IconProperty BACKGROUND = new IconProperty("background");
    public static final StringProperty EXTRA_QUEST_SHAPES = new StringProperty("extra_quest_shapes");
    public static final ColorProperty TEXT_COLOR = new ColorProperty("text_color");
    public static final ColorProperty HOVER_TEXT_COLOR = new ColorProperty("hover_text_color");
    public static final ColorProperty DISABLED_TEXT_COLOR = new ColorProperty("disabled_text_color");
    public static final ColorProperty WIDGET_BORDER = new ColorProperty("widget_border");
    public static final ColorProperty WIDGET_BACKGROUND = new ColorProperty("widget_background");
    public static final ColorProperty SYMBOL_IN = new ColorProperty("symbol_in");
    public static final ColorProperty SYMBOL_OUT = new ColorProperty("symbol_out");
    public static final IconProperty BUTTON = new IconProperty("button");
    public static final IconProperty PANEL = new IconProperty("panel");
    public static final IconProperty DISABLED_BUTTON = new IconProperty("disabled_button");
    public static final IconProperty HOVER_BUTTON = new IconProperty("hover_button");
    public static final IconProperty CONTEXT_MENU = new IconProperty("context_menu");
    public static final IconProperty SCROLL_BAR_BACKGROUND = new IconProperty("scroll_bar_background");
    public static final IconProperty SCROLL_BAR = new IconProperty("scroll_bar");
    public static final IconProperty CONTAINER_SLOT = new IconProperty("container_slot");
    public static final IconProperty TEXT_BOX = new IconProperty("text_box");
    public static final IconProperty CHECK_ICON = new IconProperty("check_icon", new Icon() {
        public void draw(final int x, final int y, final int w, final int h) {
            GlStateManager.func_179090_x();
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            final double dw = w / 16.0;
            final double dh = h / 16.0;
            final Color4I out = ThemeProperties.SYMBOL_OUT.get();
            int r = out.redi();
            int g = out.greeni();
            int b = out.bluei();
            int a = out.alphai();
            buffer.func_181662_b(x + dw * 0.0, y + dh * 8.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 14.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 8.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 3.0, y + dh * 5.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 8.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 14.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 16.0, y + dh * 4.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 13.0, y + dh * 1.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            final Color4I in = ThemeProperties.SYMBOL_IN.get();
            r = in.redi();
            g = in.greeni();
            b = in.bluei();
            a = in.alphai();
            buffer.func_181662_b(x + dw * 0.0 + dw, y + dh * 8.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 14.0 - dh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 8.0 + dh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 3.0, y + dh * 5.0 + dh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 8.0 + dh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 14.0 - dh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 16.0 - dw, y + dh * 4.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 13.0, y + dh * 1.0 + dh, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179098_w();
        }
        
        public int hashCode() {
            return 1;
        }
        
        public boolean equals(final Object o) {
            return o == this;
        }
    });
    public static final IconProperty ADD_ICON = new IconProperty("add_icon", new Icon() {
        public void draw(final int x, final int y, final int w, final int h) {
            GlStateManager.func_179090_x();
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            final double dw = w / 16.0;
            final double dh = h / 16.0;
            final Color4I out = ThemeProperties.SYMBOL_OUT.get();
            int r = out.redi();
            int g = out.greeni();
            int b = out.bluei();
            int a = out.alphai();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 2.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 6.0, y + dh * 14.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 10.0, y + dh * 14.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 10.0, y + dh * 2.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 2.0, y + dh * 6.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 2.0, y + dh * 10.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 14.0, y + dh * 10.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 14.0, y + dh * 6.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            final Color4I in = ThemeProperties.SYMBOL_IN.get();
            r = in.redi();
            g = in.greeni();
            b = in.bluei();
            a = in.alphai();
            buffer.func_181662_b(x + dw * 7.0, y + dh * 3.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 7.0, y + dh * 13.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 9.0, y + dh * 13.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 9.0, y + dh * 3.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 3.0, y + dh * 7.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 3.0, y + dh * 9.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 13.0, y + dh * 9.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            buffer.func_181662_b(x + dw * 13.0, y + dh * 7.0, 0.0).func_181669_b(r, g, b, a).func_181675_d();
            tessellator.func_78381_a();
            GlStateManager.func_179098_w();
        }
        
        public int hashCode() {
            return 1;
        }
        
        public boolean equals(final Object o) {
            return o == this;
        }
    });
    public static final IconProperty ALERT_ICON = new IconProperty("alert_icon");
    public static final IconProperty SUPPORT_ICON = new IconProperty("support_icon");
    public static final IconProperty WIKI_ICON = new IconProperty("wiki_icon");
    public static final StringProperty WIKI_URL = new StringProperty("wiki_url");
    public static final StringProperty DONAT_URL = new StringProperty("donat_url");
    public static final IconProperty PIN_ICON_ON = new IconProperty("pin_icon_on");
    public static final IconProperty PIN_ICON_OFF = new IconProperty("pin_icon_off");
    public static final IconProperty SETTINGS_ICON = new IconProperty("settings_icon");
    public static final IconProperty CLOSE_ICON = new IconProperty("close_icon");
    public static final IconProperty EMERGENCY_ITEMS_ICON = new IconProperty("emergency_items_icon");
    public static final IconProperty GUIDE_ICON = new IconProperty("guide_icon");
    public static final IconProperty COLLECT_REWARDS_ICON = new IconProperty("collect_rewards_icon");
    public static final IconProperty REWARD_TABLE_ICON = new IconProperty("reward_table_icon");
    public static final IconProperty SHOP_ICON = new IconProperty("shop_icon");
    public static final IconProperty DELETE_ICON = new IconProperty("delete_icon");
    public static final IconProperty RELOAD_ICON = new IconProperty("reload_icon");
    public static final IconProperty DOWNLOAD_ICON = new IconProperty("download_icon");
    public static final IconProperty EDIT_ICON = new IconProperty("edit_icon");
    public static final IconProperty MOVE_UP_ICON = new IconProperty("move_up_icon");
    public static final IconProperty MOVE_DOWN_ICON = new IconProperty("move_down_icon");
    public static final IconProperty ICON = new IconProperty("icon");
    public static final IntProperty FULL_SCREEN_QUEST = new IntProperty("full_screen_quest", 0, 1);
    public static final ColorProperty TASKS_TEXT_COLOR = new ColorProperty("tasks_text_color");
    public static final ColorProperty REWARDS_TEXT_COLOR = new ColorProperty("rewards_text_color");
    public static final IconProperty QUEST_VIEW_BACKGROUND = new IconProperty("quest_view_background");
    public static final ColorProperty QUEST_VIEW_BORDER = new ColorProperty("quest_view_border");
    public static final ColorProperty QUEST_VIEW_TITLE = new ColorProperty("quest_view_title");
    public static final ColorProperty QUEST_COMPLETED_COLOR = new ColorProperty("quest_completed_color");
    public static final ColorProperty QUEST_STARTED_COLOR = new ColorProperty("quest_started_color");
    public static final IconProperty DEPENDENCY_LINE_TEXTURE = new IconProperty("dependency_line_texture");
    public static final ColorProperty DEPENDENCY_LINE_COMPLETED_COLOR = new ColorProperty("dependency_line_completed_color");
    public static final ColorProperty DEPENDENCY_LINE_REQUIRES_COLOR = new ColorProperty("dependency_line_requires_color");
    public static final ColorProperty DEPENDENCY_LINE_REQUIRED_FOR_COLOR = new ColorProperty("dependency_line_required_for_color");
    public static final DoubleProperty DEPENDENCY_LINE_SELECTED_SPEED = new DoubleProperty("dependency_line_selected_speed", 0.0, 1000.0);
    public static final DoubleProperty DEPENDENCY_LINE_UNSELECTED_SPEED = new DoubleProperty("dependency_line_unselected_speed", 0.0, 1000.0);
    public static final DoubleProperty DEPENDENCY_LINE_THICKNESS = new DoubleProperty("dependency_line_thickness", 0.0, 3.0);
    public static final DoubleProperty QUEST_SPACING = new DoubleProperty("quest_spacing", 0.0, 8.0);
    public static final DoubleProperty PINNED_QUEST_SIZE = new DoubleProperty("pinned_quest_size", 0.0, 3.0);
}
