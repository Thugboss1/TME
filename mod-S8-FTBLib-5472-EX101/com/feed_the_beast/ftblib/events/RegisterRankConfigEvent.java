// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events;

import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.RankConfigValueInfo;
import java.util.function.Consumer;

public class RegisterRankConfigEvent extends FTBLibEvent
{
    private final Consumer<RankConfigValueInfo> callback;
    
    public RegisterRankConfigEvent(final Consumer<RankConfigValueInfo> c) {
        this.callback = c;
    }
    
    public void register(final RankConfigValueInfo info) {
        this.callback.accept(info);
    }
    
    public RankConfigValueInfo register(final String id, final ConfigValue defaultPlayerValue, final ConfigValue defaultOPValue) {
        final RankConfigValueInfo info = new RankConfigValueInfo(id, defaultPlayerValue, defaultOPValue);
        this.register(info);
        return info;
    }
    
    public RankConfigValueInfo register(final String id, final ConfigValue defaultValue) {
        final RankConfigValueInfo info = new RankConfigValueInfo(id, defaultValue, null);
        this.register(info);
        return info;
    }
}
