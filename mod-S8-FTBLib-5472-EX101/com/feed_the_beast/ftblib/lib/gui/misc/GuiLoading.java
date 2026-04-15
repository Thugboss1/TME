// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import com.feed_the_beast.ftblib.lib.gui.Theme;
import com.feed_the_beast.ftblib.lib.gui.GuiBase;

public class GuiLoading extends GuiBase
{
    private boolean startedLoading;
    private boolean isLoading;
    private String title;
    public float timer;
    
    public GuiLoading() {
        this("");
    }
    
    public GuiLoading(final String t) {
        this.startedLoading = false;
        this.isLoading = true;
        this.setSize(128, 128);
        this.title = t;
    }
    
    @Override
    public void addWidgets() {
    }
    
    @Override
    public void drawBackground(final Theme theme, final int x, final int y, final int w, final int h) {
        if (!this.startedLoading) {
            this.startLoading();
            this.startedLoading = true;
        }
        if (this.isLoading()) {
            GuiHelper.drawHollowRect(x + this.width / 2 - 48, y + this.height / 2 - 8, 96, 16, Color4I.WHITE, true);
            int x2 = x + this.width / 2 - 48;
            int y2 = y + this.height / 2 - 8;
            int w2 = 96;
            int h2 = 16;
            Color4I col = Color4I.WHITE;
            GlStateManager.func_179090_x();
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            GuiHelper.addRectToBuffer(buffer, x2, y2 + 1, 1, h2 - 2, col);
            GuiHelper.addRectToBuffer(buffer, x2 + w2 - 1, y2 + 1, 1, h2 - 2, col);
            GuiHelper.addRectToBuffer(buffer, x2 + 1, y2, w2 - 2, 1, col);
            GuiHelper.addRectToBuffer(buffer, x2 + 1, y2 + h2 - 1, w2 - 2, 1, col);
            ++x2;
            ++y2;
            w2 -= 2;
            h2 -= 2;
            this.timer += Minecraft.func_71410_x().func_193989_ak();
            this.timer %= h2 * 2.0f;
            for (int oy = 0; oy < h2; ++oy) {
                for (int ox = 0; ox < w2; ++ox) {
                    final int index = ox + oy + (int)this.timer;
                    if (index % (h2 * 2) < h2) {
                        col = Color4I.WHITE.withAlpha(200 - index % h2 * 9);
                        GuiHelper.addRectToBuffer(buffer, x2 + ox, y2 + oy, 1, 1, col);
                    }
                }
            }
            tessellator.func_78381_a();
            GlStateManager.func_179098_w();
            final String s = this.getTitle();
            if (!s.isEmpty()) {
                final String[] s2 = s.split("\n");
                for (int i = 0; i < s2.length; ++i) {
                    theme.drawString(s2[i], x + this.width / 2, y - 26 + i * 12, 4);
                }
            }
        }
        else {
            this.closeGui();
            this.finishLoading();
        }
    }
    
    @Override
    public synchronized String getTitle() {
        return this.title;
    }
    
    public synchronized void setTitle(final String s) {
        this.title = s;
    }
    
    public synchronized void setFinished() {
        this.isLoading = false;
    }
    
    public void startLoading() {
    }
    
    public synchronized boolean isLoading() {
        return this.isLoading;
    }
    
    public void finishLoading() {
    }
}
