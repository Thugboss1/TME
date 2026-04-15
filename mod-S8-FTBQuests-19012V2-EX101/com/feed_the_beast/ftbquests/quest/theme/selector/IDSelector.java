// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public class IDSelector extends ThemeSelector
{
    public final int id;
    
    public IDSelector(final int i) {
        this.id = i;
    }
    
    @Override
    public boolean matches(final QuestObjectBase object) {
        return object.id == this.id;
    }
    
    @Override
    public ThemeSelectorType getType() {
        return ThemeSelectorType.ID;
    }
    
    @Override
    public String toString() {
        return QuestObjectBase.getCodeString(this.id);
    }
    
    @Override
    public int hashCode() {
        return this.id;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof IDSelector && this.id == ((IDSelector)o).id);
    }
}
