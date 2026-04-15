// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import com.feed_the_beast.ftblib.lib.config.ConfigLong;

public interface ISingleLongValueTask
{
    ConfigLong getDefaultValue();
    
    void setValue(final long p0);
}
