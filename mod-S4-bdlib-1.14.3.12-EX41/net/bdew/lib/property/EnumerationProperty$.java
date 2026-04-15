// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.property;

import scala.Enumeration;

public final class EnumerationProperty$
{
    public static final EnumerationProperty$ MODULE$;
    
    static {
        new EnumerationProperty$();
    }
    
    public <T extends Enumeration> SimpleProperty<Enumeration.Value> create(final T enum, final String name) {
        return (SimpleProperty<Enumeration.Value>)new EnumerationProperty$$anon.EnumerationProperty$$anon$1((Enumeration)enum, name);
    }
    
    public <T extends Enumeration> SimpleUnlistedProperty<Enumeration.Value> createUnlisted(final T enum, final String name) {
        return new SimpleUnlistedProperty<Enumeration.Value>(name, Enumeration.Value.class);
    }
    
    private EnumerationProperty$() {
        MODULE$ = this;
    }
}
