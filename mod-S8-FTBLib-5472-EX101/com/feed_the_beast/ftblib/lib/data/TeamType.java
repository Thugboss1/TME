// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import net.minecraft.util.IStringSerializable;

public enum TeamType implements IStringSerializable
{
    PLAYER("player", true, false, true, false), 
    SERVER("server", false, true, true, false), 
    SERVER_NO_SAVE("server_no_save", false, true, false, false), 
    NONE("none", false, false, false, true);
    
    private final String name;
    public final boolean isPlayer;
    public final boolean isServer;
    public final boolean save;
    public final boolean isNone;
    public static final NameMap<TeamType> NAME_MAP;
    
    private TeamType(final String n, final boolean p, final boolean s, final boolean sv, final boolean nn) {
        this.name = n;
        this.isPlayer = p;
        this.isServer = s;
        this.save = sv;
        this.isNone = nn;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    static {
        NAME_MAP = NameMap.create(TeamType.PLAYER, values());
    }
}
