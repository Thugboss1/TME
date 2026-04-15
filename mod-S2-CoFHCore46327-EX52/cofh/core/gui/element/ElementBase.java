// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import java.io.IOException;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ResourceLocation;
import cofh.core.gui.GuiContainerCore;

public abstract class ElementBase
{
    protected GuiContainerCore gui;
    protected ResourceLocation texture;
    private FontRenderer fontRenderer;
    protected int posX;
    protected int posY;
    protected int sizeX;
    protected int sizeY;
    protected int texW;
    protected int texH;
    protected String name;
    private boolean visible;
    private boolean enabled;
    
    public ElementBase(final GuiContainerCore gui, final int posX, final int posY) {
        this.texW = 256;
        this.texH = 256;
        this.visible = true;
        this.enabled = true;
        this.gui = gui;
        this.posX = posX;
        this.posY = posY;
    }
    
    public ElementBase(final GuiContainerCore gui, final int posX, final int posY, final int width, final int height) {
        this.texW = 256;
        this.texH = 256;
        this.visible = true;
        this.enabled = true;
        this.gui = gui;
        this.posX = posX;
        this.posY = posY;
        this.sizeX = width;
        this.sizeY = height;
    }
    
    public ElementBase setName(final String name) {
        this.name = name;
        return this;
    }
    
    public ElementBase setPosition(final int posX, final int posY) {
        this.posX = posX;
        this.posY = posY;
        return this;
    }
    
    public ElementBase setSize(final int sizeX, final int sizeY) {
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        return this;
    }
    
    public ElementBase setTexture(final String texture, final int texW, final int texH) {
        this.texture = new ResourceLocation(texture);
        this.texW = texW;
        this.texH = texH;
        return this;
    }
    
    public final ElementBase setVisible(final boolean visible) {
        this.visible = visible;
        return this;
    }
    
    public boolean isVisible() {
        return this.visible;
    }
    
    public final ElementBase setEnabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void update(final int mouseX, final int mouseY) {
        this.update();
    }
    
    public void update() {
    }
    
    public abstract void drawBackground(final int p0, final int p1, final float p2);
    
    public abstract void drawForeground(final int p0, final int p1);
    
    public void addTooltip(final List<String> list) {
    }
    
    public void drawModalRect(final int x, final int y, final int width, final int height, final int color) {
        this.gui.drawSizedModalRect(x, y, width, height, color);
    }
    
    public void drawStencil(final int xStart, final int yStart, final int xEnd, final int yEnd, final int flag) {
        GlStateManager.func_179090_x();
        GL11.glStencilFunc(519, flag, flag);
        GL11.glStencilOp(0, 0, 7681);
        GL11.glStencilMask(flag);
        GlStateManager.func_179135_a(false, false, false, false);
        GlStateManager.func_179132_a(false);
        GL11.glClearStencil(0);
        GlStateManager.func_179086_m(1024);
        final BufferBuilder buffer = Tessellator.func_178181_a().func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        buffer.func_181662_b((double)xStart, (double)yEnd, 0.0).func_181675_d();
        buffer.func_181662_b((double)xEnd, (double)yEnd, 0.0).func_181675_d();
        buffer.func_181662_b((double)xEnd, (double)yStart, 0.0).func_181675_d();
        buffer.func_181662_b((double)xStart, (double)yStart, 0.0).func_181675_d();
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179098_w();
        GL11.glStencilFunc(514, flag, flag);
        GL11.glStencilMask(0);
        GlStateManager.func_179135_a(true, true, true, true);
        GlStateManager.func_179132_a(true);
    }
    
    public void drawTexturedModalRect(final int x, final int y, final int u, final int v, final int width, final int height) {
        this.gui.drawSizedTexturedModalRect(x, y, u, v, width, height, (float)this.texW, (float)this.texH);
    }
    
    public void drawCenteredString(final FontRenderer fontRenderer, final String text, final int x, final int y, final int color) {
        fontRenderer.func_175063_a(text, (float)(x - fontRenderer.func_78256_a(text) / 2), (float)y, color);
    }
    
    public boolean onMousePressed(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        return false;
    }
    
    public void onMouseReleased(final int mouseX, final int mouseY) {
    }
    
    public boolean onMouseWheel(final int mouseX, final int mouseY, final int movement) {
        return false;
    }
    
    public boolean onKeyTyped(final char characterTyped, final int keyPressed) {
        return false;
    }
    
    public boolean intersectsWith(final int mouseX, final int mouseY) {
        return mouseX >= this.posX && mouseX < this.posX + this.sizeX && mouseY >= this.posY && mouseY < this.posY + this.sizeY;
    }
    
    public FontRenderer getFontRenderer() {
        return (this.fontRenderer == null) ? this.gui.getFontRenderer() : this.fontRenderer;
    }
    
    public ElementBase setFontRenderer(final FontRenderer renderer) {
        this.fontRenderer = renderer;
        return this;
    }
    
    public final String getName() {
        return this.name;
    }
    
    public final GuiContainerCore getContainerScreen() {
        return this.gui;
    }
    
    public final int getPosY() {
        return this.posY;
    }
    
    public final int getPosX() {
        return this.posX;
    }
    
    public final int getHeight() {
        return this.sizeY;
    }
    
    public final int getWidth() {
        return this.sizeX;
    }
}
