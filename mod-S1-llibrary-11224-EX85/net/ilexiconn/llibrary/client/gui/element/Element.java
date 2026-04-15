// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.ilexiconn.llibrary.LLibrary;
import net.minecraft.client.gui.ScaledResolution;
import net.ilexiconn.llibrary.client.ClientProxy;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import java.awt.geom.RectangularShape;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import net.ilexiconn.llibrary.client.gui.element.color.ColorScheme;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Element<T extends IElementGUI>
{
    public static final ColorScheme DEFAULT;
    protected final T gui;
    private Element<T> parent;
    private List<Element<T>> children;
    private ColorScheme colorScheme;
    private float posX;
    private float posY;
    private int width;
    private int height;
    private boolean enabled;
    private boolean visible;
    
    public Element(final T gui, final float posX, final float posY, final int width, final int height) {
        this.children = new ArrayList<Element<T>>();
        this.colorScheme = Element.DEFAULT;
        this.enabled = true;
        this.visible = true;
        this.gui = gui;
        this.posX = posX;
        this.posY = posY;
        this.width = width;
        this.height = height;
    }
    
    public void init() {
    }
    
    public void update() {
    }
    
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
    }
    
    public void dispose() {
    }
    
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        return this.isSelected(mouseX, mouseY);
    }
    
    public boolean mouseDragged(final float mouseX, final float mouseY, final int button, final long timeSinceClick) {
        return this.isSelected(mouseX, mouseY);
    }
    
    public boolean mouseReleased(final float mouseX, final float mouseY, final int button) {
        return this.isSelected(mouseX, mouseY);
    }
    
    public boolean keyPressed(final char character, final int key) {
        return false;
    }
    
    public boolean mouseScrolled(final float mouseX, final float mouseY, final int amount) {
        if (this.isSelected(mouseX, mouseY)) {
            for (final Element<T> child : this.getChildren()) {
                if (child instanceof ScrollbarElement) {
                    ((ScrollbarElement)child).setScrollVelocity(((ScrollbarElement)child).getScrollVelocity() + amount / 120.0f * 0.5f);
                    return true;
                }
            }
        }
        return false;
    }
    
    protected boolean isSelected(final float mouseX, final float mouseY) {
        return this.gui.isElementOnTop(this) && mouseX >= this.getPosX() && mouseY >= this.getPosY() && mouseX < this.getPosX() + this.getWidth() && mouseY < this.getPosY() + this.getHeight();
    }
    
    protected boolean isSelected(final RectangularShape rectangle, final float mouseX, final float mouseY) {
        return mouseX >= rectangle.getMinX() && mouseY >= rectangle.getMinY() && mouseX < rectangle.getMaxX() && mouseY < rectangle.getMaxY();
    }
    
    public Element<T> withParent(final Element<T> parent) {
        if (this.parent != null) {
            this.parent.children.remove(this);
        }
        this.parent = parent;
        if (this.parent != null && !this.parent.children.contains(this)) {
            this.parent.children.add(this);
        }
        this.children.clear();
        this.init();
        return this;
    }
    
    public Element<T> withColorScheme(final ColorScheme colorScheme) {
        this.colorScheme = colorScheme;
        return this;
    }
    
    public Element<T> getParent() {
        return this.parent;
    }
    
    public List<Element<T>> getChildren() {
        return this.children;
    }
    
    public ColorScheme getColorScheme() {
        return this.colorScheme;
    }
    
    public float getPosX() {
        return this.posX + ((this.getParent() != null) ? this.getParent().getPosX() : 0.0f);
    }
    
    public Element<T> setPosX(final float posX) {
        this.posX = posX;
        return this;
    }
    
    public float getPosY() {
        return this.posY + ((this.getParent() != null) ? this.getParent().getPosY() : 0.0f);
    }
    
    public Element<T> setPosY(final float posY) {
        this.posY = posY;
        return this;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public Element<T> setWidth(final int width) {
        this.width = width;
        return this;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    public Element<T> setHeight(final int height) {
        this.height = height;
        return this;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public Element<T> setEnabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    public Element<T> setVisible(final boolean visible) {
        this.visible = visible;
        return this;
    }
    
    public void renderChildren(final float mouseX, final float mouseY, final float partialTicks) {
        if (this.isVisible()) {
            this.render(mouseX, mouseY, partialTicks);
            for (final Element<T> child : this.children) {
                child.renderChildren(mouseX, mouseY, partialTicks);
            }
        }
    }
    
    protected void drawRectangle(final double x, final double y, final double width, final double height, final int color) {
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        final float a = (color >> 24 & 0xFF) / 255.0f;
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder BufferBuilder = tessellator.func_178180_c();
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        BufferBuilder.func_181662_b(x, y + height, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        BufferBuilder.func_181662_b(x + width, y + height, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        BufferBuilder.func_181662_b(x + width, y, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        BufferBuilder.func_181662_b(x, y, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
    }
    
    protected void drawRectangle(final RectangularShape rectangle, final int color) {
        this.drawRectangle(rectangle.getMinX(), rectangle.getMinY(), rectangle.getWidth(), rectangle.getHeight(), color);
    }
    
    protected void drawTexturedRectangle(final double x, final double y, final double width, final double height, final int color) {
        GlStateManager.func_179098_w();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        final float a = (color >> 24 & 0xFF) / 255.0f;
        final float r = (color >> 16 & 0xFF) / 255.0f;
        final float g = (color >> 8 & 0xFF) / 255.0f;
        final float b = (color & 0xFF) / 255.0f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder BufferBuilder = tessellator.func_178180_c();
        BufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
        BufferBuilder.func_181662_b(x, y + height, 0.0).func_187315_a(0.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        BufferBuilder.func_181662_b(x + width, y + height, 0.0).func_187315_a(1.0, 1.0).func_181666_a(r, g, b, a).func_181675_d();
        BufferBuilder.func_181662_b(x + width, y, 0.0).func_187315_a(1.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        BufferBuilder.func_181662_b(x, y, 0.0).func_187315_a(0.0, 0.0).func_181666_a(r, g, b, a).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        GlStateManager.func_179090_x();
    }
    
    protected void drawTexturedRectangle(final RectangularShape rectangle, final int color) {
        this.drawTexturedRectangle(rectangle.getMinX(), rectangle.getMinY(), rectangle.getWidth(), rectangle.getHeight(), color);
    }
    
    protected void drawOutline(final double x, final double y, final double width, final double height, final int color, final double outlineSize) {
        this.drawRectangle(x, y, width - outlineSize, outlineSize, color);
        this.drawRectangle(x + width - outlineSize, y, outlineSize, height - outlineSize, color);
        this.drawRectangle(x, y + height - outlineSize, width, outlineSize, color);
        this.drawRectangle(x, y, outlineSize, height - outlineSize, color);
    }
    
    protected void drawOutline(final RectangularShape rectangle, final int color, final double outlineSize) {
        this.drawOutline(rectangle.getMinX(), rectangle.getMinY(), rectangle.getWidth(), rectangle.getHeight(), color, outlineSize);
    }
    
    protected void startScissor() {
        GL11.glEnable(3089);
        final float scaleFactor = (float)new ScaledResolution(ClientProxy.MINECRAFT).func_78325_e();
        GL11.glScissor((int)(this.posX * scaleFactor), (int)((this.gui.getHeight() - (this.posY + this.height)) * scaleFactor), (int)(this.width * scaleFactor), (int)(this.height * scaleFactor));
    }
    
    protected void endScissor() {
        GL11.glDisable(3089);
    }
    
    static {
        DEFAULT = ColorScheme.create(() -> LLibrary.CONFIG.getPrimaryColor(), () -> LLibrary.CONFIG.getSecondaryColor());
    }
}
