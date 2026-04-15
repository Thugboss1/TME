// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors.widgets;

import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.widgets.Widget$class;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import scala.Option;
import net.bdew.lib.sensors.GenericSensorType;
import scala.Function0;
import net.bdew.lib.gui.BasePoint;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ma\u0001B\u0001\u0003\u00015\u0011\u0001cV5eO\u0016$8+\u001a8t_J$\u0016\u0010]3\u000b\u0005\r!\u0011aB<jI\u001e,Go\u001d\u0006\u0003\u000b\u0019\tqa]3og>\u00148O\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u001d}\u001a2\u0001A\b\u0016!\t\u00012#D\u0001\u0012\u0015\u0005\u0011\u0012!B:dC2\f\u0017B\u0001\u000b\u0012\u0005\u0019\te.\u001f*fMB\u0011aCG\u0007\u0002/)\u00111\u0001\u0007\u0006\u00033\u0019\t1aZ;j\u0013\tYrC\u0001\u0004XS\u0012<W\r\u001e\u0005\t;\u0001\u0011)\u0019!C\u0001=\u0005\t\u0001/F\u0001 !\t\u0001cF\u0004\u0002\"Y9\u0011!e\u000b\b\u0003G)r!\u0001J\u0015\u000f\u0005\u0015BS\"\u0001\u0014\u000b\u0005\u001db\u0011A\u0002\u001fs_>$h(C\u0001\f\u0013\tI!\"\u0003\u0002\b\u0011%\u0011\u0011DB\u0005\u0003[a\tq\u0001]1dW\u0006<W-\u0003\u00020a\t)\u0001k\\5oi*\u0011Q\u0006\u0007\u0005\te\u0001\u0011\t\u0011)A\u0005?\u0005\u0011\u0001\u000f\t\u0005\ti\u0001\u0011\t\u0011*A\u0005k\u000511/\u001a8t_J\u00042\u0001\u0005\u001c9\u0013\t9\u0014C\u0001\u0005=Eft\u0017-\\3?a\tI\u0014\n\u0005\u0003;wuBU\"\u0001\u0003\n\u0005q\"!!E$f]\u0016\u0014\u0018nY*f]N|'\u000fV=qKB\u0011ah\u0010\u0007\u0001\t\u0015\u0001\u0005A1\u0001B\u0005\u0005!\u0016C\u0001\"F!\t\u00012)\u0003\u0002E#\t9aj\u001c;iS:<\u0007C\u0001\tG\u0013\t9\u0015CA\u0002B]f\u0004\"AP%\u0005\u0013)\u001b\u0014\u0011!A\u0001\u0006\u0003\t%aA0%c!AA\n\u0001B\u0001J\u0003%Q*A\u0002pE*\u00042\u0001\u0005\u001cO!\r\u0001r*P\u0005\u0003!F\u0011aa\u00149uS>t\u0007\"\u0002*\u0001\t\u0003\u0019\u0016A\u0002\u001fj]&$h\b\u0006\u0003U-^k\u0006cA+\u0001{5\t!\u0001C\u0003\u001e#\u0002\u0007q\u0004\u0003\u00045#\u0012\u0005\r\u0001\u0017\t\u0004!YJ\u0006G\u0001.]!\u0011Q4(P.\u0011\u0005ybF!\u0003&X\u0003\u0003\u0005\tQ!\u0001B\u0011\u0019a\u0015\u000b\"a\u0001\u001b\"9q\f\u0001b\u0001\n\u0003\u0002\u0017\u0001\u0002:fGR,\u0012!\u0019\t\u0004E\u000e,W\"\u0001\r\n\u0005\u0011D\"\u0001\u0003\"bg\u0016\u0014Vm\u0019;\u0011\u0005A1\u0017BA4\u0012\u0005\u00151En\\1u\u0011\u0019I\u0007\u0001)A\u0005C\u0006)!/Z2uA!)1\u000e\u0001C!Y\u0006i\u0001.\u00198eY\u0016$vn\u001c7uSB$2!\u001c9r!\t\u0001b.\u0003\u0002p#\t!QK\\5u\u0011\u0015i\"\u000e1\u0001 \u0011\u0015\u0011(\u000e1\u0001t\u0003\r!\u0018\u000e\u001d\t\u0004if\\X\"A;\u000b\u0005Y<\u0018aB7vi\u0006\u0014G.\u001a\u0006\u0003qF\t!bY8mY\u0016\u001cG/[8o\u0013\tQXOA\u0006NkR\f'\r\\3MSN$\bC\u0001?\u0000\u001d\t\u0001R0\u0003\u0002\u007f#\u00051\u0001K]3eK\u001aLA!!\u0001\u0002\u0004\t11\u000b\u001e:j]\u001eT!A`\t\t\u000f\u0005\u001d\u0001\u0001\"\u0011\u0002\n\u0005!AM]1x)\u0015i\u00171BA\b\u0011\u001d\ti!!\u0002A\u0002}\tQ!\\8vg\u0016Dq!!\u0005\u0002\u0006\u0001\u0007Q-A\u0004qCJ$\u0018.\u00197")
public class WidgetSensorType<T> implements Widget
{
    private final BasePoint<Object> p;
    public final Function0<GenericSensorType<T, ?>> net$bdew$lib$sensors$widgets$WidgetSensorType$$sensor;
    private final Function0<Option<T>> obj;
    private final BaseRect<Object> rect;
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
    
    public BasePoint<Object> p() {
        return this.p;
    }
    
    @Override
    public BaseRect<Object> rect() {
        return this.rect;
    }
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        ((Option)this.obj.apply()).foreach((Function1)new WidgetSensorType$$anonfun$handleTooltip.WidgetSensorType$$anonfun$handleTooltip$1(this, (MutableList)tip));
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        ((Option)this.obj.apply()).foreach((Function1)new WidgetSensorType$$anonfun$draw.WidgetSensorType$$anonfun$draw$1(this));
    }
    
    public WidgetSensorType(final BasePoint<Object> p, final Function0<GenericSensorType<T, ?>> sensor, final Function0<Option<T>> obj) {
        this.p = p;
        this.net$bdew$lib$sensors$widgets$WidgetSensorType$$sensor = sensor;
        this.obj = obj;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.rect = new BaseRect<Object>(p, BoxesRunTime.boxToFloat(16.0f), BoxesRunTime.boxToFloat(16.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
}
