// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import javax.annotation.Nullable;
import net.minecraft.client.gui.ScaledResolution;
import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import java.util.List;

public class Widget implements IGuiWrapper
{
    public Panel parent;
    public int posX;
    public int posY;
    public int width;
    public int height;
    protected boolean isMouseOver;
    
    public Widget(final Panel p) {
        this.parent = p;
    }
    
    @Override
    public GuiBase getGui() {
        return this.parent.getGui();
    }
    
    public void setX(final int v) {
        this.posX = v;
    }
    
    public void setY(final int v) {
        this.posY = v;
    }
    
    public void setWidth(final int v) {
        this.width = Math.max(v, 0);
    }
    
    public void setHeight(final int v) {
        this.height = Math.max(v, 0);
    }
    
    public final void setPos(final int x, final int y) {
        this.setX(x);
        this.setY(y);
    }
    
    public final void setSize(final int w, final int h) {
        this.setWidth(w);
        this.setHeight(h);
    }
    
    public final Widget setPosAndSize(final int x, final int y, final int w, final int h) {
        this.setX(x);
        this.setY(y);
        this.setWidth(w);
        this.setHeight(h);
        return this;
    }
    
    public int getX() {
        return this.parent.getX() + this.posX;
    }
    
    public int getY() {
        return this.parent.getY() + this.posY;
    }
    
    public boolean collidesWith(final int x, final int y, final int w, final int h) {
        final int ay = this.getY();
        if (ay >= y + h || ay + this.height <= y) {
            return false;
        }
        final int ax = this.getX();
        return ax < x + w && ax + this.width > x;
    }
    
    public boolean isEnabled() {
        return true;
    }
    
    public boolean shouldDraw() {
        return true;
    }
    
    public String getTitle() {
        return "";
    }
    
    public WidgetType getWidgetType() {
        return WidgetType.mouseOver(this.isMouseOver());
    }
    
    public void addMouseOverText(final List<String> list) {
        final String title = this.getTitle();
        if (!title.isEmpty()) {
            list.add(title);
        }
    }
    
    public final boolean isMouseOver() {
        return this.isMouseOver;
    }
    
    public boolean checkMouseOver(final int mouseX, final int mouseY) {
        if (this.parent == null) {
            return true;
        }
        if (!this.parent.isMouseOver()) {
            return false;
        }
        final int ax = this.getX();
        final int ay = this.getY();
        return mouseX >= ax && mouseY >= ay && mouseX < ax + this.width && mouseY < ay + this.height;
    }
    
    public void updateMouseOver(final int mouseX, final int mouseY) {
        this.isMouseOver = this.checkMouseOver(mouseX, mouseY);
    }
    
    public boolean shouldAddMouseOverText() {
        return this.isEnabled() && this.isMouseOver();
    }
    
    public void draw(final Theme theme, final int x, final int y, final int w, final int h) {
    }
    
    public boolean mousePressed(final MouseButton button) {
        return false;
    }
    
    public void mouseReleased(final MouseButton button) {
    }
    
    public boolean mouseScrolled(final int scroll) {
        return false;
    }
    
    public boolean keyPressed(final int key, final char keyChar) {
        return false;
    }
    
    public void keyReleased(final int key) {
    }
    
    public ScaledResolution getScreen() {
        return this.parent.getScreen();
    }
    
    public int getMouseX() {
        return this.parent.getMouseX();
    }
    
    public int getMouseY() {
        return this.parent.getMouseY();
    }
    
    public float getPartialTicks() {
        return this.parent.getPartialTicks();
    }
    
    public boolean handleClick(final String scheme, final String path) {
        return this.parent.handleClick(scheme, path);
    }
    
    public final boolean handleClick(final String click) {
        final int index = click.indexOf(58);
        if (index == -1) {
            return this.handleClick("", click);
        }
        return this.handleClick(click.substring(0, index), click.substring(index + 1));
    }
    
    public void onClosed() {
    }
    
    @Nullable
    public Object getIngredientUnderMouse() {
        return null;
    }
    
    public boolean isGhostIngredientTarget(final Object ingredient) {
        return false;
    }
    
    public void acceptGhostIngredient(final Object ingredient) {
    }
    
    public static boolean isMouseButtonDown(final MouseButton button) {
        return Mouse.isButtonDown(button.id);
    }
    
    public static boolean isKeyDown(final int key) {
        return Keyboard.isKeyDown(key);
    }
    
    public static String getClipboardString() {
        return GuiScreen.func_146277_j();
    }
    
    public static void setClipboardString(final String string) {
        GuiScreen.func_146275_d(string);
    }
    
    public static boolean isShiftKeyDown() {
        return GuiScreen.func_146272_n();
    }
    
    public static boolean isCtrlKeyDown() {
        return GuiScreen.func_146271_m();
    }
    
    public static boolean isAltKeyDown() {
        return GuiScreen.func_175283_s();
    }
    
    public static boolean isKeyComboCtrlX(final int key) {
        return GuiScreen.func_175277_d(key);
    }
    
    public static boolean isKeyComboCtrlV(final int key) {
        return GuiScreen.func_175279_e(key);
    }
    
    public static boolean isKeyComboCtrlC(final int key) {
        return GuiScreen.func_175280_f(key);
    }
    
    public static boolean isKeyComboCtrlA(final int key) {
        return GuiScreen.func_175278_g(key);
    }
    
    public void tick() {
    }
    
    @Override
    public String toString() {
        String s = this.getClass().getSimpleName();
        if (s.isEmpty()) {
            s = this.getClass().getSuperclass().getSimpleName();
        }
        return s;
    }
}
