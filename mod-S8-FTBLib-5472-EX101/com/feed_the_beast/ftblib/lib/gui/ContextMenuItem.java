// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui;

import com.feed_the_beast.ftblib.lib.util.misc.MouseButton;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import java.util.List;
import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import java.util.function.BooleanSupplier;

public class ContextMenuItem implements Comparable<ContextMenuItem>
{
    public static final ContextMenuItem SEPARATOR;
    public static final BooleanSupplier TRUE;
    public static final BooleanSupplier FALSE;
    public String title;
    public Icon icon;
    public Runnable callback;
    public BooleanSupplier enabled;
    public String yesNoText;
    public boolean closeMenu;
    
    public ContextMenuItem(final String t, final Icon i, @Nullable final Runnable c) {
        this.enabled = ContextMenuItem.TRUE;
        this.yesNoText = "";
        this.closeMenu = true;
        this.title = t;
        this.icon = i;
        this.callback = c;
    }
    
    public void addMouseOverText(final List<String> list) {
    }
    
    public void drawIcon(final Theme theme, final int x, final int y, final int w, final int h) {
        this.icon.draw(x, y, w, h);
    }
    
    public ContextMenuItem setEnabled(final boolean v) {
        return this.setEnabled(v ? ContextMenuItem.TRUE : ContextMenuItem.FALSE);
    }
    
    public ContextMenuItem setEnabled(final BooleanSupplier v) {
        this.enabled = v;
        return this;
    }
    
    public ContextMenuItem setYesNo(final String s) {
        this.yesNoText = s;
        return this;
    }
    
    public ContextMenuItem setCloseMenu(final boolean v) {
        this.closeMenu = v;
        return this;
    }
    
    public Widget createWidget(final ContextMenu panel) {
        return new ContextMenu.CButton(panel, this);
    }
    
    @Override
    public int compareTo(final ContextMenuItem o) {
        return StringUtils.unformatted(this.title).compareToIgnoreCase(StringUtils.unformatted(o.title));
    }
    
    public void onClicked(final Panel panel, final MouseButton button) {
        if (this.closeMenu) {
            panel.getGui().closeContextMenu();
        }
        this.callback.run();
    }
    
    static {
        SEPARATOR = new ContextMenuItem("", Icon.EMPTY, () -> {}) {
            @Override
            public Widget createWidget(final ContextMenu panel) {
                return new ContextMenu.CSeperator(panel);
            }
        };
        TRUE = (() -> true);
        FALSE = (() -> false);
    }
}
