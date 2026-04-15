// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import scala.runtime.TraitSetter;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import net.bdew.lib.gui.Color;
import scala.Function0;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00014A!\u0001\u0002\u0001\u001b\tqq+\u001b3hKR$\u0015P\u001c'bE\u0016d'BA\u0002\u0005\u0003\u001d9\u0018\u000eZ4fiNT!!\u0002\u0004\u0002\u0007\u001d,\u0018N\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u00019!\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u0016-5\t!!\u0003\u0002\u0018\u0005\t1q+\u001b3hKRD\u0001\"\u0007\u0001\u0003\u0002\u0013\u0006IAG\u0001\u0005i\u0016DH\u000fE\u0002\u00107uI!\u0001\b\t\u0003\u0011q\u0012\u0017P\\1nKz\u0002\"AH\u0011\u000f\u0005=y\u0012B\u0001\u0011\u0011\u0003\u0019\u0001&/\u001a3fM&\u0011!e\t\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005\u0001\u0002\u0002\u0002C\u0013\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0014\u0002\u0003a\u0004\"aD\u0014\n\u0005!\u0002\"aA%oi\"A!\u0006\u0001B\u0001B\u0003%a%A\u0001z\u0011!a\u0003A!A!\u0002\u0013i\u0013!B2pY>\u0014\bC\u0001\u00180\u001b\u0005!\u0011B\u0001\u0019\u0005\u0005\u0015\u0019u\u000e\\8s\u0011\u0015\u0011\u0004\u0001\"\u00014\u0003\u0019a\u0014N\\5u}Q)A'\u000e\u001c8qA\u0011Q\u0003\u0001\u0005\u00073E\"\t\u0019\u0001\u000e\t\u000b\u0015\n\u0004\u0019\u0001\u0014\t\u000b)\n\u0004\u0019\u0001\u0014\t\u000b1\n\u0004\u0019A\u0017\t\u000fi\u0002!\u0019!C\u0001w\u0005!!/Z2u+\u0005a\u0004c\u0001\u0018>\u007f%\u0011a\b\u0002\u0002\t\u0005\u0006\u001cXMU3diB\u0011q\u0002Q\u0005\u0003\u0003B\u0011QA\u00127pCRDaa\u0011\u0001!\u0002\u0013a\u0014!\u0002:fGR\u0004\u0003\"B#\u0001\t\u00032\u0015\u0001\u00023sC^$2a\u0012&_!\ty\u0001*\u0003\u0002J!\t!QK\\5u\u0011\u0015YE\t1\u0001M\u0003\u0015iw.^:f!\ti5L\u0004\u0002O3:\u0011q\n\u0017\b\u0003!^s!!\u0015,\u000f\u0005I+V\"A*\u000b\u0005Qc\u0011A\u0002\u001fs_>$h(C\u0001\f\u0013\tI!\"\u0003\u0002\b\u0011%\u0011QAB\u0005\u00035\u0012\tq\u0001]1dW\u0006<W-\u0003\u0002];\n)\u0001k\\5oi*\u0011!\f\u0002\u0005\u0006?\u0012\u0003\raP\u0001\ba\u0006\u0014H/[1m\u0001")
public class WidgetDynLabel implements Widget
{
    private final Function0<String> text;
    private final Color color;
    private final BaseRect<Object> rect;
    private WidgetContainer parent;
    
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
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        this.parent().drawText((String)this.text.apply(), this.rect().origin(), this.color, false);
    }
    
    public WidgetDynLabel(final Function0<String> text, final int x, final int y, final Color color) {
        this.text = text;
        this.color = color;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.rect = new BaseRect<Object>(BoxesRunTime.boxToFloat((float)x), BoxesRunTime.boxToFloat((float)y), BoxesRunTime.boxToFloat(0.0f), BoxesRunTime.boxToFloat(0.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
}
