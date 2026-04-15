// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public class AllSelector extends ThemeSelector
{
    public static final AllSelector INSTANCE;
    
    private AllSelector() {
    }
    
    @Override
    public boolean matches(final QuestObjectBase object) {
        return true;
    }
    
    @Override
    public ThemeSelectorType getType() {
        return ThemeSelectorType.ALL;
    }
    
    @Override
    public String toString() {
        return "*";
    }
    
    @Override
    public int hashCode() {
        return 42;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this;
    }
    
    static {
        INSTANCE = new AllSelector();
    }
}
