// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.sensors.widgets;

import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.gui.DrawTarget;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.widgets.Widget$class;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import net.bdew.lib.sensors.SensorSystem;
import scala.Function0;
import net.bdew.lib.gui.BasePoint;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001\u0005%a\u0001B\u0001\u0003\u00015\u0011!cV5eO\u0016$8+\u001a8t_J\u0014Vm];mi*\u00111\u0001B\u0001\bo&$w-\u001a;t\u0015\t)a!A\u0004tK:\u001cxN]:\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001+\tq!hE\u0002\u0001\u001fU\u0001\"\u0001E\n\u000e\u0003EQ\u0011AE\u0001\u0006g\u000e\fG.Y\u0005\u0003)E\u0011a!\u00118z%\u00164\u0007C\u0001\f\u001b\u001b\u00059\"BA\u0002\u0019\u0015\tIb!A\u0002hk&L!aG\f\u0003\r]KGmZ3u\u0011!i\u0002A!b\u0001\n\u0003q\u0012!\u00019\u0016\u0003}\u0001\"\u0001\t\u0018\u000f\u0005\u0005bcB\u0001\u0012,\u001d\t\u0019#F\u0004\u0002%S9\u0011Q\u0005K\u0007\u0002M)\u0011q\u0005D\u0001\u0007yI|w\u000e\u001e \n\u0003-I!!\u0003\u0006\n\u0005\u001dA\u0011BA\r\u0007\u0013\ti\u0003$A\u0004qC\u000e\\\u0017mZ3\n\u0005=\u0002$!\u0002)pS:$(BA\u0017\u0019\u0011!\u0011\u0004A!A!\u0002\u0013y\u0012A\u00019!\u0011!!\u0004A!A%\u0002\u0013)\u0014!B:uCR,\u0007c\u0001\t7q%\u0011q'\u0005\u0002\ty\tLh.Y7f}A\u0011\u0011H\u000f\u0007\u0001\t\u0015Y\u0004A1\u0001=\u0005\u0005!\u0016CA\u001fA!\t\u0001b(\u0003\u0002@#\t9aj\u001c;iS:<\u0007C\u0001\tB\u0013\t\u0011\u0015CA\u0002B]fD\u0001\u0002\u0012\u0001\u0003\u0002\u0003\u0006I!R\u0001\u0007gf\u001cH/Z71\u0005\u0019[\u0005\u0003B$I\u0015bj\u0011\u0001B\u0005\u0003\u0013\u0012\u0011AbU3og>\u00148+_:uK6\u0004\"!O&\u0005\u00131\u001b\u0015\u0011!A\u0001\u0006\u0003a$aA0%c!)a\n\u0001C\u0001\u001f\u00061A(\u001b8jiz\"B\u0001\u0015*T)B\u0019\u0011\u000b\u0001\u001d\u000e\u0003\tAQ!H'A\u0002}Aa\u0001N'\u0005\u0002\u0004)\u0004\"\u0002#N\u0001\u0004)\u0006G\u0001,Y!\u00119\u0005j\u0016\u001d\u0011\u0005eBF!\u0003'U\u0003\u0003\u0005\tQ!\u0001=\u0011\u001dQ\u0006A1A\u0005Bm\u000bAA]3diV\tA\fE\u0002^=\u0002l\u0011\u0001G\u0005\u0003?b\u0011\u0001BQ1tKJ+7\r\u001e\t\u0003!\u0005L!AY\t\u0003\u000b\u0019cw.\u0019;\t\r\u0011\u0004\u0001\u0015!\u0003]\u0003\u0015\u0011Xm\u0019;!\u0011\u00151\u0007\u0001\"\u0011h\u00035A\u0017M\u001c3mKR{w\u000e\u001c;jaR\u0019\u0001n\u001b7\u0011\u0005AI\u0017B\u00016\u0012\u0005\u0011)f.\u001b;\t\u000bu)\u0007\u0019A\u0010\t\u000b5,\u0007\u0019\u00018\u0002\u0007QL\u0007\u000fE\u0002piZl\u0011\u0001\u001d\u0006\u0003cJ\fq!\\;uC\ndWM\u0003\u0002t#\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005U\u0004(aC'vi\u0006\u0014G.\u001a'jgR\u0004\"a\u001e>\u000f\u0005AA\u0018BA=\u0012\u0003\u0019\u0001&/\u001a3fM&\u00111\u0010 \u0002\u0007'R\u0014\u0018N\\4\u000b\u0005e\f\u0002\"\u0002@\u0001\t\u0003z\u0018\u0001\u00023sC^$R\u0001[A\u0001\u0003\u000bAa!a\u0001~\u0001\u0004y\u0012!B7pkN,\u0007BBA\u0004{\u0002\u0007\u0001-A\u0004qCJ$\u0018.\u00197")
public class WidgetSensorResult<T> implements Widget
{
    private final BasePoint<Object> p;
    private final Function0<T> state;
    private final SensorSystem<?, T> system;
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
        tip.$plus$eq((Object)this.system.getLocalizedResultText((T)this.state.apply()));
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        this.system.drawResult((T)this.state.apply(), this.rect(), this.parent());
    }
    
    public WidgetSensorResult(final BasePoint<Object> p, final Function0<T> state, final SensorSystem<?, T> system) {
        this.p = p;
        this.state = state;
        this.system = system;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.rect = new BaseRect<Object>(p, BoxesRunTime.boxToFloat(16.0f), BoxesRunTime.boxToFloat(16.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
}
