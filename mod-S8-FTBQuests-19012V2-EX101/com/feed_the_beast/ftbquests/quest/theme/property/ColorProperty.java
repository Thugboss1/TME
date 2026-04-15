// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.property;

import com.feed_the_beast.ftblib.lib.icon.Color4I;

public class ColorProperty extends ThemeProperty<Color4I>
{
    public ColorProperty(final String n) {
        super(n);
    }
    
    @Override
    public Color4I parse(final String string) {
        return Color4I.fromString(string);
    }
}
