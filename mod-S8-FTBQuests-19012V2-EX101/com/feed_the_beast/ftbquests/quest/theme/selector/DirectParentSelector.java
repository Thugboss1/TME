// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.selector;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public class DirectParentSelector extends ThemeSelector
{
    public final ThemeSelector parent;
    public final ThemeSelector child;
    
    public DirectParentSelector(final ThemeSelector s, final ThemeSelector c) {
        this.parent = s;
        this.child = c;
    }
    
    @Override
    public boolean matches(final QuestObjectBase object) {
        if (!this.child.matches(object)) {
            return false;
        }
        final QuestObjectBase o = object.getQuestFile().getBase(object.getParentID());
        return o != null && this.parent.matches(o);
    }
    
    @Override
    public ThemeSelectorType getType() {
        return ThemeSelectorType.DIRECT_PARENT;
    }
    
    @Override
    public String toString() {
        return this.parent + ">" + this.child;
    }
    
    @Override
    public int hashCode() {
        return this.parent.hashCode() * 31 + this.child.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof DirectParentSelector) {
            final DirectParentSelector s = (DirectParentSelector)o;
            return this.parent.equals(s.parent) && this.child.equals(s.child);
        }
        return false;
    }
}
