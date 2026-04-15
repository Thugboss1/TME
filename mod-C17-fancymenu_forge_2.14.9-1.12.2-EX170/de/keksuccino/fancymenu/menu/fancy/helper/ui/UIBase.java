// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui;

import net.minecraft.client.renderer.GlStateManager;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import de.keksuccino.fancymenu.FancyMenu;
import de.keksuccino.konkrete.gui.content.AdvancedButton;
import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.AbstractGui;

public class UIBase extends AbstractGui
{
    public static final Color SCROLL_GRABBER_IDLE_COLOR;
    public static final Color SCROLL_GRABBER_HOVER_COLOR;
    public static final Color SCREEN_BACKGROUND_COLOR;
    public static final Color ELEMENT_BORDER_COLOR_IDLE;
    public static final Color ELEMENT_BORDER_COLOR_HOVER;
    public static final Color ELEMENT_BACKGROUND_COLOR_IDLE;
    public static final Color ELEMENT_BACKGROUND_COLOR_HOVER;
    public static final Color AREA_BACKGROUND_COLOR;
    public static final Color ENTRY_COLOR_FOCUSED;
    public static final Color SIDE_BAR_COLOR;
    public static final Color TEXT_COLOR_RED_1;
    public static final Color TEXT_COLOR_ORANGE_1;
    public static final Color TEXT_COLOR_GRAY_1;
    public static final Color TEXT_COLOR_GREY_2;
    public static final Color TEXT_COLOR_GREY_3;
    public static final Color TEXT_COLOR_GREY_4;
    public static final Color LISTING_DOT_BLUE;
    public static final Color LISTING_DOT_RED;
    public static final Color LISTING_DOT_ORANGE;
    public static final int ELEMENT_BORDER_THICKNESS = 1;
    public static final float UI_SCALE_BASE = 1.0f;
    public static final int VERTICAL_SCROLL_BAR_WIDTH = 5;
    public static final int VERTICAL_SCROLL_BAR_HEIGHT = 40;
    public static final int HORIZONTAL_SCROLL_BAR_WIDTH = 40;
    public static final int HORIZONTAL_SCROLL_BAR_HEIGHT = 5;
    
    public static AdvancedButton applyDefaultButtonSkinTo(final AdvancedButton button) {
        button.setBackgroundColor(UIBase.ELEMENT_BACKGROUND_COLOR_IDLE, UIBase.ELEMENT_BACKGROUND_COLOR_HOVER, UIBase.ELEMENT_BORDER_COLOR_IDLE, UIBase.ELEMENT_BORDER_COLOR_HOVER, 1);
        return button;
    }
    
    public static float getUIScale() {
        final float uiScale = (float)FancyMenu.config.getOrDefault("uiscale", (Object)1.0f);
        final ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
        final double mcScale = sr.func_78325_e();
        return (float)(1.0 * (1.0 / mcScale) * uiScale);
    }
    
    public static void openScaledContextMenuAt(final FMContextMenu menu, final int x, final int y) {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null) {
            menu.openMenuAt((int)(x / getUIScale()), (int)(y / getUIScale()), (int)(s.field_146294_l / getUIScale()), (int)(s.field_146295_m / getUIScale()));
        }
    }
    
    public static void openScaledContextMenuAtMouse(final FMContextMenu menu) {
        openScaledContextMenuAt(menu, MouseInput.getMouseX(), MouseInput.getMouseY());
    }
    
    public static void renderScaledContextMenu(final FMContextMenu menu) {
        final GuiScreen s = Minecraft.func_71410_x().field_71462_r;
        if (s != null && menu != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(getUIScale(), getUIScale(), getUIScale());
            MouseInput.setRenderScale(getUIScale());
            final int mouseX = MouseInput.getMouseX();
            final int mouseY = MouseInput.getMouseY();
            MouseInput.resetRenderScale();
            menu.render(mouseX, mouseY, (int)(s.field_146294_l / getUIScale()), (int)(s.field_146295_m / getUIScale()));
            GlStateManager.func_179121_F();
        }
    }
    
    public static void renderListingDot(final int x, final int y, final Color color) {
        func_73734_a(x, y, x + 4, y + 4, color.getRGB());
    }
    
    public static void renderBorder(final int xMin, final int yMin, final int xMax, final int yMax, final int borderThickness, final Color borderColor, final boolean renderTop, final boolean renderLeft, final boolean renderRight, final boolean renderBottom) {
        if (renderTop) {
            func_73734_a(xMin, yMin, xMax, yMin + borderThickness, borderColor.getRGB());
        }
        if (renderLeft) {
            func_73734_a(xMin, yMin + borderThickness, xMin + borderThickness, yMax - borderThickness, borderColor.getRGB());
        }
        if (renderRight) {
            func_73734_a(xMax - borderThickness, yMin + borderThickness, xMax, yMax - borderThickness, borderColor.getRGB());
        }
        if (renderBottom) {
            func_73734_a(xMin, yMax - borderThickness, xMax, yMax, borderColor.getRGB());
        }
    }
    
    @Deprecated
    public static void colorizeButton(final AdvancedButton button) {
        applyDefaultButtonSkinTo(button);
    }
    
    @Deprecated
    public static Color getButtonIdleColor() {
        return UIBase.ELEMENT_BACKGROUND_COLOR_IDLE;
    }
    
    @Deprecated
    public static Color getButtonBorderIdleColor() {
        return UIBase.ELEMENT_BORDER_COLOR_IDLE;
    }
    
    @Deprecated
    public static Color getButtonHoverColor() {
        return UIBase.ELEMENT_BACKGROUND_COLOR_HOVER;
    }
    
    @Deprecated
    public static Color getButtonBorderHoverColor() {
        return UIBase.ELEMENT_BORDER_COLOR_HOVER;
    }
    
    static {
        SCROLL_GRABBER_IDLE_COLOR = new Color(89, 91, 93, 100);
        SCROLL_GRABBER_HOVER_COLOR = new Color(102, 104, 104, 100);
        SCREEN_BACKGROUND_COLOR = new Color(60, 63, 65);
        ELEMENT_BORDER_COLOR_IDLE = new Color(209, 194, 209);
        ELEMENT_BORDER_COLOR_HOVER = new Color(227, 211, 227);
        ELEMENT_BACKGROUND_COLOR_IDLE = new Color(71, 71, 71);
        ELEMENT_BACKGROUND_COLOR_HOVER = new Color(83, 156, 212);
        AREA_BACKGROUND_COLOR = new Color(43, 43, 43);
        ENTRY_COLOR_FOCUSED = new Color(50, 50, 50);
        SIDE_BAR_COLOR = new Color(49, 51, 53);
        TEXT_COLOR_RED_1 = new Color(237, 69, 69);
        TEXT_COLOR_ORANGE_1 = new Color(170, 130, 63);
        TEXT_COLOR_GRAY_1 = new Color(158, 170, 184);
        TEXT_COLOR_GREY_2 = new Color(91, 92, 94);
        TEXT_COLOR_GREY_3 = new Color(137, 147, 150);
        TEXT_COLOR_GREY_4 = new Color(206, 221, 237);
        LISTING_DOT_BLUE = new Color(62, 134, 160);
        LISTING_DOT_RED = new Color(173, 108, 121);
        LISTING_DOT_ORANGE = new Color(170, 130, 63);
    }
}
