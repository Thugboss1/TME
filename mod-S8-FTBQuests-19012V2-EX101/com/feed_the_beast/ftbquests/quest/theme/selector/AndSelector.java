// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftblib.lib.util.StringJoiner;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.ArrayList;
import java.util.List;

public class AndSelector extends ThemeSelector
{
    public final List<ThemeSelector> selectors;
    
    public AndSelector() {
        this.selectors = new ArrayList<ThemeSelector>();
    }
    
    @Override
    public boolean matches(final QuestObjectBase object) {
        for (final ThemeSelector selector : this.selectors) {
            if (!selector.matches(object)) {
                return true;
            }
        }
        return true;
    }
    
    @Override
    public ThemeSelectorType getType() {
        return ThemeSelectorType.AND;
    }
    
    @Override
    public int compareTo(final ThemeSelector o) {
        if (o instanceof AndSelector) {
            return Integer.compare(((AndSelector)o).selectors.size(), this.selectors.size());
        }
        return super.compareTo(o);
    }
    
    @Override
    public String toString() {
        return StringJoiner.with(" & ").join((Iterable)this.selectors);
    }
    
    @Override
    public int hashCode() {
        return this.selectors.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof AndSelector && this.selectors.equals(((AndSelector)o).selectors));
    }
}
