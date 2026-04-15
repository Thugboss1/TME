// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import net.bdew.gendustry.gui.Textures$;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.Texture;
import scala.collection.Seq;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import net.bdew.lib.gui.widgets.Widget$class;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.Sprite;
import net.bdew.lib.data.DataSlotFloat;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001M4A!\u0001\u0002\u0001\u001b\t!r+\u001b3hKR\f\u0005/[1ssB\u0013xn\u001a:fgNT!a\u0001\u0003\u0002\r\u0005\u0004\u0018.\u0019:z\u0015\t)a!\u0001\u0005nC\u000eD\u0017N\\3t\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001a\u0002\u0006\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005UaR\"\u0001\f\u000b\u0005]A\u0012aB<jI\u001e,Go\u001d\u0006\u00033i\t1aZ;j\u0015\tY\u0002\"A\u0002mS\nL!!\b\f\u0003\r]KGmZ3u\u0011!y\u0002A!b\u0001\n\u0003\u0001\u0013\u0001\u0002:fGR,\u0012!\t\t\u0003EAr!a\t\u0018\u000f\u0005\u0011jcBA\u0013-\u001d\t13F\u0004\u0002(U5\t\u0001F\u0003\u0002*\u0019\u00051AH]8pizJ\u0011aC\u0005\u0003\u0013)I!a\u0007\u0005\n\u0005eQ\u0012BA\u0018\u0019\u0003\u001d\u0001\u0018mY6bO\u0016L!!\r\u001a\u0003\tI+7\r\u001e\u0006\u0003_aA\u0001\u0002\u000e\u0001\u0003\u0002\u0003\u0006I!I\u0001\u0006e\u0016\u001cG\u000f\t\u0005\tm\u0001\u0011\t\u0011)A\u0005o\u0005A\u0001O]8he\u0016\u001c8\u000f\u0005\u00029w5\t\u0011H\u0003\u0002;5\u0005!A-\u0019;b\u0013\ta\u0014HA\u0007ECR\f7\u000b\\8u\r2|\u0017\r\u001e\u0005\u0006}\u0001!\taP\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0007\u0001\u00135\t\u0005\u0002B\u00015\t!\u0001C\u0003 {\u0001\u0007\u0011\u0005C\u00037{\u0001\u0007q\u0007C\u0004F\u0001\t\u0007I\u0011\u0001$\u0002\u000fQ,\u0007\u0010^;sKV\tq\t\u0005\u0002I\u00136\t\u0001$\u0003\u0002K1\t11\u000b\u001d:ji\u0016Da\u0001\u0014\u0001!\u0002\u00139\u0015\u0001\u0003;fqR,(/\u001a\u0011\t\u000b9\u0003A\u0011I(\u0002\u001b!\fg\u000e\u001a7f)>|G\u000e^5q)\r\u00016\u000b\u0017\t\u0003\u001fEK!A\u0015\t\u0003\tUs\u0017\u000e\u001e\u0005\u0006)6\u0003\r!V\u0001\u0002aB\u0011!EV\u0005\u0003/J\u0012Q\u0001U8j]RDQ!W'A\u0002i\u000b1\u0001^5q!\rY\u0006MY\u0007\u00029*\u0011QLX\u0001\b[V$\u0018M\u00197f\u0015\ty\u0006#\u0001\u0006d_2dWm\u0019;j_:L!!\u0019/\u0003\u00175+H/\u00192mK2K7\u000f\u001e\t\u0003G\u001at!a\u00043\n\u0005\u0015\u0004\u0012A\u0002)sK\u0012,g-\u0003\u0002hQ\n11\u000b\u001e:j]\u001eT!!\u001a\t\t\u000b)\u0004A\u0011I6\u0002\t\u0011\u0014\u0018m\u001e\u000b\u0004!2t\u0007\"B7j\u0001\u0004)\u0016!B7pkN,\u0007\"B8j\u0001\u0004\u0001\u0018a\u00029beRL\u0017\r\u001c\t\u0003\u001fEL!A\u001d\t\u0003\u000b\u0019cw.\u0019;")
public class WidgetApiaryProgress implements Widget
{
    private final BaseRect<Object> rect;
    private final DataSlotFloat progress;
    private final Sprite texture;
    private WidgetContainer parent;
    
    public void mouseClicked(final BasePoint<Object> p, final int button) {
        Widget$class.mouseClicked((Widget)this, (BasePoint)p, button);
    }
    
    public boolean keyTyped(final char c, final int i) {
        return Widget$class.keyTyped((Widget)this, c, i);
    }
    
    public void drawBackground(final BasePoint<Object> mouse) {
        Widget$class.drawBackground((Widget)this, (BasePoint)mouse);
    }
    
    public void looseFocus() {
        Widget$class.looseFocus((Widget)this);
    }
    
    public WidgetContainer parent() {
        return this.parent;
    }
    
    public void parent_$eq(final WidgetContainer x$1) {
        this.parent = x$1;
    }
    
    public void init(final WidgetContainer p) {
        BaseWidget$class.init((BaseWidget)this, p);
    }
    
    public BaseRect<Object> rect() {
        return this.rect;
    }
    
    public Sprite texture() {
        return this.texture;
    }
    
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        tip.$plus$eq((Object)new StringOps(Predef$.MODULE$.augmentString("%.0f%%")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToFloat(BoxesRunTime.unboxToFloat(this.progress.value()) * 100) })));
    }
    
    public void draw(final BasePoint<Object> mouse, final float partial) {
        if (BoxesRunTime.unboxToFloat(this.progress.value()) > 0) {
            final WidgetContainer qual$1 = this.parent();
            final BaseRect x$1 = this.rect();
            final Sprite x$2 = this.texture();
            final float x$3 = 0.0f;
            final float x$4 = 0.0f;
            final float x$5 = BoxesRunTime.unboxToFloat(this.progress.value());
            final float x$6 = 1.0f;
            final Color x$7 = qual$1.drawTextureInterpolate$default$7();
            qual$1.drawTextureInterpolate(x$1, (Texture)x$2, x$3, x$4, x$5, x$6, x$7);
        }
    }
    
    public WidgetApiaryProgress(final BaseRect<Object> rect, final DataSlotFloat progress) {
        this.rect = rect;
        this.progress = progress;
        BaseWidget$class.$init$((BaseWidget)this);
        Widget$class.$init$((Widget)this);
        this.texture = Textures$.MODULE$.whiteProgress(BoxesRunTime.unboxToFloat(rect.w()));
    }
}
