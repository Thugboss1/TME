// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public abstract class ThemeSelector implements Comparable<ThemeSelector>
{
    public abstract boolean matches(final QuestObjectBase p0);
    
    public abstract ThemeSelectorType getType();
    
    @Override
    public int compareTo(final ThemeSelector o) {
        return this.getType().compareTo(o.getType());
    }
}
