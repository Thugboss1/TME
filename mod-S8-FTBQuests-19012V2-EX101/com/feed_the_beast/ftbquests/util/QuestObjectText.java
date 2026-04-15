// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import java.util.Collections;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import java.util.Map;

public final class QuestObjectText
{
    public static final QuestObjectText NONE;
    private final Map<String, String[]> text;
    
    public QuestObjectText(final Map<String, String[]> t) {
        this.text = t;
    }
    
    public String[] getStringArray(final String key) {
        final String[] array = this.text.get(key);
        return (array == null) ? StringUtils.EMPTY_ARRAY : array;
    }
    
    public String getString(final String key) {
        final String[] array = this.getStringArray(key);
        return (array.length == 0) ? "" : array[0];
    }
    
    static {
        NONE = new QuestObjectText(Collections.emptyMap());
    }
}
