// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.gui;

import net.bdew.lib.gui.package$;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.Color$;
import scala.runtime.BoxesRunTime;
import scala.collection.TraversableOnce;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.widgets.Widget$class;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import scala.collection.immutable.List;
import scala.Function0;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001}4A!\u0001\u0002\u0001\u001b\tyq+\u001b3hKRLeNZ8Nk2$\u0018N\u0003\u0002\u0004\t\u0005\u0019q-^5\u000b\u0005\u00151\u0011AC7vYRL'\r\\8dW*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u00192\u0001\u0001\b\u0015!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011Q#G\u0007\u0002-)\u0011q\u0003G\u0001\bo&$w-\u001a;t\u0015\t\u0019a!\u0003\u0002\u001b-\t1q+\u001b3hKRD\u0001\u0002\b\u0001\u0003\u0006\u0004%\t!H\u0001\u0005e\u0016\u001cG/F\u0001\u001f!\tyRF\u0004\u0002!W9\u0011\u0011E\u000b\b\u0003E%r!a\t\u0015\u000f\u0005\u0011:S\"A\u0013\u000b\u0005\u0019b\u0011A\u0002\u001fs_>$h(C\u0001\f\u0013\tI!\"\u0003\u0002\b\u0011%\u00111AB\u0005\u0003Ya\tq\u0001]1dW\u0006<W-\u0003\u0002/_\t!!+Z2u\u0015\ta\u0003\u0004\u0003\u00052\u0001\t\u0005\t\u0015!\u0003\u001f\u0003\u0015\u0011Xm\u0019;!\u0011!\u0019\u0004A!A!\u0002\u0013!\u0014\u0001B5d_:\u0004\"!\u000e\u001c\u000e\u0003aI!a\u000e\r\u0003\u000fQ+\u0007\u0010^;sK\"A\u0011\b\u0001B\u0001J\u0003%!(\u0001\u0003uKb$\bcA\b<{%\u0011A\b\u0005\u0002\ty\tLh.Y7f}A\u0011a(\u0011\b\u0003\u001f}J!\u0001\u0011\t\u0002\rA\u0013X\rZ3g\u0013\t\u00115I\u0001\u0004TiJLgn\u001a\u0006\u0003\u0001BA\u0001\"\u0012\u0001\u0003\u0002\u0013\u0006IAR\u0001\bi>|G\u000e^5q!\ry1h\u0012\t\u0004\u00112kdBA%L\u001d\t!#*C\u0001\u0012\u0013\ta\u0003#\u0003\u0002N\u001d\n!A*[:u\u0015\ta\u0003\u0003C\u0003Q\u0001\u0011\u0005\u0011+\u0001\u0004=S:LGO\u0010\u000b\u0006%R+fk\u0016\t\u0003'\u0002i\u0011A\u0001\u0005\u00069=\u0003\rA\b\u0005\u0006g=\u0003\r\u0001\u000e\u0005\u0007s=#\t\u0019\u0001\u001e\t\r\u0015{E\u00111\u0001G\u0011\u001dI\u0006A1A\u0005\u0006i\u000b\u0001\"[2p]J+7\r^\u000b\u00027B\u0019Q\u0007\u00180\n\u0005uC\"\u0001\u0003\"bg\u0016\u0014Vm\u0019;\u0011\u0005=y\u0016B\u00011\u0011\u0005\u00151En\\1u\u0011\u0019\u0011\u0007\u0001)A\u00077\u0006I\u0011nY8o%\u0016\u001cG\u000f\t\u0005\u0006I\u0002!\t%Z\u0001\u000eQ\u0006tG\r\\3U_>dG/\u001b9\u0015\u0007\u0019Lg\u000e\u0005\u0002\u0010O&\u0011\u0001\u000e\u0005\u0002\u0005+:LG\u000fC\u0003kG\u0002\u00071.A\u0001q!\tyB.\u0003\u0002n_\t)\u0001k\\5oi\")qn\u0019a\u0001a\u0006\u0019A/\u001b9\u0011\u0007E4X(D\u0001s\u0015\t\u0019H/A\u0004nkR\f'\r\\3\u000b\u0005U\u0004\u0012AC2pY2,7\r^5p]&\u0011qO\u001d\u0002\f\u001bV$\u0018M\u00197f\u0019&\u001cH\u000fC\u0003z\u0001\u0011\u0005#0\u0001\u0003ee\u0006<Hc\u00014|{\")A\u0010\u001fa\u0001W\u0006)Qn\\;tK\")a\u0010\u001fa\u0001=\u00069\u0001/\u0019:uS\u0006d\u0007")
public class WidgetInfoMulti implements Widget
{
    private final BaseRect<Object> rect;
    private final Texture icon;
    private final Function0<String> text;
    private final Function0<List<String>> tooltip;
    private final BaseRect<Object> iconRect;
    private WidgetContainer parent;
    
    @Override
    public void mouseClicked(final BasePoint<Object> p, final int button) {
        Widget$class.mouseClicked(this, p, button);
    }
    
    @Override
    public boolean keyTyped(final char c, final int i) {
        return Widget$class.keyTyped(this, c, i);
    }
    
    @Override
    public void drawBackground(final BasePoint<Object> mouse) {
        Widget$class.drawBackground(this, mouse);
    }
    
    @Override
    public void looseFocus() {
        Widget$class.looseFocus(this);
    }
    
    @Override
    public WidgetContainer parent() {
        return this.parent;
    }
    
    @TraitSetter
    @Override
    public void parent_$eq(final WidgetContainer x$1) {
        this.parent = x$1;
    }
    
    @Override
    public void init(final WidgetContainer p) {
        BaseWidget$class.init(this, p);
    }
    
    @Override
    public BaseRect<Object> rect() {
        return this.rect;
    }
    
    public final BaseRect<Object> iconRect() {
        return this.iconRect;
    }
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        if (this.iconRect().contains(p) && this.tooltip.apply() != null) {
            tip.$plus$plus$eq((TraversableOnce)this.tooltip.apply());
        }
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        final WidgetContainer qual$1 = this.parent();
        final BaseRect x$1 = this.iconRect().$plus(this.rect().origin());
        final Texture x$2 = this.icon;
        final Color x$3 = qual$1.drawTexture$default$3();
        qual$1.drawTexture(x$1, x$2, x$3);
        this.parent().drawText((String)this.text.apply(), (BasePoint<Object>)this.rect().origin().$plus(BoxesRunTime.boxToFloat(12.0f), BoxesRunTime.boxToFloat(1.0f)), Color$.MODULE$.darkGray(), false);
    }
    
    public WidgetInfoMulti(final BaseRect<Object> rect, final Texture icon, final Function0<String> text, final Function0<List<String>> tooltip) {
        this.rect = rect;
        this.icon = icon;
        this.text = text;
        this.tooltip = tooltip;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.iconRect = package$.MODULE$.Rect(1.0f, 1.0f, 8.0f, 8.0f);
    }
}
