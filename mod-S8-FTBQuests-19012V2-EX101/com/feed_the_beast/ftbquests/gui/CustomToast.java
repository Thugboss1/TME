// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.gui.misc.SimpleToast;

public class CustomToast extends SimpleToast
{
    private String title;
    private Icon icon;
    private String description;
    
    public CustomToast(final String t, final Icon i, final String d) {
        this.title = t;
        this.icon = i;
        this.description = d;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public String getSubtitle() {
        return this.description;
    }
    
    public Icon getIcon() {
        return this.icon;
    }
}
