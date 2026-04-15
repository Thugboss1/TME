// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Enumeration;

public final class Direction$ extends Enumeration
{
    public static final Direction$ MODULE$;
    private final Enumeration.Value UP;
    private final Enumeration.Value DOWN;
    private final Enumeration.Value LEFT;
    private final Enumeration.Value RIGHT;
    
    static {
        new Direction$();
    }
    
    public Enumeration.Value UP() {
        return this.UP;
    }
    
    public Enumeration.Value DOWN() {
        return this.DOWN;
    }
    
    public Enumeration.Value LEFT() {
        return this.LEFT;
    }
    
    public Enumeration.Value RIGHT() {
        return this.RIGHT;
    }
    
    private Direction$() {
        MODULE$ = this;
        this.UP = this.Value("UP");
        this.DOWN = this.Value("DOWN");
        this.LEFT = this.Value("LEFT");
        this.RIGHT = this.Value("RIGHT");
    }
}
