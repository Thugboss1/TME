// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple4;
import scala.Option;
import scala.Serializable;

public final class Color$ implements Serializable
{
    public static final Color$ MODULE$;
    private final Color white;
    private final Color black;
    private final Color red;
    private final Color green;
    private final Color blue;
    private final Color yellow;
    private final Color cyan;
    private final Color magenta;
    private final Color gray;
    private final Color lightGray;
    private final Color darkGray;
    
    static {
        new Color$();
    }
    
    public Color fromRGB(final int r, final int g, final int b, final int a) {
        return new Color(r / 255.0f, g / 255.0f, b / 255.0f, a / 255.0f);
    }
    
    public int fromRGB$default$4() {
        return 255;
    }
    
    public Color fromInt(final int v) {
        return new Color((v >> 16 & 0xFF) / 255.0f, (v >> 8 & 0xFF) / 255.0f, (v & 0xFF) / 255.0f, this.apply$default$4());
    }
    
    public final Color white() {
        return this.white;
    }
    
    public final Color black() {
        return this.black;
    }
    
    public final Color red() {
        return this.red;
    }
    
    public final Color green() {
        return this.green;
    }
    
    public final Color blue() {
        return this.blue;
    }
    
    public final Color yellow() {
        return this.yellow;
    }
    
    public final Color cyan() {
        return this.cyan;
    }
    
    public final Color magenta() {
        return this.magenta;
    }
    
    public final Color gray() {
        return this.gray;
    }
    
    public final Color lightGray() {
        return this.lightGray;
    }
    
    public final Color darkGray() {
        return this.darkGray;
    }
    
    public Color apply(final float r, final float g, final float b, final float a) {
        return new Color(r, g, b, a);
    }
    
    public Option<Tuple4<Object, Object, Object, Object>> unapply(final Color x$0) {
        return (Option<Tuple4<Object, Object, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple4((Object)BoxesRunTime.boxToFloat(x$0.r()), (Object)BoxesRunTime.boxToFloat(x$0.g()), (Object)BoxesRunTime.boxToFloat(x$0.b()), (Object)BoxesRunTime.boxToFloat(x$0.a()))));
    }
    
    public float $lessinit$greater$default$4() {
        return 1.0f;
    }
    
    public float apply$default$4() {
        return 1.0f;
    }
    
    private Object readResolve() {
        return Color$.MODULE$;
    }
    
    private Color$() {
        MODULE$ = this;
        this.white = new Color(1.0f, 1.0f, 1.0f, this.apply$default$4());
        this.black = new Color(0.0f, 0.0f, 0.0f, this.apply$default$4());
        this.red = new Color(1.0f, 0.0f, 0.0f, this.apply$default$4());
        this.green = new Color(0.0f, 1.0f, 0.0f, this.apply$default$4());
        this.blue = new Color(0.0f, 0.0f, 1.0f, this.apply$default$4());
        this.yellow = new Color(1.0f, 1.0f, 0.0f, this.apply$default$4());
        this.cyan = new Color(0.0f, 1.0f, 1.0f, this.apply$default$4());
        this.magenta = new Color(1.0f, 0.0f, 1.0f, this.apply$default$4());
        this.gray = new Color(0.5f, 0.5f, 0.5f, this.apply$default$4());
        this.lightGray = new Color(0.75f, 0.75f, 0.75f, this.apply$default$4());
        this.darkGray = new Color(0.25f, 0.25f, 0.25f, this.apply$default$4());
    }
}
