// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.gui.Color;
import scala.runtime.TraitSetter;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\re\u0001B\u0001\u0003\u00016\u0011\u0001cV5eO\u0016$8+[7qY\u0016L5m\u001c8\u000b\u0005\r!\u0011aB<jI\u001e,Go\u001d\u0006\u0003\u000b\u0019\t1aZ;j\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M)\u0001A\u0004\u000b\u00197A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"!\u0006\f\u000e\u0003\tI!a\u0006\u0002\u0003\r]KGmZ3u!\ty\u0011$\u0003\u0002\u001b!\t9\u0001K]8ek\u000e$\bCA\b\u001d\u0013\ti\u0002C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005 \u0001\tU\r\u0011\"\u0001!\u0003\u0011\u0011Xm\u0019;\u0016\u0003\u0005\u0002\"A\t\u0019\u000f\u0005\rrcB\u0001\u0013.\u001d\t)CF\u0004\u0002'W9\u0011qEK\u0007\u0002Q)\u0011\u0011\u0006D\u0001\u0007yI|w\u000e\u001e \n\u0003-I!!\u0003\u0006\n\u0005\u001dA\u0011BA\u0003\u0007\u0013\tyC!A\u0004qC\u000e\\\u0017mZ3\n\u0005E\u0012$\u0001\u0002*fGRT!a\f\u0003\t\u0011Q\u0002!\u0011#Q\u0001\n\u0005\nQA]3di\u0002B\u0001B\u000e\u0001\u0003\u0016\u0004%\taN\u0001\u0005S\u000e|g.F\u00019!\tI$(D\u0001\u0005\u0013\tYDAA\u0004UKb$XO]3\t\u0011u\u0002!\u0011#Q\u0001\na\nQ![2p]\u0002BQa\u0010\u0001\u0005\u0002\u0001\u000ba\u0001P5oSRtDcA!C\u0007B\u0011Q\u0003\u0001\u0005\u0006?y\u0002\r!\t\u0005\u0006my\u0002\r\u0001\u000f\u0005\u0006\u000b\u0002!\tER\u0001\u0005IJ\fw\u000fF\u0002H\u0015>\u0003\"a\u0004%\n\u0005%\u0003\"\u0001B+oSRDQa\u0013#A\u00021\u000bQ!\\8vg\u0016\u0004\"AI'\n\u00059\u0013$!\u0002)pS:$\b\"\u0002)E\u0001\u0004\t\u0016a\u00029beRL\u0017\r\u001c\t\u0003\u001fIK!a\u0015\t\u0003\u000b\u0019cw.\u0019;\t\u000fU\u0003\u0011\u0011!C\u0001-\u0006!1m\u001c9z)\r\tu\u000b\u0017\u0005\b?Q\u0003\n\u00111\u0001\"\u0011\u001d1D\u000b%AA\u0002aBqA\u0017\u0001\u0012\u0002\u0013\u00051,\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003qS#!I/,\u0003y\u0003\"a\u00183\u000e\u0003\u0001T!!\u00192\u0002\u0013Ut7\r[3dW\u0016$'BA2\u0011\u0003)\tgN\\8uCRLwN\\\u0005\u0003K\u0002\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d9\u0007!%A\u0005\u0002!\fabY8qs\u0012\"WMZ1vYR$#'F\u0001jU\tAT\fC\u0004l\u0001\u0005\u0005I\u0011\t7\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005i\u0007C\u00018t\u001b\u0005y'B\u00019r\u0003\u0011a\u0017M\\4\u000b\u0003I\fAA[1wC&\u0011Ao\u001c\u0002\u0007'R\u0014\u0018N\\4\t\u000fY\u0004\u0011\u0011!C\u0001o\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t\u0001\u0010\u0005\u0002\u0010s&\u0011!\u0010\u0005\u0002\u0004\u0013:$\bb\u0002?\u0001\u0003\u0003%\t!`\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\rq\u00181\u0001\t\u0003\u001f}L1!!\u0001\u0011\u0005\r\te.\u001f\u0005\t\u0003\u000bY\u0018\u0011!a\u0001q\u0006\u0019\u0001\u0010J\u0019\t\u0013\u0005%\u0001!!A\u0005B\u0005-\u0011a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u00055\u0001#BA\b\u0003+qXBAA\t\u0015\r\t\u0019\u0002E\u0001\u000bG>dG.Z2uS>t\u0017\u0002BA\f\u0003#\u0011\u0001\"\u0013;fe\u0006$xN\u001d\u0005\n\u00037\u0001\u0011\u0011!C\u0001\u0003;\t\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0005\u0003?\t)\u0003E\u0002\u0010\u0003CI1!a\t\u0011\u0005\u001d\u0011un\u001c7fC:D\u0011\"!\u0002\u0002\u001a\u0005\u0005\t\u0019\u0001@\t\u0013\u0005%\u0002!!A\u0005B\u0005-\u0012\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003aD\u0011\"a\f\u0001\u0003\u0003%\t%!\r\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012!\u001c\u0005\n\u0003k\u0001\u0011\u0011!C!\u0003o\ta!Z9vC2\u001cH\u0003BA\u0010\u0003sA\u0011\"!\u0002\u00024\u0005\u0005\t\u0019\u0001@\b\u0013\u0005u\"!!A\t\u0002\u0005}\u0012\u0001E,jI\u001e,GoU5na2,\u0017jY8o!\r)\u0012\u0011\t\u0004\t\u0003\t\t\t\u0011#\u0001\u0002DM)\u0011\u0011IA#7A9\u0011qIA'Ca\nUBAA%\u0015\r\tY\u0005E\u0001\beVtG/[7f\u0013\u0011\ty%!\u0013\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t'\u0007C\u0004@\u0003\u0003\"\t!a\u0015\u0015\u0005\u0005}\u0002BCA\u0018\u0003\u0003\n\t\u0011\"\u0012\u00022!Q\u0011\u0011LA!\u0003\u0003%\t)a\u0017\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000b\u0005\u000bi&a\u0018\t\r}\t9\u00061\u0001\"\u0011\u00191\u0014q\u000ba\u0001q!Q\u00111MA!\u0003\u0003%\t)!\u001a\u0002\u000fUt\u0017\r\u001d9msR!\u0011qMA:!\u0015y\u0011\u0011NA7\u0013\r\tY\u0007\u0005\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u000b=\ty'\t\u001d\n\u0007\u0005E\u0004C\u0001\u0004UkBdWM\r\u0005\n\u0003k\n\t'!AA\u0002\u0005\u000b1\u0001\u001f\u00131\u0011)\tI(!\u0011\u0002\u0002\u0013%\u00111P\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002~A\u0019a.a \n\u0007\u0005\u0005uN\u0001\u0004PE*,7\r\u001e")
public class WidgetSimpleIcon implements Widget, Product, Serializable
{
    private final BaseRect<Object> rect;
    private final Texture icon;
    private WidgetContainer parent;
    
