// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import com.feed_the_beast.ftblib.lib.util.IWithID;

public enum NumberMode implements IWithID
{
    EQUAL("=="), 
    NOT("!="), 
    GREATER_THAN(">"), 
    GREATER_THAN_OR_EQUAL(">="), 
    LESS_THAN("<"), 
    LESS_THAN_OR_EQUAL("<=");
    
    public static final NameMap<NumberMode> NAME_MAP;
    private final String name;
    
    private NumberMode(final String s) {
        this.name = s;
    }
    
    public String getId() {
        return this.name;
    }
    
    public boolean check(final int a, final int b) {
        switch (this) {
            case EQUAL: {
                return a == b;
            }
            case NOT: {
                return a != b;
            }
            case GREATER_THAN: {
                return a > b;
            }
            case GREATER_THAN_OR_EQUAL: {
                return a >= b;
            }
            case LESS_THAN: {
                return a < b;
            }
            case LESS_THAN_OR_EQUAL: {
                return a <= b;
            }
            default: {
                return false;
            }
        }
    }
    
    static {
        NAME_MAP = NameMap.create((Object)NumberMode.GREATER_THAN_OR_EQUAL, (Object[])values());
    }
}
