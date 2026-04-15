// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public class NotSelector extends ThemeSelector
{
    public final ThemeSelector selector;
    
    public NotSelector(final ThemeSelector s) {
        this.selector = s;
    }
    
    @Override
    public boolean matches(final QuestObjectBase object) {
        return !this.selector.matches(object);
    }
    
    @Override
    public ThemeSelectorType getType() {
        return ThemeSelectorType.NOT;
    }
    
    @Override
    public int compareTo(final ThemeSelector o) {
        if (o instanceof NotSelector) {
            return ((NotSelector)o).selector.compareTo(this.selector);
        }
        return super.compareTo(o);
    }
    
    @Override
    public String toString() {
        return "!" + this.selector;
    }
    
    @Override
    public int hashCode() {
        return -this.selector.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof NotSelector && this.selector.equals(((NotSelector)o).selector));
    }
}
