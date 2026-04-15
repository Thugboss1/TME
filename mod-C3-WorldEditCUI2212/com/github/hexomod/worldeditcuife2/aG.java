// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import org.apache.commons.lang3.Validate;

public abstract class aG extends S implements av
{
    private String a;
    
    public aG(final String text) {
        this.b(text);
    }
    
    @Override
    public String c() {
        return this.a;
    }
    
    public aG b(final String text) {
        Validate.notNull((Object)text, "Label text cannot be null", new Object[0]);
        this.a = text;
        this.a_();
        return this;
    }
}
