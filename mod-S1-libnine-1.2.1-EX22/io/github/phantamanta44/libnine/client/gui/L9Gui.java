// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponent;
import io.github.phantamanta44.libnine.client.gui.component.GuiComponentManager;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;

public class L9Gui extends GuiScreen implements IScreenDrawable
{
    protected final int sizeX;
    protected final int sizeY;
    @Nullable
    private final ResourceLocation bg;
    private final GuiComponentManager components;
    private int posX;
    private int posY;
    
    public L9Gui(@Nullable final ResourceLocation bg, final int sizeX, final int sizeY) {
        this.bg = bg;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.components = new GuiComponentManager(this);
    }
    
    public L9Gui(@Nullable final ResourceLocation bg) {
        this(bg, 176, 166);
    }
    
    public L9Gui() {
        this(null);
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
        this.drawBackground(partialTicks, mX - this.posX, mY - this.posY);
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        super.func_73863_a(mX, mY, partialTicks);
        RenderHelper.func_74520_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)this.posX, (float)this.posY, 0.0f);
        GlStateManager.func_179091_B();
        RenderHelper.func_74518_a();
        this.drawForeground(partialTicks, mX - this.posX, mY - this.posY);
        this.components.draw(partialTicks, mX - this.posX, mY - this.posY);
        this.drawOverlay(partialTicks, mX - this.posX, mY - this.posY);
        GlStateManager.func_179121_F();
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        RenderHelper.func_74519_b();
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
    }
    
    public void drawOverlay(final float partialTicks, final int mX, final int mY) {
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
