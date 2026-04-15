// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import scala.Some;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Serializable;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.BaseRect;
import scala.runtime.AbstractFunction2;

public final class WidgetSimpleIcon$ extends AbstractFunction2<BaseRect<Object>, Texture, WidgetSimpleIcon> implements Serializable
{
    public static final WidgetSimpleIcon$ MODULE$;
    
    static {
        new WidgetSimpleIcon$();
    }
    
    public final String toString() {
        return "WidgetSimpleIcon";
    }
    
    public WidgetSimpleIcon apply(final BaseRect<Object> rect, final Texture icon) {
        return new WidgetSimpleIcon(rect, icon);
    }
    
    public Option<Tuple2<BaseRect<Object>, Texture>> unapply(final WidgetSimpleIcon x$0) {
        return (Option<Tuple2<BaseRect<Object>, Texture>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.rect(), (Object)x$0.icon())));
    }
    
    private Object readResolve() {
        return WidgetSimpleIcon$.MODULE$;
    }
    
    private WidgetSimpleIcon$() {
        MODULE$ = this;
    }
}
