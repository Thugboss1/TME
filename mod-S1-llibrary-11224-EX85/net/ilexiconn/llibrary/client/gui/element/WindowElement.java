// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.client.renderer.GlStateManager;
import java.util.ArrayList;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class WindowElement<T extends IElementGUI> extends Element<T>
{
    private String name;
    private float dragOffsetX;
    private float dragOffsetY;
    private boolean isDragging;
    private boolean hasCloseButton;
    private List<Element<T>> elementList;
    
    public WindowElement(final T gui, final String name, final int width, final int height) {
        this(gui, name, width, height, gui.getWidth() / 2 - width / 2, gui.getHeight() / 2 - height / 2, true);
    }
    
    public WindowElement(final T gui, final String name, final int width, final int height, final boolean hasCloseButton) {
        this(gui, name, width, height, gui.getWidth() / 2 - width / 2, gui.getHeight() / 2 - height / 2, hasCloseButton);
    }
    
    public WindowElement(final T handler, final String name, final int width, final int height, final int posX, final int posY, final boolean hasCloseButton) {
        super(handler, (float)posX, (float)posY, width, height);
        this.elementList = new ArrayList<Element<T>>();
        this.name = name;
        this.hasCloseButton = hasCloseButton;
        if (hasCloseButton) {
            this.addElement(new ButtonElement<T>(this.gui, "x", (float)(this.getWidth() - 14), 0.0f, 14, 14, v -> {
                this.gui.removeElement(this);
                return Boolean.valueOf(true);
            }).withColorScheme(ButtonElement.CLOSE));
        }
    }
    
    public void addElement(final Element<T> element) {
        element.withParent(this);
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        GlStateManager.func_179094_E();
        this.startScissor();
        this.drawRectangle(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), LLibrary.CONFIG.getPrimaryColor());
        this.drawRectangle(this.getPosX(), this.getPosY(), this.getWidth(), 14.0, LLibrary.CONFIG.getAccentColor());
        final FontRenderer fontRenderer = this.gui.getFontRenderer();
        fontRenderer.func_175065_a(this.name, this.getPosX() + 2.0f, this.getPosY() + 3.0f, LLibrary.CONFIG.getTextColor(), false);
        for (final Element<T> element : this.elementList) {
            element.render(mouseX, mouseY, partialTicks);
        }
        GlStateManager.func_179121_F();
        this.endScissor();
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (button != 0 || !this.isSelected(mouseX, mouseY)) {
            return false;
        }
        if (mouseY < this.getPosY() + 14.0f) {
            this.dragOffsetX = mouseX - this.getPosX();
            this.dragOffsetY = mouseY - this.getPosY();
            this.isDragging = true;
            this.gui.sendElementToFront(this);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean mouseDragged(final float mouseX, final float mouseY, final int button, final long timeSinceClick) {
        if (this.isDragging) {
            this.setPosX(Math.min(Math.max(mouseX - this.dragOffsetX, 0.0f), (float)(this.gui.getWidth() - this.getWidth())));
            this.setPosY(Math.min(Math.max(mouseY - this.dragOffsetY, 0.0f), (float)(this.gui.getHeight() - this.getHeight())));
            return true;
        }
        return false;
    }
    
    @Override
    public boolean mouseReleased(final float mouseX, final float mouseY, final int button) {
        return this.isDragging = false;
    }
    
    @Override
    public boolean keyPressed(final char character, final int keyCode) {
        return false;
    }
}
