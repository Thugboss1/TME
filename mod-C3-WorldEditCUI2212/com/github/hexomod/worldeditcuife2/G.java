// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public enum G
{
    LEFT(0), 
    RIGHT(1), 
    MIDDLE(2), 
    UNKNOWN(-1);
    
    private final int code;
    
    public static G a(final int code) {
        for (final G mouseButton : values()) {
            if (code == mouseButton.a()) {
                return mouseButton;
            }
        }
        return G.UNKNOWN;
    }
    
    private G(final int code) {
        this.code = code;
    }
    
    public int a() {
        return this.code;
    }
}
