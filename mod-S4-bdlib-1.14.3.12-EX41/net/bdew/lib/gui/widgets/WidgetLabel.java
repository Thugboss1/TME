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
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001u3A!\u0001\u0002\u0001\u001b\tYq+\u001b3hKRd\u0015MY3m\u0015\t\u0019A!A\u0004xS\u0012<W\r^:\u000b\u0005\u00151\u0011aA4vS*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u00192\u0001\u0001\b\u0015!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011QCF\u0007\u0002\u0005%\u0011qC\u0001\u0002\u0007/&$w-\u001a;\t\u0011e\u0001!\u0011!Q\u0001\ni\tA\u0001^3yiB\u00111D\b\b\u0003\u001fqI!!\b\t\u0002\rA\u0013X\rZ3g\u0013\ty\u0002E\u0001\u0004TiJLgn\u001a\u0006\u0003;AA\u0001B\t\u0001\u0003\u0002\u0003\u0006IaI\u0001\u0002qB\u0011q\u0002J\u0005\u0003KA\u00111!\u00138u\u0011!9\u0003A!A!\u0002\u0013\u0019\u0013!A=\t\u0011%\u0002!\u0011!Q\u0001\n)\nQaY8m_J\u0004\"a\u000b\u0017\u000e\u0003\u0011I!!\f\u0003\u0003\u000b\r{Gn\u001c:\t\u000b=\u0002A\u0011\u0001\u0019\u0002\rqJg.\u001b;?)\u0015\t$g\r\u001b6!\t)\u0002\u0001C\u0003\u001a]\u0001\u0007!\u0004C\u0003#]\u0001\u00071\u0005C\u0003(]\u0001\u00071\u0005C\u0003*]\u0001\u0007!\u0006C\u00048\u0001\t\u0007I\u0011\u0001\u001d\u0002\tI,7\r^\u000b\u0002sA\u00191F\u000f\u001f\n\u0005m\"!\u0001\u0003\"bg\u0016\u0014Vm\u0019;\u0011\u0005=i\u0014B\u0001 \u0011\u0005\u00151En\\1u\u0011\u0019\u0001\u0005\u0001)A\u0005s\u0005)!/Z2uA!)!\t\u0001C!\u0007\u0006!AM]1x)\r!ui\u0017\t\u0003\u001f\u0015K!A\u0012\t\u0003\tUs\u0017\u000e\u001e\u0005\u0006\u0011\u0006\u0003\r!S\u0001\u0006[>,8/\u001a\t\u0003\u0015bs!a\u0013,\u000f\u00051+fBA'U\u001d\tq5K\u0004\u0002P%6\t\u0001K\u0003\u0002R\u0019\u00051AH]8pizJ\u0011aC\u0005\u0003\u0013)I!a\u0002\u0005\n\u0005\u00151\u0011BA,\u0005\u0003\u001d\u0001\u0018mY6bO\u0016L!!\u0017.\u0003\u000bA{\u0017N\u001c;\u000b\u0005]#\u0001\"\u0002/B\u0001\u0004a\u0014a\u00029beRL\u0017\r\u001c")
public class WidgetLabel implements Widget
{
    private final String text;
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
        this.parent().drawText(this.text, this.rect().origin(), this.color, false);
    }
    
    public WidgetLabel(final String text, final int x, final int y, final Color color) {
        this.text = text;
        this.color = color;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.rect = new BaseRect<Object>(BoxesRunTime.boxToFloat((float)x), BoxesRunTime.boxToFloat((float)y), BoxesRunTime.boxToFloat(0.0f), BoxesRunTime.boxToFloat(0.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
}
