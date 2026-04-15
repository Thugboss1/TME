// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables;

import net.minecraftforge.fml.relauncher.Side;

public enum NetworkDirection
{
    CLIENT_TO_SERVER(false, true), 
    SERVER_TO_CLIENT(true, false), 
    BOTH(true, true), 
    NONE(false, false);
    
    private final boolean s2c;
    private final boolean c2s;
    
    private NetworkDirection(final boolean s2c, final boolean c2s) {
        this.s2c = s2c;
        this.c2s = c2s;
    }
    
    public boolean serverToClient() {
        return this.s2c;
    }
    
    public boolean clientToServer() {
        return this.c2s;
    }
    
    public boolean allowedTo(final Side side) {
        return (side == Side.CLIENT && this.s2c) || (side == Side.SERVER && this.c2s);
    }
    
    public boolean allowedFrom(final Side side) {
        return (side == Side.SERVER && this.s2c) || (side == Side.CLIENT && this.c2s);
    }
}
