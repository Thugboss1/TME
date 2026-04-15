// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import scala.Function1;
import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import scala.Predef$;
import scala.runtime.RichFloat$;
import scala.runtime.AbstractFunction1$mcIF$sp;
import scala.Serializable;
import net.bdew.lib.DecFormat$;
import scala.collection.mutable.StringBuilder;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.widgets.Widget$class;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001U4A!\u0001\u0002\u0001\u0017\t\u0001r+\u001b3hKR\u0004vn^3s\u000f\u0006,x-\u001a\u0006\u0003\u0007\u0011\tQ\u0001]8xKJT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011c\u0001\u0001\r%A\u0011Q\u0002E\u0007\u0002\u001d)\tq\"A\u0003tG\u0006d\u0017-\u0003\u0002\u0012\u001d\t1\u0011I\\=SK\u001a\u0004\"a\u0005\r\u000e\u0003QQ!!\u0006\f\u0002\u000f]LGmZ3ug*\u0011q\u0003B\u0001\u0004OVL\u0017BA\r\u0015\u0005\u00199\u0016\u000eZ4fi\"A1\u0004\u0001BC\u0002\u0013\u0005A$\u0001\u0003sK\u000e$X#A\u000f\u0011\u0005yacBA\u0010+\u001d\t\u0001\u0013F\u0004\u0002\"Q9\u0011!e\n\b\u0003G\u0019j\u0011\u0001\n\u0006\u0003K)\ta\u0001\u0010:p_Rt\u0014\"A\u0005\n\u0005\u001dA\u0011BA\u0003\u0007\u0013\t9B!\u0003\u0002,-\u00059\u0001/Y2lC\u001e,\u0017BA\u0017/\u0005\u0011\u0011Vm\u0019;\u000b\u0005-2\u0002\u0002\u0003\u0019\u0001\u0005\u0003\u0005\u000b\u0011B\u000f\u0002\u000bI,7\r\u001e\u0011\t\u0011I\u0002!\u0011!Q\u0001\nM\nq\u0001^3yiV\u0014X\r\u0005\u00025k5\ta#\u0003\u00027-\t9A+\u001a=ukJ,\u0007\u0002\u0003\u001d\u0001\u0005\u0003\u0005\u000b\u0011B\u001d\u0002\u000b\u0011\u001cFn\u001c;\u0011\u0005iZT\"\u0001\u0002\n\u0005q\u0012!!\u0004#bi\u0006\u001cFn\u001c;Q_^,'\u000fC\u0003?\u0001\u0011\u0005q(\u0001\u0004=S:LGO\u0010\u000b\u0005\u0001\u0006\u00135\t\u0005\u0002;\u0001!)1$\u0010a\u0001;!)!'\u0010a\u0001g!)\u0001(\u0010a\u0001s!9Q\t\u0001b\u0001\n\u00031\u0015!A1\u0016\u0003\u001d\u00032\u0001\u000e%K\u0013\tIeC\u0001\u0005CCN,'+Z2u!\ti1*\u0003\u0002M\u001d\t\u0019\u0011J\u001c;\t\r9\u0003\u0001\u0015!\u0003H\u0003\t\t\u0007\u0005C\u0003Q\u0001\u0011\u0005\u0013+\u0001\u0003ee\u0006<Hc\u0001*V5B\u0011QbU\u0005\u0003):\u0011A!\u00168ji\")ak\u0014a\u0001/\u0006)Qn\\;tKB\u0011a\u0004W\u0005\u00033:\u0012Q\u0001U8j]RDQaW(A\u0002q\u000bq\u0001]1si&\fG\u000e\u0005\u0002\u000e;&\u0011aL\u0004\u0002\u0006\r2|\u0017\r\u001e\u0005\u0006A\u0002!\t%Y\u0001\u000eQ\u0006tG\r\\3U_>dG/\u001b9\u0015\u0007I\u0013G\rC\u0003d?\u0002\u0007q+A\u0001q\u0011\u0015)w\f1\u0001g\u0003\r!\u0018\u000e\u001d\t\u0004O2tW\"\u00015\u000b\u0005%T\u0017aB7vi\u0006\u0014G.\u001a\u0006\u0003W:\t!bY8mY\u0016\u001cG/[8o\u0013\ti\u0007NA\u0006NkR\f'\r\\3MSN$\bCA8s\u001d\ti\u0001/\u0003\u0002r\u001d\u00051\u0001K]3eK\u001aL!a\u001d;\u0003\rM#(/\u001b8h\u0015\t\th\u0002")
public class WidgetPowerGauge implements Widget
{
    private final BaseRect<Object> rect;
    private final Texture texture;
    private final DataSlotPower dSlot;
    private final BaseRect<Object> a;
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
    
    public BaseRect<Object> a() {
        return this.a;
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        final float fill = this.dSlot.stored() / this.dSlot.capacity();
        final WidgetContainer qual$1 = this.parent();
        final BaseRect x$2 = this.rect();
        final Texture x$3 = this.texture;
        final float x$4 = 0.0f;
        final float x$5 = 1 - fill;
        final float x$6 = 1.0f;
        final float x$7 = 1.0f;
        final Color x$8 = qual$1.drawTextureInterpolate$default$7();
        qual$1.drawTextureInterpolate(x$2, x$3, x$4, x$5, x$6, x$7, x$8);
    }
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        tip.$plus$eq((Object)new StringBuilder().append((Object)DecFormat$.MODULE$.round(this.dSlot.stored())).append((Object)"/").append((Object)DecFormat$.MODULE$.round(this.dSlot.capacity())).append((Object)" MJ").toString());
    }
    
    public WidgetPowerGauge(final BaseRect<Object> rect, final Texture texture, final DataSlotPower dSlot) {
        this.rect = rect;
        this.texture = texture;
        this.dSlot = dSlot;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.a = rect.map((scala.Function1<Object, Object>)new Serializable(this) {
            public final int apply(final float x$1) {
                return this.apply$mcIF$sp(x$1);
            }
            
            public int apply$mcIF$sp(final float x$1) {
                return RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(x$1));
            }
        }, (scala.math.Numeric<Object>)Numeric.Numeric$IntIsIntegral$.MODULE$);
    }
}
