// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.renderer.GlStateManager;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.inventory.Container;
import io.github.phantamanta44.libnine.gui.L9Container;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponentManager;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiContainer;

public class L9GuiContainer extends GuiContainer implements IScreenDrawable
{
    protected final int sizeX;
    protected final int sizeY;
    @Nullable
    private final ResourceLocation bg;
    private final GuiComponentManager components;
    private int posX;
    private int posY;
    private float partialTicks;
    
    public L9GuiContainer(final L9Container container, @Nullable final ResourceLocation bg, final int sizeX, final int sizeY) {
        super((Container)container);
        this.bg = bg;
        this.field_146999_f = sizeX;
        this.sizeX = sizeX;
        this.field_147000_g = sizeY;
        this.sizeY = sizeY;
        this.components = new GuiComponentManager((GuiScreen)this);
    }
    
    public L9GuiContainer(final L9Container container, @Nullable final ResourceLocation bg) {
        this(container, bg, 176, 166);
    }
    
    public L9GuiContainer(final L9Container container) {
        this(container, null);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.posX = (this.field_146294_l - this.sizeX) / 2;
        this.posY = (this.field_146295_m - this.sizeY) / 2;
    }
    
    public int getOffsetX() {
        return this.posX;
    }
    
    public int getOffsetY() {
        return this.posY;
    }
    
    public void addComponent(final GuiComponent comp) {
        this.components.register(comp);
    }
    
    public void func_73863_a(final int mX, final int mY, final float partialTicks) {
        super.func_73863_a(mX, mY, partialTicks);
        this.func_191948_b(mX, mY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mX, final int mY) {
        this.drawBackground(this.partialTicks = partialTicks, mX - this.posX, mY - this.posY);
    }
    
    protected void func_146979_b(final int mX, final int mY) {
        this.drawForeground(this.partialTicks, mX - this.posX, mY - this.posY);
        this.components.draw(this.partialTicks, mX - this.posX, mY - this.posY);
        this.drawOverlay(this.partialTicks, mX - this.posX, mY - this.posY);
    }
    
    public void drawBackground(final float partialTicks, final int mX, final int mY) {
        this.func_146276_q_();
        if (this.bg != null) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.field_146297_k.field_71446_o.func_110577_a(this.bg);
            this.func_73729_b(this.posX, this.posY, 0, 0, this.sizeX, this.sizeY);
        }
    }
    
    public void drawForeground(final float partialTicks, final int mX, final int mY) {
        this.drawPlayerInventoryName();
    }
    
    public void drawOverlay(final float partialTicks, final int mX, final int mY) {
    }
    
    protected void drawContainerName(final String name) {
        this.field_146289_q.func_78276_b(name, 8, 6, 4210752);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
    }
    
    protected void drawPlayerInventoryName() {
        this.field_146289_q.func_78276_b(I18n.func_74838_a("container.inventory"), 8, this.field_147000_g - 96 + 2, 4210752);
    }
    
    protected void drawString(final String string, final int x, final int y, final int colour, final boolean shadow) {
        Minecraft.func_71410_x().field_71466_p.func_175065_a(string, (float)x, (float)y, colour, shadow);
    }
    
    protected void drawString(final String string, final int x, final int y, final int colour) {
        this.drawString(string, x, y, colour, false);
    }
    
    protected void drawTooltip(final String string, final int x, final int y) {
        this.func_146279_a(string, x, y);
        RenderHelper.func_74520_c();
    }
    
    protected void drawTooltip(final List<String> lines, final int x, final int y) {
        this.func_146283_a((List)lines, x, y);
        RenderHelper.func_74520_c();
    }
    
    protected void func_73864_a(final int mX, final int mY, final int button) throws IOException {
        if (this.components.handleMouseClick(mX - this.posX, mY - this.posY, button)) {
            super.func_73864_a(mX, mY, button);
        }
    }
    
    protected void func_146273_a(final int mX, final int mY, final int button, final long dragTime) {
        if (this.components.handleMouseDrag(mX - this.posX, mY - this.posY, button, dragTime)) {
            super.func_146273_a(mX, mY, button, dragTime);
        }
    }
    
    protected void func_73869_a(final char typed, final int keyCode) throws IOException {
        if (this.components.handleKeyTyped(typed, keyCode)) {
            super.func_73869_a(typed, keyCode);
        }
    }
}
