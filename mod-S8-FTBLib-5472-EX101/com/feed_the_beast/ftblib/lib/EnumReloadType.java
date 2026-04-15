// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib;

public enum EnumReloadType
{
    CREATED(false), 
    RELOAD_COMMAND(true);
    
    private final boolean command;
    
    private EnumReloadType(final boolean b) {
        this.command = b;
    }
    
    public boolean command() {
        return this.command;
    }
}
