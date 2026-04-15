// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.io.pipelib;

public enum FlowSide
{
    CLIENT, 
    SERVER;
    
    public boolean isServer() {
        return this == FlowSide.SERVER;
    }
    
    public boolean isClient() {
        return this == FlowSide.CLIENT;
    }
}
