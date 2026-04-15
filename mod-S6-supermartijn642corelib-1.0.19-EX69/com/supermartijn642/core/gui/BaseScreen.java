// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import com.supermartijn642.core.ClientUtils;
import com.supermartijn642.core.gui.widget.TextFieldWidget;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import java.io.IOException;
import com.supermartijn642.core.gui.widget.IHoverTextWidget;
import net.minecraft.client.renderer.GlStateManager;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import java.util.LinkedList;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.ITextComponent;
import com.supermartijn642.core.gui.widget.ITickableWidget;
import com.supermartijn642.core.gui.widget.Widget;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;

public abstract class BaseScreen extends GuiScreen
{
    private static final ResourceLocation BACKGROUND_TEXTURE;
    private final List<Widget> widgets;
    private final List<ITickableWidget> tickableWidgets;
    protected ITextComponent title;
    protected FontRenderer font;
    
    protected BaseScreen(final ITextComponent title) {
        this.widgets = new LinkedList<Widget>();
        this.tickableWidgets = new LinkedList<ITickableWidget>();
        this.title = title;
    }
    
    protected abstract float sizeX();
    
    protected abstract float sizeY();
    
    protected float left() {
        return (this.field_146294_l - this.sizeX()) / 2.0f;
    }
    
    protected float top() {
        return (this.field_146295_m - this.sizeY()) / 2.0f;
    }
    
    public void func_146280_a(final Minecraft mc, final int width, final int height) {
        super.func_146280_a(mc, width, height);
        this.font = this.field_146289_q;
    }
    
    public void func_73866_w_() {
        this.widgets.clear();
        this.tickableWidgets.clear();
        this.addWidgets();
    }
    
    protected abstract void addWidgets();
    
    protected <T extends Widget> T addWidget(final T widget) {
        this.widgets.add(widget);
        if (widget instanceof ITickableWidget) {
            this.tickableWidgets.add((ITickableWidget)widget);
        }
        return widget;
    }
    
    protected <T extends Widget> T removeWidget(final T widget) {
        this.widgets.remove(widget);
        if (widget instanceof ITickableWidget) {
            this.tickableWidgets.remove(widget);
        }
        return widget;
    }
    
    public void func_73876_c() {
        this.tick();
    }
    
    public void tick() {
        for (final Widget widget : this.widgets) {
            if (widget instanceof ITickableWidget) {
                ((ITickableWidget)widget).tick();
            }
        }
    }
    
    public void func_73863_a(int mouseX, int mouseY, final float partialTicks) {
        this.func_146276_q_();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(this.left(), this.top(), 0.0f);
        mouseX -= (int)this.left();
        mouseY -= (int)this.top();
        this.renderBackground(mouseX, mouseY);
        this.render(mouseX, mouseY);
        for (final Widget widget : this.widgets) {
            widget.blitOffset = this.field_73735_i;
            widget.wasHovered = widget.hovered;
            widget.hovered = (mouseX > widget.x && mouseX < widget.x + widget.width && mouseY > widget.y && mouseY < widget.y + widget.height);
            widget.render(mouseX, mouseY, partialTicks);
            widget.narrate();
        }
        this.renderForeground(mouseX, mouseY);
        for (final Widget widget : this.widgets) {
            if (widget instanceof IHoverTextWidget && widget.isHovered()) {
                final ITextComponent text = ((IHoverTextWidget)widget).getHoverText();
                if (text == null) {
                    continue;
                }
                this.func_146279_a(text.func_150254_d(), mouseX, mouseY);
            }
        }
        this.renderTooltips(mouseX, mouseY);
        GlStateManager.func_179121_F();
    }
    
    protected void renderBackground(final int mouseX, final int mouseY) {
    }
    
    protected void render(final int mouseX, final int mouseY) {
    }
    
    protected void renderForeground(final int mouseX, final int mouseY) {
    }
    
    protected void renderTooltips(final int mouseX, final int mouseY) {
    }
    
    protected void drawScreenBackground(final float x, final float y, final float width, final float height) {
        ScreenUtils.drawScreenBackground(x, y, width, height);
    }
    
