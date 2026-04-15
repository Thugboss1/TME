// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;

public class TypeSelector extends ThemeSelector
{
    public final QuestObjectType type;
    
    public TypeSelector(final QuestObjectType t) {
        this.type = t;
    }
    
    @Override
    public boolean matches(final QuestObjectBase object) {
        return object.getObjectType() == this.type;
    }
    
    @Override
    public ThemeSelectorType getType() {
        return ThemeSelectorType.TYPE;
    }
    
    @Override
    public int compareTo(final ThemeSelector o) {
        if (o instanceof TypeSelector) {
            return ((TypeSelector)o).type.compareTo(this.type);
        }
        return super.compareTo(o);
    }
    
    @Override
    public String toString() {
        return this.type.getId();
    }
    
    @Override
    public int hashCode() {
        return this.type.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof TypeSelector && this.type == ((TypeSelector)o).type);
    }
}
