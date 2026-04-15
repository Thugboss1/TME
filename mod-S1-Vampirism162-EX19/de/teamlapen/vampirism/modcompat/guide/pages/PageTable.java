// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.guide.pages;

import de.teamlapen.lib.lib.util.UtilLib;
import java.util.ArrayList;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import java.util.List;
import amerifrance.guideapi.api.impl.Page;

public class PageTable extends Page
{
    private List<String[]> lines;
    private int[] width;
    private String headline;
    
    private PageTable(final List<String[]> lines, final int[] width, final String headline) {
        this.lines = lines;
        this.width = width;
        this.headline = headline;
    }
    
    @SideOnly(Side.CLIENT)
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        fontRendererObj.func_78264_a(true);
        final int charWidth = fontRendererObj.func_78263_a(' ');
        int y = guiTop + 12;
        int x = guiLeft + 39;
        if (this.headline != null) {
            fontRendererObj.func_78276_b("§l" + this.headline, x, y, 0);
            y += fontRendererObj.field_78288_b;
        }
        this.drawLine((float)x, (float)(y + fontRendererObj.field_78288_b), x + guiBase.xSize * 3.0f / 5.0f, (float)(y + fontRendererObj.field_78288_b), guiBase.publicZLevel);
        for (final String[] l : this.lines) {
            x = guiLeft + 39;
            for (int i = 0; i < l.length; ++i) {
                final int mw = this.width[i] * charWidth;
                final int aw = fontRendererObj.func_78256_a(l[i]);
                final int dw = (mw - aw) / 2;
                fontRendererObj.func_78276_b(l[i], x + dw, y, 0);
                x += mw;
            }
            y += fontRendererObj.field_78288_b;
        }
        fontRendererObj.func_78264_a(false);
    }
    
    protected void drawLine(final float x1, final float y1, final float x2, final float y2, final float publicZLevel) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179090_x();
        GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_187441_d(2.0f);
        GlStateManager.func_187447_r(1);
        GlStateManager.func_187435_e(x1, y1, publicZLevel);
        GlStateManager.func_187435_e(x2, y2, publicZLevel);
        GlStateManager.func_187437_J();
        GlStateManager.func_179098_w();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
    
    public static class Builder
    {
        int columns;
        List<String[]> lines;
        String headline;
        
        public Builder(final int columns) {
            this.columns = columns;
            this.lines = new ArrayList<String[]>();
        }
        
        public Builder addLine(final Object... objects) {
            if (objects.length != this.columns) {
                throw new IllegalArgumentException("Every added line as to contain one String for every column");
            }
            final String[] l = new String[objects.length];
            for (int i = 0; i < objects.length; ++i) {
                l[i] = String.valueOf(objects[i]);
            }
            this.lines.add(l);
            return this;
        }
        
        public Builder addUnlocLine(final String... strings) {
            final String[] loc = new String[strings.length];
            for (int i = 0; i < strings.length; ++i) {
                loc[i] = UtilLib.translate(strings[i]);
            }
            return this.addLine((Object[])loc);
        }
        
        public PageTable build() {
            final int[] width = new int[this.columns];
            for (int i = 0; i < this.columns; ++i) {
                int max = 0;
                for (final String[] s : this.lines) {
                    final int w = s[i].length();
                    if (w > max) {
                        max = w;
                    }
                }
                width[i] = max;
            }
            return new PageTable(this.lines, width, this.headline, null);
        }
        
        public Builder setHeadline(final String s) {
            this.headline = s;
            return this;
        }
    }
}