    protected void drawScreenBackground() {
        ScreenUtils.drawScreenBackground(0.0f, 0.0f, this.sizeX(), this.sizeY());
    }
    
    public boolean func_73868_f() {
        return this.isPauseScreen();
    }
    
    public boolean isPauseScreen() {
        return false;
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) {
        this.mouseClicked(mouseX, mouseY, mouseButton);
    }
    
    public boolean mouseClicked(double mouseX, double mouseY, final int button) {
        mouseX -= this.left();
        mouseY -= this.top();
        this.onMousePress((int)mouseX, (int)mouseY, button);
        for (final Widget widget : this.widgets) {
            widget.mouseClicked((int)mouseX, (int)mouseY, button);
        }
        try {
            super.func_73864_a((int)mouseX, (int)mouseY, button);
        }
        catch (final IOException ex) {}
        return false;
    }
    
    protected void onMousePress(final int mouseX, final int mouseY, final int button) {
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int button) {
        this.mouseReleased(mouseX, mouseY, button);
    }
    
    public boolean mouseReleased(double mouseX, double mouseY, final int button) {
        mouseX -= this.left();
        mouseY -= this.top();
        this.onMouseRelease((int)mouseX, (int)mouseY, button);
        for (final Widget widget : this.widgets) {
            widget.mouseReleased((int)mouseX, (int)mouseY, button);
        }
        super.func_146286_b((int)mouseX, (int)mouseY, button);
        return false;
    }
    
    protected void onMouseRelease(final int mouseX, final int mouseY, final int button) {
    }
    
    public void func_146274_d() throws IOException {
        super.func_146274_d();
        final int mouseX = Mouse.getEventX() * this.field_146294_l / this.field_146297_k.field_71443_c - (int)this.left();
        final int mouseY = this.field_146295_m - Mouse.getEventY() * this.field_146295_m / this.field_146297_k.field_71440_d - 1 - (int)this.top();
        final int scroll = Mouse.getEventDWheel() / 120;
        if (scroll != 0) {
            this.mouseScrolled(mouseX, mouseY, scroll);
        }
    }
    
    public boolean mouseScrolled(final double mouseX, final double mouseY, final double delta) {
        this.onMouseScroll((int)mouseX, (int)mouseY, delta);
        for (final Widget widget : this.widgets) {
            widget.mouseScrolled((int)mouseX, (int)mouseY, delta);
        }
        return false;
    }
    
    protected void onMouseScroll(final int mouseX, final int mouseY, final double scroll) {
    }
    
    public void func_146282_l() throws IOException {
        if (Keyboard.getEventKeyState()) {
            if (Keyboard.getEventCharacter() >= ' ') {
                super.func_146282_l();
            }
            if (!this.keyPressed(Keyboard.getEventKey())) {
                super.func_146282_l();
            }
        }
        else if (!this.keyReleased(Keyboard.getEventKey())) {
            super.func_146282_l();
        }
    }
    
    public boolean keyPressed(final int keyCode) {
        boolean handled = false;
        for (final Widget widget : this.widgets) {
            if (widget instanceof TextFieldWidget && ((TextFieldWidget)widget).canWrite()) {
                handled = true;
            }
            widget.keyPressed(keyCode);
        }
        if (handled) {
            return true;
        }
        if (keyCode == 1 || ClientUtils.getMinecraft().field_71474_y.field_151445_Q.isActiveAndMatches(keyCode)) {
            this.closeScreen();
            return true;
        }
        return false;
    }
    
    public boolean keyReleased(final int keyCode) {
        for (final Widget widget : this.widgets) {
            widget.keyReleased(keyCode);
        }
        return false;
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) {
        this.charTyped(typedChar);
    }
    
    public boolean charTyped(final char c) {
        for (final Widget widget : this.widgets) {
            widget.charTyped(c);
        }
        return false;
    }
    
    protected void closeScreen() {
        ClientUtils.closeScreen();
    }
    
    static {
        BACKGROUND_TEXTURE = new ResourceLocation("supermartijn642corelib", "textures/gui/background.png");
    }
}
