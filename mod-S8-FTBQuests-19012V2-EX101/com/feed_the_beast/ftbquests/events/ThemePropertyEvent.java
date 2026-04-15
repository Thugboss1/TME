// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.events;

import com.feed_the_beast.ftbquests.quest.theme.property.ThemeProperty;
import java.util.Map;

public class ThemePropertyEvent extends FTBQuestsEvent
{
    private final Map<String, ThemeProperty> map;
    
    public ThemePropertyEvent(final Map<String, ThemeProperty> m) {
        this.map = m;
    }
    
    public void register(final ThemeProperty property) {
        this.map.put(property.name, property);
    }
}
