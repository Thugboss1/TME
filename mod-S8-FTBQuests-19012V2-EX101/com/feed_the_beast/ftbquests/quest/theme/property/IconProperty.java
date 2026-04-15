// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.property;

import com.feed_the_beast.ftblib.lib.icon.Icon;

public class IconProperty extends ThemeProperty<Icon>
{
    public final Icon builtin;
    
    public IconProperty(final String n, final Icon b) {
        super(n);
        this.builtin = b;
    }
    
    public IconProperty(final String n) {
        this(n, (Icon)Icon.EMPTY);
    }
    
    @Override
    public Icon parse(final String string) {
        if (string.equals("builtin")) {
            return this.builtin;
        }
        return Icon.getIcon(string);
    }
}
