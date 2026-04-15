// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001I4q!\u0001\u0002\u0011\u0002\u0007\u0005QB\u0001\u0004XS\u0012<W\r\u001e\u0006\u0003\u0007\u0011\tqa^5eO\u0016$8O\u0003\u0002\u0006\r\u0005\u0019q-^5\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001a\u0002\u0006\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005U1R\"\u0001\u0002\n\u0005]\u0011!A\u0003\"bg\u0016<\u0016\u000eZ4fi\")\u0011\u0004\u0001C\u00015\u00051A%\u001b8ji\u0012\"\u0012a\u0007\t\u0003\u001fqI!!\b\t\u0003\tUs\u0017\u000e\u001e\u0005\b?\u0001\u0011\rQ\"\u0001!\u0003\u0011\u0011Xm\u0019;\u0016\u0003\u0005\u0002\"A\t\u0019\u000f\u0005\rrcB\u0001\u0013.\u001d\t)CF\u0004\u0002'W9\u0011qEK\u0007\u0002Q)\u0011\u0011\u0006D\u0001\u0007yI|w\u000e\u001e \n\u0003-I!!\u0003\u0006\n\u0005\u001dA\u0011BA\u0003\u0007\u0013\tyC!A\u0004qC\u000e\\\u0017mZ3\n\u0005E\u0012$\u0001\u0002*fGRT!a\f\u0003\t\u000bQ\u0002A\u0011A\u001b\u0002\u001b!\fg\u000e\u001a7f)>|G\u000e^5q)\rYbg\u000f\u0005\u0006oM\u0002\r\u0001O\u0001\u0002aB\u0011!%O\u0005\u0003uI\u0012Q\u0001U8j]RDQ\u0001P\u001aA\u0002u\n1\u0001^5q!\rq4)R\u0007\u0002\u007f)\u0011\u0001)Q\u0001\b[V$\u0018M\u00197f\u0015\t\u0011\u0005#\u0001\u0006d_2dWm\u0019;j_:L!\u0001R \u0003\u00175+H/\u00192mK2K7\u000f\u001e\t\u0003\r&s!aD$\n\u0005!\u0003\u0012A\u0002)sK\u0012,g-\u0003\u0002K\u0017\n11\u000b\u001e:j]\u001eT!\u0001\u0013\t\t\u000b5\u0003A\u0011\u0001(\u0002\u00195|Wo]3DY&\u001c7.\u001a3\u0015\u0007my\u0005\u000bC\u00038\u0019\u0002\u0007\u0001\bC\u0003R\u0019\u0002\u0007!+\u0001\u0004ckR$xN\u001c\t\u0003\u001fMK!\u0001\u0016\t\u0003\u0007%sG\u000fC\u0003W\u0001\u0011\u0005q+\u0001\u0005lKf$\u0016\u0010]3e)\rA6\f\u0019\t\u0003\u001feK!A\u0017\t\u0003\u000f\t{w\u000e\\3b]\")A,\u0016a\u0001;\u0006\t1\r\u0005\u0002\u0010=&\u0011q\f\u0005\u0002\u0005\u0007\"\f'\u000fC\u0003b+\u0002\u0007!+A\u0001j\u0011\u0015\u0019\u0007\u0001\"\u0001e\u0003\u0011!'/Y<\u0015\u0007m)w\rC\u0003gE\u0002\u0007\u0001(A\u0003n_V\u001cX\rC\u0003iE\u0002\u0007\u0011.A\u0004qCJ$\u0018.\u00197\u0011\u0005=Q\u0017BA6\u0011\u0005\u00151En\\1u\u0011\u0015i\u0007\u0001\"\u0001o\u00039!'/Y<CC\u000e\\wM]8v]\u0012$\"aG8\t\u000b\u0019d\u0007\u0019\u0001\u001d\t\u000bE\u0004A\u0011\u0001\u000e\u0002\u00151|wn]3G_\u000e,8\u000f")
public interface Widget extends BaseWidget
{
    BaseRect<Object> rect();
    
    void handleTooltip(final BasePoint<Object> p0, final MutableList<String> p1);
    
    void mouseClicked(final BasePoint<Object> p0, final int p1);
    
    boolean keyTyped(final char p0, final int p1);
    
    void draw(final BasePoint<Object> p0, final float p1);
    
    void drawBackground(final BasePoint<Object> p0);
    
    void looseFocus();
}
