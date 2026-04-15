// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.theme;

import java.util.LinkedHashMap;
import java.util.Map;
import com.feed_the_beast.ftbquests.quest.theme.selector.ThemeSelector;

public class SelectorProperties implements Comparable<SelectorProperties>
{
    public final ThemeSelector selector;
    public final Map<String, String> properties;
    
    public SelectorProperties(final ThemeSelector s) {
        this.selector = s;
        this.properties = new LinkedHashMap<String, String>();
    }
    
    @Override
    public int compareTo(final SelectorProperties o) {
        return this.selector.compareTo(o.selector);
    }
}
