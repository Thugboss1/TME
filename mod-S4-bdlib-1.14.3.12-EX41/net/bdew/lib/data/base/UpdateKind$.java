// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.base;

import scala.Enumeration;

public final class UpdateKind$ extends Enumeration
{
    public static final UpdateKind$ MODULE$;
    private final Enumeration.Value WORLD;
    private final Enumeration.Value GUI;
    private final Enumeration.Value SAVE;
    private final Enumeration.Value RENDER;
    
    static {
        new UpdateKind$();
    }
    
    public Enumeration.Value WORLD() {
        return this.WORLD;
    }
    
    public Enumeration.Value GUI() {
        return this.GUI;
    }
    
    public Enumeration.Value SAVE() {
        return this.SAVE;
    }
    
    public Enumeration.Value RENDER() {
        return this.RENDER;
    }
    
    private UpdateKind$() {
        MODULE$ = this;
        this.WORLD = this.Value("WORLD");
        this.GUI = this.Value("GUI");
        this.SAVE = this.Value("SAVE");
        this.RENDER = this.Value("RENDER");
    }
}
