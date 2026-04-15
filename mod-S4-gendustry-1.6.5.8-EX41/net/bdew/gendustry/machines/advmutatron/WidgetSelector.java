// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.advmutatron;

import net.bdew.gendustry.gui.Textures$;
import scala.math.Numeric;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.package$;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import net.bdew.lib.gui.widgets.Widget$class;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.Sprite;
import net.bdew.lib.gui.BaseRect;
import net.bdew.lib.data.DataSlotInt;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001\u00154A!\u0001\u0002\u0001\u001b\tqq+\u001b3hKR\u001cV\r\\3di>\u0014(BA\u0002\u0005\u0003-\tGM^7vi\u0006$(o\u001c8\u000b\u0005\u00151\u0011\u0001C7bG\"Lg.Z:\u000b\u0005\u001dA\u0011!C4f]\u0012,8\u000f\u001e:z\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0014\u0007\u0001qA\u0003\u0005\u0002\u0010%5\t\u0001CC\u0001\u0012\u0003\u0015\u00198-\u00197b\u0013\t\u0019\u0002C\u0001\u0004B]f\u0014VM\u001a\t\u0003+qi\u0011A\u0006\u0006\u0003/a\tqa^5eO\u0016$8O\u0003\u0002\u001a5\u0005\u0019q-^5\u000b\u0005mA\u0011a\u00017jE&\u0011QD\u0006\u0002\u0007/&$w-\u001a;\t\u0011}\u0001!\u0011!Q\u0001\n\u0001\naa\u001c:jO&t\u0007CA\u00110\u001d\t\u0011SF\u0004\u0002$Y9\u0011Ae\u000b\b\u0003K)r!AJ\u0015\u000e\u0003\u001dR!\u0001\u000b\u0007\u0002\rq\u0012xn\u001c;?\u0013\u0005Y\u0011BA\u0005\u000b\u0013\tY\u0002\"\u0003\u0002\u001a5%\u0011a\u0006G\u0001\ba\u0006\u001c7.Y4f\u0013\t\u0001\u0014GA\u0003Q_&tGO\u0003\u0002/1!A1\u0007\u0001B\u0001B\u0003%A'A\u0003e'2|G\u000f\u0005\u00026q5\taG\u0003\u000285\u0005!A-\u0019;b\u0013\tIdGA\u0006ECR\f7\u000b\\8u\u0013:$\b\u0002C\u001e\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u001f\u0002\u0015Mdw\u000e^(gMN,G\u000f\u0005\u0002\u0010{%\u0011a\b\u0005\u0002\u0004\u0013:$\b\"\u0002!\u0001\t\u0003\t\u0015A\u0002\u001fj]&$h\b\u0006\u0003C\t\u00163\u0005CA\"\u0001\u001b\u0005\u0011\u0001\"B\u0010@\u0001\u0004\u0001\u0003\"B\u001a@\u0001\u0004!\u0004\"B\u001e@\u0001\u0004a\u0004b\u0002%\u0001\u0005\u0004%\t!S\u0001\u0005e\u0016\u001cG/F\u0001K!\rYEJT\u0007\u00021%\u0011Q\n\u0007\u0002\t\u0005\u0006\u001cXMU3diB\u0011qbT\u0005\u0003!B\u0011QA\u00127pCRDaA\u0015\u0001!\u0002\u0013Q\u0015!\u0002:fGR\u0004\u0003b\u0002+\u0001\u0005\u0004%\t!V\u0001\bi\u0016DH/\u001e:f+\u00051\u0006CA&X\u0013\tA\u0006D\u0001\u0004TaJLG/\u001a\u0005\u00075\u0002\u0001\u000b\u0011\u0002,\u0002\u0011Q,\u0007\u0010^;sK\u0002BQ\u0001\u0018\u0001\u0005Bu\u000bA\u0001\u001a:boR\u0019a,Y2\u0011\u0005=y\u0016B\u00011\u0011\u0005\u0011)f.\u001b;\t\u000b\t\\\u0006\u0019\u0001\u0011\u0002\u000b5|Wo]3\t\u000b\u0011\\\u0006\u0019\u0001(\u0002\u000fA\f'\u000f^5bY\u0002")
public class WidgetSelector implements Widget
{
    private final DataSlotInt dSlot;
    private final int slotOffset;
    private final BaseRect<Object> rect;
    private final Sprite texture;
    private WidgetContainer parent;
    
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        Widget$class.handleTooltip((Widget)this, (BasePoint)p, (MutableList)tip);
    }
    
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
    
    public void draw(final BasePoint<Object> mouse, final float partial) {
        if (BoxesRunTime.unboxToInt(DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.dSlot)) > 0) {
            final WidgetContainer qual$1 = this.parent();
            final BaseRect x$1 = package$.MODULE$.Rect(BoxesRunTime.unboxToFloat(this.rect().origin().x()) + (BoxesRunTime.unboxToInt(this.dSlot.value()) + this.slotOffset) * 18, BoxesRunTime.unboxToFloat(this.rect().origin().y()), 18.0f, 18.0f);
            final Sprite x$2 = this.texture();
            final Color x$3 = qual$1.drawTexture$default$3();
            qual$1.drawTexture(x$1, (Texture)x$2, x$3);
        }
    }
    
    public WidgetSelector(final BasePoint<Object> origin, final DataSlotInt dSlot, final int slotOffset) {
        this.dSlot = dSlot;
        this.slotOffset = slotOffset;
        BaseWidget$class.$init$((BaseWidget)this);
        Widget$class.$init$((Widget)this);
        this.rect = (BaseRect<Object>)new BaseRect((BasePoint)origin, (Object)BoxesRunTime.boxToFloat(0.0f), (Object)BoxesRunTime.boxToFloat(0.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$);
        this.texture = Textures$.MODULE$.slotSelect();
    }
}
