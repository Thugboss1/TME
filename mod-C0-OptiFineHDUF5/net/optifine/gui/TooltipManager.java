// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import java.awt.Rectangle;
import java.util.Arrays;
import java.util.List;

public class TooltipManager
{
    private blk guiScreen;
    private TooltipProvider tooltipProvider;
    private int lastMouseX;
    private int lastMouseY;
    private long mouseStillTime;
    
    public TooltipManager(final blk guiScreen, final TooltipProvider tooltipProvider) {
        this.lastMouseX = 0;
        this.lastMouseY = 0;
        this.mouseStillTime = 0L;
        this.guiScreen = guiScreen;
        this.tooltipProvider = tooltipProvider;
    }
    
    public void drawTooltips(final int x, final int y, final List buttonList) {
        if (Math.abs(x - this.lastMouseX) > 5 || Math.abs(y - this.lastMouseY) > 5) {
            this.lastMouseX = x;
            this.lastMouseY = y;
            this.mouseStillTime = System.currentTimeMillis();
            return;
        }
        final int activateDelay = 700;
        if (System.currentTimeMillis() < this.mouseStillTime + activateDelay) {
            return;
        }
        final bja btn = GuiScreenOF.getSelectedButton(x, y, buttonList);
        if (btn == null) {
            return;
        }
        final Rectangle rect = this.tooltipProvider.getTooltipBounds(this.guiScreen, x, y);
        String[] lines = this.tooltipProvider.getTooltipLines(btn, rect.width);
        if (lines == null) {
            return;
        }
        if (lines.length > 8) {
            lines = Arrays.copyOf(lines, 8);
            final StringBuilder sb = new StringBuilder();
            final String[] array = lines;
            final int n = lines.length - 1;
            array[n] = sb.append(array[n]).append(" ...").toString();
        }
        if (this.tooltipProvider.isRenderBorder()) {
            final int colBorder = -528449408;
            this.drawRectBorder(rect.x, rect.y, rect.x + rect.width, rect.y + rect.height, colBorder);
        }
        bir.a(rect.x, rect.y, rect.x + rect.width, rect.y + rect.height, -536870912);
        for (int i = 0; i < lines.length; ++i) {
            final String line = lines[i];
            int col = 14540253;
            if (line.endsWith("!")) {
                col = 16719904;
            }
            final bip fontRenderer = bib.z().k;
            fontRenderer.a(line, (float)(rect.x + 5), (float)(rect.y + 5 + i * 11), col);
        }
    }
    
    private void drawRectBorder(final int x1, final int y1, final int x2, final int y2, final int col) {
        bir.a(x1, y1 - 1, x2, y1, col);
        bir.a(x1, y2, x2, y2 + 1, col);
        bir.a(x1 - 1, y1, x1, y2, col);
        bir.a(x2, y1, x2 + 1, y2, col);
    }
}
