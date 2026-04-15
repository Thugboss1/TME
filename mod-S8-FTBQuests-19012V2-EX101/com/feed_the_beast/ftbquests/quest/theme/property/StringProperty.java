// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.property;

public class StringProperty extends ThemeProperty<String>
{
    public StringProperty(final String n) {
        super(n);
    }
    
    @Override
    public String parse(final String string) {
        return string;
    }
}
