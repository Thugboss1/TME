// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.util.IWithID;

public enum DependencyRequirement implements IWithID
{
    ALL_COMPLETED("all_completed", false, true), 
    ONE_COMPLETED("one_completed", true, true), 
    ALL_STARTED("all_started", false, false), 
    ONE_STARTED("one_started", true, false);
    
    public static final NameMap<DependencyRequirement> NAME_MAP;
    private final String id;
    public final boolean one;
    public final boolean completed;
    
    private DependencyRequirement(final String s, final boolean o, final boolean c) {
        this.id = s;
        this.one = o;
        this.completed = c;
    }
    
    public String getId() {
        return this.id;
    }
    
    static {
        NAME_MAP = NameMap.createWithBaseTranslationKey((Object)DependencyRequirement.ALL_COMPLETED, "ftbquests.quest.dependency_requirement", (Object[])values());
    }
}
