// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.util.IWithID;

public enum RewardAutoClaim implements IWithID
{
    DEFAULT("default"), 
    DISABLED("disabled"), 
    ENABLED("enabled"), 
    NO_TOAST("no_toast"), 
    INVISIBLE("invisible");
    
    public static final NameMap<RewardAutoClaim> NAME_MAP;
    public static final NameMap<RewardAutoClaim> NAME_MAP_NO_DEFAULT;
    private String id;
    
    private RewardAutoClaim(final String s) {
        this.id = s;
    }
    
    public String getId() {
        return this.id;
    }
    
    static {
        NAME_MAP = NameMap.createWithBaseTranslationKey((Object)RewardAutoClaim.DEFAULT, "ftbquests.reward.autoclaim", (Object[])values());
        NAME_MAP_NO_DEFAULT = NameMap.createWithBaseTranslationKey((Object)RewardAutoClaim.DISABLED, "ftbquests.reward.autoclaim", (Object[])new RewardAutoClaim[] { RewardAutoClaim.DISABLED, RewardAutoClaim.ENABLED, RewardAutoClaim.NO_TOAST, RewardAutoClaim.INVISIBLE });
    }
}
