// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Enumeration;

public final class RSMode$ extends Enumeration
{
    public static final RSMode$ MODULE$;
    private final Enumeration.Value ALWAYS;
    private final Enumeration.Value RS_ON;
    private final Enumeration.Value RS_OFF;
    private final Enumeration.Value NEVER;
    
    static {
        new RSMode$();
    }
    
    public Enumeration.Value ALWAYS() {
        return this.ALWAYS;
    }
    
    public Enumeration.Value RS_ON() {
        return this.RS_ON;
    }
    
    public Enumeration.Value RS_OFF() {
        return this.RS_OFF;
    }
    
    public Enumeration.Value NEVER() {
        return this.NEVER;
    }
    
    private RSMode$() {
        MODULE$ = this;
        this.ALWAYS = this.Value(0, "ALWAYS");
        this.RS_ON = this.Value(1, "RS_ON");
        this.RS_OFF = this.Value(2, "RS_OFF");
        this.NEVER = this.Value(3, "NEVER");
    }
}
