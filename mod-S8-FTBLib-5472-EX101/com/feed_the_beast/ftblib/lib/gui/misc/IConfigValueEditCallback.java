// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import com.feed_the_beast.ftblib.lib.config.ConfigValue;

@FunctionalInterface
public interface IConfigValueEditCallback
{
    void onCallback(final ConfigValue p0, final boolean p1);
}
