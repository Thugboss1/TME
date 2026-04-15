// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui.rscontrol;

import scala.collection.Seq;
import scala.Predef;
import scala.Tuple2;
import scala.Predef$;
import scala.collection.immutable.Map;
import scala.Enumeration;

public final class RSMode$ extends Enumeration
{
    public static final RSMode$ MODULE$;
    private final Enumeration.Value ALWAYS;
    private final Enumeration.Value RS_ON;
    private final Enumeration.Value RS_OFF;
    private final Enumeration.Value NEVER;
    private final int RSMODE_SLOT_NUM;
    private final Map<Enumeration.Value, Enumeration.Value> next;
    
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
    
    public final int RSMODE_SLOT_NUM() {
        return 1000;
    }
    
    public Map<Enumeration.Value, Enumeration.Value> next() {
        return this.next;
    }
    
    private RSMode$() {
        MODULE$ = this;
        this.ALWAYS = this.Value(0, "ALWAYS");
        this.RS_ON = this.Value(1, "RS_ON");
        this.RS_OFF = this.Value(2, "RS_OFF");
        this.NEVER = this.Value(3, "NEVER");
        this.next = (Map<Enumeration.Value, Enumeration.Value>)Predef$.MODULE$.Map().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Tuple2[] { Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)this.ALWAYS()), (Object)this.RS_ON()), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)this.RS_ON()), (Object)this.RS_OFF()), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)this.RS_OFF()), (Object)this.NEVER()), Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)this.NEVER()), (Object)this.ALWAYS()) }));
    }
}
