// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public class TagSelector extends ThemeSelector
{
    public final String tag;
    
    public TagSelector(final String t) {
        this.tag = t;
    }
    
    @Override
    public boolean matches(final QuestObjectBase quest) {
        return quest.hasTag(this.tag);
    }
    
    @Override
    public ThemeSelectorType getType() {
        return ThemeSelectorType.TAG;
    }
    
    @Override
    public String toString() {
        return "#" + this.tag;
    }
    
    @Override
    public int hashCode() {
        return this.tag.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof TagSelector && this.tag.equals(((TagSelector)o).tag));
    }
}
