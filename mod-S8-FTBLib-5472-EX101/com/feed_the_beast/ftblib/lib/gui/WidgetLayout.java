// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import java.util.Iterator;

@FunctionalInterface
public interface WidgetLayout
{
    public static final WidgetLayout NONE = panel -> 0;
    public static final WidgetLayout VERTICAL = new Vertical(0, 0, 0);
    public static final WidgetLayout HORIZONTAL = new Horizontal(0, 0, 0);
    
    int align(final Panel p0);
    
    public static class Vertical implements WidgetLayout
    {
        private final int pre;
        private final int spacing;
        private final int post;
        
        public Vertical(final int _pre, final int _spacing, final int _post) {
            this.pre = _pre;
            this.spacing = _spacing;
            this.post = _post;
        }
        
        @Override
        public int align(final Panel panel) {
            int i = this.pre;
            if (!panel.widgets.isEmpty()) {
                for (final Widget widget : panel.widgets) {
                    widget.setY(i);
                    i += widget.height + this.spacing;
                }
                i -= this.spacing;
            }
            return i + this.post;
        }
    }
    
    public static class Horizontal implements WidgetLayout
    {
        private final int pre;
        private final int spacing;
        private final int post;
        
        public Horizontal(final int _pre, final int _spacing, final int _post) {
            this.pre = _pre;
            this.spacing = _spacing;
            this.post = _post;
        }
        
        @Override
        public int align(final Panel panel) {
            int i = this.pre;
            if (!panel.widgets.isEmpty()) {
                for (final Widget widget : panel.widgets) {
                    widget.setX(i);
                    i += widget.width + this.spacing;
                }
                i -= this.spacing;
            }
            return i + this.post;
        }
    }
}
