// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import com.feed_the_beast.ftblib.lib.gui.Widget;
import com.feed_the_beast.ftblib.lib.gui.Panel;
import com.feed_the_beast.ftblib.lib.gui.WidgetLayout;

public class CompactGridLayout implements WidgetLayout
{
    public static final int[][] LAYOUTS;
    public final int size;
    
    public CompactGridLayout(final int s) {
        this.size = s;
    }
    
    @Override
    public int align(final Panel panel) {
        final int s = panel.widgets.size();
        if (s <= 0) {
            return 0;
        }
        if (s > CompactGridLayout.LAYOUTS.length) {
            for (int i = 0; i < s; ++i) {
                panel.widgets.get(i).setPosAndSize(i % 4 * this.size, i / 4 * this.size, this.size, this.size);
            }
            return s / 4 * this.size;
        }
        final int[] layout = CompactGridLayout.LAYOUTS[s - 1];
        int m = 0;
        for (final int v : layout) {
            m = Math.max(m, v);
        }
        int off = 0;
        for (int l = 0; l < layout.length; ++l) {
            final int o = (layout[l] % 2 == m % 2) ? 0 : (this.size / 2);
            for (int j = 0; j < layout[l]; ++j) {
                panel.widgets.get(off + j).setPosAndSize(o + j * this.size, l * this.size, this.size, this.size);
            }
            off += layout[l];
        }
        return layout.length * this.size;
    }
    
    static {
        LAYOUTS = new int[][] { { 1 }, { 2 }, { 3 }, { 4 }, { 3, 2 }, { 3, 3 }, { 4, 3 }, { 4, 4 }, { 3, 3, 3 }, { 3, 4, 3 }, { 4, 3, 4 }, { 4, 4, 4 }, { 4, 3, 3, 3 }, { 3, 4, 4, 3 }, { 4, 4, 4, 3 }, { 4, 4, 4, 4 } };
    }
}
