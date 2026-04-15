// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip.own.inf;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.tile.tooltip.ProgressBar;
import com.zeitheron.hammercore.tile.tooltip.own.IRenderableInfo;

public class ProgressBarTooltipInfo implements IRenderableInfo
{
    public ProgressBar bar;
    
    public ProgressBarTooltipInfo(final ProgressBar bar) {
        this.bar = bar;
    }
    
    @Override
    public int getWidth() {
        return 101;
    }
    
    @Override
    public int getHeight() {
        return 12;
    }
    
    @Override
    public void render(final float x, final float y, final float partialTime) {
        GL11.glPushMatrix();
        GL11.glTranslatef(x, y, 0.0f);
        Gui.func_73734_a(0, 0, 101, 12, this.bar.borderColor);
        Gui.func_73734_a(1, 1, 100, 11, this.bar.backgroundColor);
        final int fill = 1 + this.bar.getProgressPercent();
        Gui.func_73734_a(1, 1, fill, 11, this.bar.filledMainColor);
        for (int j = 0; j < fill; j += 2) {
            Gui.func_73734_a(1 + j, 1, 2 + j, 11, this.bar.filledAlternateColor);
        }
        Minecraft.func_71410_x().field_71466_p.func_175065_a(((this.bar.prefix != null) ? this.bar.prefix : "") + ((this.bar.suffix != null) ? this.bar.suffix : ""), 3.0f, 2.0f, 16777215, true);
        GL11.glPopMatrix();
    }
}
