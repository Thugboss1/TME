// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element;

import java.awt.Rectangle;
import net.minecraft.client.gui.FontRenderer;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.List;
import mekanism.client.gui.IGuiWrapper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class GuiElement
{
    public static final Minecraft mc;
    protected final ResourceLocation RESOURCE;
    protected final IGuiWrapper guiObj;
    protected final ResourceLocation defaultLocation;
    
    public GuiElement(final ResourceLocation resource, final IGuiWrapper gui, final ResourceLocation def) {
        this.RESOURCE = resource;
        this.guiObj = gui;
        this.defaultLocation = def;
    }
    
    public void displayTooltip(final String s, final int xAxis, final int yAxis) {
        this.guiObj.displayTooltip(s, xAxis, yAxis);
    }
    
    public void displayTooltips(final List<String> list, final int xAxis, final int yAxis) {
        this.guiObj.displayTooltips(list, xAxis, yAxis);
    }
    
    public void offsetX(final int xSize) {
        if (this.guiObj instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)this.guiObj;
            guiContainer.field_146999_f += xSize;
        }
    }
    
    public void offsetY(final int ySize) {
        if (this.guiObj instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)this.guiObj;
            guiContainer.field_147000_g += ySize;
        }
    }
    
    public void offsetLeft(final int guiLeft) {
        if (this.guiObj instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)this.guiObj;
            guiContainer.field_147003_i += guiLeft;
        }
    }
    
    public void offsetTop(final int guiTop) {
        if (this.guiObj instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)this.guiObj;
            guiContainer.field_147009_r += guiTop;
        }
    }
    
    public void renderScaledText(final String text, final int x, final int y, final int color, final int maxX) {
        final int length = this.getFontRenderer().func_78256_a(text);
        if (length <= maxX) {
            this.getFontRenderer().func_78276_b(text, x, y, color);
        }
        else {
            final float scale = maxX / (float)length;
            final float reverse = 1.0f / scale;
            final float yAdd = 4.0f - scale * 8.0f / 2.0f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(scale, scale, scale);
            this.getFontRenderer().func_78276_b(text, (int)(x * reverse), (int)(y * reverse + yAdd), color);
            GlStateManager.func_179121_F();
        }
        MekanismRenderer.resetColor();
    }
    
    public FontRenderer getFontRenderer() {
        return this.guiObj.getFont();
    }
    
    public void mouseClickMove(final int mouseX, final int mouseY, final int button, final long ticks) {
    }
    
    public void mouseReleased(final int x, final int y, final int type) {
    }
    
    public void mouseWheel(final int x, final int y, final int delta) {
    }
    
    public abstract Rectangle4i getBounds(final int p0, final int p1);
    
    public abstract void renderBackground(final int p0, final int p1, final int p2, final int p3);
    
    public abstract void renderForeground(final int p0, final int p1);
    
    public abstract void preMouseClicked(final int p0, final int p1, final int p2);
    
    public abstract void mouseClicked(final int p0, final int p1, final int p2);
    
    protected boolean inBounds(final int xAxis, final int yAxis) {
        return false;
    }
    
    static {
        mc = Minecraft.func_71410_x();
    }
    
    public static class Rectangle4i
    {
        public final int x;
        public final int y;
        public final int width;
        public final int height;
        
        public Rectangle4i(final int x, final int y, final int width, final int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
        
        public Rectangle toRectangle() {
            return new Rectangle(this.x, this.y, this.width, this.height);
        }
    }
    
    public interface IInfoHandler
    {
        List<String> getInfo();
    }
}
