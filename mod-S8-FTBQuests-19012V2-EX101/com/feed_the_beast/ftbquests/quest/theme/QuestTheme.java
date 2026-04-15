// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme;

import java.util.Iterator;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperty;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;

public class QuestTheme
{
    public static QuestTheme instance;
    public static QuestObjectBase currentObject;
    public final List<SelectorProperties> selectors;
    private final Map<QuestObjectPropertyKey, Object> cache;
    private final Map<String, Object> defaultCache;
    public SelectorProperties defaults;
    
    public QuestTheme() {
        this.selectors = new ArrayList<SelectorProperties>();
        this.cache = new HashMap<QuestObjectPropertyKey, Object>();
        this.defaultCache = new HashMap<String, Object>();
    }
    
    public void clearCache() {
        this.cache.clear();
        this.defaultCache.clear();
    }
    
    public <T> T get(final ThemeProperty<T> property) {
        T cachedValue = (T)this.defaultCache.get(property.name);
        if (cachedValue != null) {
            return cachedValue;
        }
        final String value = this.defaults.properties.get(property.name);
        if (value != null) {
            cachedValue = property.parse(this.replaceVariables(value, 0));
            if (cachedValue != null) {
                this.defaultCache.put(property.name, cachedValue);
                return cachedValue;
            }
        }
        throw new NullPointerException("Property " + property.name + " doesn't have a default value!");
    }
    
    public <T> T get(final ThemeProperty<T> property, @Nullable QuestObjectBase object) {
        if (object == null) {
            object = QuestTheme.currentObject;
        }
        if (object == null) {
            return this.get(property);
        }
        final QuestObjectPropertyKey key = new QuestObjectPropertyKey(property.name, object.id);
        T cachedValue = (T)this.cache.get(key);
        if (cachedValue != null) {
            return cachedValue;
        }
        QuestObjectBase o = object;
        do {
            for (final SelectorProperties selectorProperties : this.selectors) {
                if (selectorProperties.selector.matches(o)) {
                    final String value = selectorProperties.properties.get(property.name);
                    if (value == null) {
                        continue;
                    }
                    cachedValue = property.parse(this.replaceVariables(value, 0));
                    if (cachedValue != null) {
                        this.cache.put(key, cachedValue);
                        return cachedValue;
                    }
                    continue;
                }
            }
            o = o.getQuestFile().getBase(o.getParentID());
        } while (o != null);
        return this.get(property);
    }
    
    public String replaceVariables(String value, final int iteration) {
        if (iteration >= 30) {
            return value;
        }
        final String original = value;
        for (final String k : this.defaults.properties.keySet()) {
            value = value.replace("{{" + k + "}}", this.defaults.properties.get(k));
        }
        return original.equals(value) ? value : this.replaceVariables(value, iteration + 1);
    }
    
    private static class QuestObjectPropertyKey
    {
        private final String property;
        private final int object;
        
        private QuestObjectPropertyKey(final String p, final int o) {
            this.property = p;
            this.object = o;
        }
        
        @Override
        public int hashCode() {
            return this.property.hashCode() * 31 + this.object;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o instanceof QuestObjectPropertyKey) {
                final QuestObjectPropertyKey key = (QuestObjectPropertyKey)o;
                return this.object == key.object && this.property.equals(key.property);
            }
            return false;
        }
    }
}
