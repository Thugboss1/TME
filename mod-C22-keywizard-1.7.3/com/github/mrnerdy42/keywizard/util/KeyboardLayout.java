// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard.util;

public enum KeyboardLayout
{
    QWERTY("QWERTY"), 
    NUMPAD("NUMPAD"), 
    AUXILIARY("AUX");
    
    private final String displayName;
    
    private KeyboardLayout(final String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return this.displayName;
    }
}
