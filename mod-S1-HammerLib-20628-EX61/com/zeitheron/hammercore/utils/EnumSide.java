// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

public enum EnumSide
{
    CLIENT, 
    SERVER, 
    UNIVERSAL;
    
    public boolean isServer() {
        return !this.isClient() || this == EnumSide.UNIVERSAL;
    }
    
    public boolean isClient() {
        return this == EnumSide.CLIENT || this == EnumSide.UNIVERSAL;
    }
    
    public boolean sideEqual(final EnumSide side) {
        return side == this || side == EnumSide.UNIVERSAL || this == EnumSide.UNIVERSAL;
    }
}
