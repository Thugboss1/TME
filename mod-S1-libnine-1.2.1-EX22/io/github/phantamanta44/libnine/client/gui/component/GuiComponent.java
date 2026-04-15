// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.client.gui.component;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import io.github.phantamanta44.libnine.util.render.GuiUtils;
import java.util.List;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiScreen;

public abstract class GuiComponent
{
    protected final int x;
    protected final int y;
    protected final int width;
    protected final int height;
    protected GuiScreen gui;
    
    public GuiComponent(final int x, final int y, final int width, final int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    public void setGui(final GuiScreen gui) {
        this.gui = gui;
    }
    
    public int getX() {
        return this.x;
    }
    
    public int getY() {
        return this.y;
    }
    
    public int getWidth() {
        return this.width;
    }
    
    public int getHeight() {
        return this.height;
    }
    
    protected void bindTexture(final ResourceLocation texture) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(texture);
    }
    
    protected void drawString(final String string, final int x, final int y, final int colour, final boolean shadow) {
        Minecraft.func_71410_x().field_71466_p.func_175065_a(string, (float)x, (float)y, colour, shadow);
    }
    
    protected void drawString(final String string, final int x, final int y, final int colour) {
        this.drawString(string, x, y, colour, false);
    }
    
    protected void drawTooltip(final String string, final int x, final int y) {
        this.gui.func_146279_a(string, x, y);
        RenderHelper.func_74520_c();
    }
    
    protected void drawTooltip(final List<String> lines, final int x, final int y) {
        this.gui.func_146283_a((List)lines, x, y);
        RenderHelper.func_74520_c();
    }
    
    protected boolean isMouseOver(final int mX, final int mY) {
        return GuiUtils.isMouseOver(this.x, this.y, this.width, this.height, mX, mY);
    }
    
    public abstract void render(final float p0, final int p1, final int p2, final boolean p3);
    
    public void renderTooltip(final float partialTicks, final int mX, final int mY) {
    }
    
    public boolean onClick(final int mX, final int mY, final int button, final boolean mouseOver) {
        return false;
    }
    
    public boolean onDrag(final int mX, final int mY, final int button, final long dragTime, final boolean mouseOver) {
        return false;
    }
    
    public boolean onKeyPress(final int keyCode, final char typed) {
        return false;
    }
    
    protected static void playClickSound() {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
    }
}
