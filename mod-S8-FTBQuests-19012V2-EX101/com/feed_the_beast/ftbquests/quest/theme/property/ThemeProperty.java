// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme.property;

import com.feed_the_beast.ftbquests.quest.theme.QuestTheme;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import javax.annotation.Nullable;

public abstract class ThemeProperty<T>
{
    public final String name;
    
    public ThemeProperty(final String n) {
        this.name = n;
    }
    
    @Nullable
    public abstract T parse(final String p0);
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof ThemeProperty && this.name.equals(o.toString()));
    }
    
    public T get(@Nullable final QuestObjectBase object) {
        return QuestTheme.instance.get(this, object);
    }
    
    public T get() {
        return this.get(null);
    }
}