    public static Option<Tuple2<BaseRect<Object>, Texture>> unapply(final WidgetSimpleIcon x$0) {
        return WidgetSimpleIcon$.MODULE$.unapply(x$0);
    }
    
    public static WidgetSimpleIcon apply(final BaseRect<Object> rect, final Texture icon) {
        return WidgetSimpleIcon$.MODULE$.apply(rect, icon);
    }
    
    public static Function1<Tuple2<BaseRect<Object>, Texture>, WidgetSimpleIcon> tupled() {
        return (Function1<Tuple2<BaseRect<Object>, Texture>, WidgetSimpleIcon>)WidgetSimpleIcon$.MODULE$.tupled();
    }
    
    public static Function1<BaseRect<Object>, Function1<Texture, WidgetSimpleIcon>> curried() {
        return (Function1<BaseRect<Object>, Function1<Texture, WidgetSimpleIcon>>)WidgetSimpleIcon$.MODULE$.curried();
    }
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        Widget$class.handleTooltip(this, p, tip);
    }
    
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
    
    public WidgetContainer parent() {
        return this.parent;
    }
    
    @TraitSetter
    public void parent_$eq(final WidgetContainer x$1) {
        this.parent = x$1;
    }
    
    public void init(final WidgetContainer p) {
        BaseWidget$class.init(this, p);
    }
    
    @Override
    public BaseRect<Object> rect() {
        return this.rect;
    }
    
    public Texture icon() {
        return this.icon;
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        final WidgetContainer qual$1 = this.parent();
        final BaseRect x$1 = this.rect();
        final Texture x$2 = this.icon();
        final Color x$3 = qual$1.drawTexture$default$3();
        qual$1.drawTexture(x$1, x$2, x$3);
    }
    
    public WidgetSimpleIcon copy(final BaseRect<Object> rect, final Texture icon) {
        return new WidgetSimpleIcon(rect, icon);
    }
    
    public BaseRect<Object> copy$default$1() {
        return this.rect();
    }
    
    public Texture copy$default$2() {
        return this.icon();
    }
    
    public String productPrefix() {
        return "WidgetSimpleIcon";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.icon();
            case 0 -> this.rect();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof WidgetSimpleIcon;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof WidgetSimpleIcon) {
                final WidgetSimpleIcon widgetSimpleIcon = (WidgetSimpleIcon)x$1;
                final BaseRect<Object> rect = this.rect();
                final BaseRect<Object> rect2 = widgetSimpleIcon.rect();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (rect == null) {
                            if (rect2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!rect.equals(rect2)) {
                            break Label_0108;
                        }
                        final Texture icon = this.icon();
                        final Texture icon2 = widgetSimpleIcon.icon();
                        if (icon == null) {
                            if (icon2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!icon.equals(icon2)) {
                            break Label_0108;
                        }
                        if (widgetSimpleIcon.canEqual(this)) {
                            b = true;
                            break Label_0109;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public WidgetSimpleIcon(final BaseRect<Object> rect, final Texture icon) {
        this.rect = rect;
        this.icon = icon;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        Product$class.$init$((Product)this);
    }
}
