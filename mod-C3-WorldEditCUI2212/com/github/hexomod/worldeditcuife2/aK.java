// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Collection;
import org.apache.commons.lang3.Validate;
import java.util.ArrayList;
import java.util.List;

public abstract class aK extends S implements aA
{
    private final List<String> a;
    
    public aK(final List<String> lines) {
        this.a = new ArrayList<String>();
        this.d(lines);
    }
    
    @Override
    public List<String> a() {
        return this.a;
    }
    
    public aK d(final List<String> lines) {
        Validate.noNullElements((Iterable)lines, "No tooltip line is allowed to be null", new Object[0]);
        this.a.clear();
        this.a.addAll(lines);
        this.a_();
        return this;
    }
    
    public aK e(final List<String> lines) {
        Validate.noNullElements((Iterable)lines, "No tooltip line is allowed to be null", new Object[0]);
        this.a.addAll(lines);
        this.a_();
        return this;
    }
    
    public aK f(final List<String> lines) {
        this.a.removeAll(lines);
        this.a_();
        return this;
    }
}
