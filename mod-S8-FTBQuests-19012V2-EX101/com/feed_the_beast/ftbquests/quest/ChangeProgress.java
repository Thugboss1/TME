// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import com.feed_the_beast.ftblib.lib.config.EnumTristate;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.util.IWithID;

public enum ChangeProgress implements IWithID
{
    RESET("reset", true, false), 
    RESET_DEPS("reset_deps", true, true), 
    COMPLETE("complete", false, false), 
    COMPLETE_DEPS("complete_deps", false, true);
    
    public static final NameMap<ChangeProgress> NAME_MAP;
    public static boolean sendUpdates;
    public static EnumTristate sendNotifications;
    private final String id;
    public final boolean reset;
    public final boolean complete;
    public final boolean dependencies;
    
    private ChangeProgress(final String n, final boolean r, final boolean d) {
        this.id = n;
        this.reset = r;
        this.complete = !r;
        this.dependencies = d;
    }
    
    public String getId() {
        return this.id;
    }
    
    @Override
    public String toString() {
        return this.id;
    }
    
    static {
        NAME_MAP = NameMap.create((Object)ChangeProgress.RESET, (Object[])values());
        ChangeProgress.sendUpdates = true;
        ChangeProgress.sendNotifications = EnumTristate.DEFAULT;
    }
}
