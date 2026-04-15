// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import net.bdew.lib.gui.Color;
import scala.MatchError;
import scala.runtime.BoxedUnit;
import net.bdew.lib.gui.Direction$;
import scala.runtime.TraitSetter;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import scala.math.Numeric;
import net.bdew.lib.data.mixins.DataSlotNumeric;
import scala.Enumeration;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001y4A!\u0001\u0002\u0001\u001b\t\u0011r+\u001b3hKR4\u0015\u000e\u001c7ECR\f7\u000b\\8u\u0015\t\u0019A!A\u0004xS\u0012<W\r^:\u000b\u0005\u00151\u0011aA4vS*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001)\"A\u0004(\u0014\u0007\u0001yQ\u0003\u0005\u0002\u0011'5\t\u0011CC\u0001\u0013\u0003\u0015\u00198-\u00197b\u0013\t!\u0012C\u0001\u0004B]f\u0014VM\u001a\t\u0003-]i\u0011AA\u0005\u00031\t\u0011aaV5eO\u0016$\b\u0002\u0003\u000e\u0001\u0005\u000b\u0007I\u0011A\u000e\u0002\tI,7\r^\u000b\u00029A\u0011Qd\u000b\b\u0003=%r!a\b\u0015\u000f\u0005\u0001:cBA\u0011'\u001d\t\u0011S%D\u0001$\u0015\t!C\"\u0001\u0004=e>|GOP\u0005\u0002\u0017%\u0011\u0011BC\u0005\u0003\u000f!I!!\u0002\u0004\n\u0005)\"\u0011a\u00029bG.\fw-Z\u0005\u0003Y5\u0012AAU3di*\u0011!\u0006\u0002\u0005\t_\u0001\u0011\t\u0011)A\u00059\u0005)!/Z2uA!A\u0011\u0007\u0001BC\u0002\u0013\u0005!'A\u0004uKb$XO]3\u0016\u0003M\u0002\"\u0001N\u001b\u000e\u0003\u0011I!A\u000e\u0003\u0003\u000fQ+\u0007\u0010^;sK\"A\u0001\b\u0001B\u0001B\u0003%1'\u0001\u0005uKb$XO]3!\u0011!Q\u0004A!A!\u0002\u0013Y\u0014a\u00013jeB\u0011Ah\u0010\b\u0003iuJ!A\u0010\u0003\u0002\u0013\u0011K'/Z2uS>t\u0017B\u0001!B\u0005%!\u0015N]3di&|gN\u0003\u0002?\t!A1\t\u0001B\u0001B\u0003%A)A\u0003e'2|G\u000fE\u0002F\u00152k\u0011A\u0012\u0006\u0003\u000f\"\u000ba!\\5yS:\u001c(BA%\u0007\u0003\u0011!\u0017\r^1\n\u0005-3%a\u0004#bi\u0006\u001cFn\u001c;Ok6,'/[2\u0011\u00055sE\u0002\u0001\u0003\u0006\u001f\u0002\u0011\r\u0001\u0015\u0002\u0002)F\u0011\u0011\u000b\u0016\t\u0003!IK!aU\t\u0003\u000f9{G\u000f[5oOB\u0011\u0001#V\u0005\u0003-F\u00111!\u00118z\u0011!A\u0006A!A!\u0002\u0013a\u0015AB7bqZ\u000bG\u000e\u0003\u0005[\u0001\t\u0005\t\u0015a\u0003\\\u0003\rqW/\u001c\t\u00049\u0002deBA/`\u001d\t\u0011c,C\u0001\u0013\u0013\tQ\u0013#\u0003\u0002bE\n9a*^7fe&\u001c'B\u0001\u0016\u0012\u0011\u0015!\u0007\u0001\"\u0001f\u0003\u0019a\u0014N\\5u}Q1a-\u001b6lY6$\"a\u001a5\u0011\u0007Y\u0001A\nC\u0003[G\u0002\u000f1\fC\u0003\u001bG\u0002\u0007A\u0004C\u00032G\u0002\u00071\u0007C\u0003;G\u0002\u00071\bC\u0003DG\u0002\u0007A\tC\u0003YG\u0002\u0007A\nC\u0003p\u0001\u0011\u0005\u0003/\u0001\u0003ee\u0006<HcA9usB\u0011\u0001C]\u0005\u0003gF\u0011A!\u00168ji\")QO\u001ca\u0001m\u0006)Qn\\;tKB\u0011Qd^\u0005\u0003q6\u0012Q\u0001U8j]RDQA\u001f8A\u0002m\fq\u0001]1si&\fG\u000e\u0005\u0002\u0011y&\u0011Q0\u0005\u0002\u0006\r2|\u0017\r\u001e")
public class WidgetFillDataSlot<T> implements Widget
{
    private final BaseRect<Object> rect;
    private final Texture texture;
    private final Enumeration.Value dir;
    private final DataSlotNumeric<T> dSlot;
    private final T maxVal;
    private final Numeric<T> num;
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
    
    public Texture texture() {
        return this.texture;
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        final float fill = this.num.mkNumericOps(this.dSlot.value()).toFloat() / this.num.mkNumericOps((Object)this.maxVal).toFloat();
        final Enumeration.Value dir = this.dir;
        final Enumeration.Value up = Direction$.MODULE$.UP();
        final Enumeration.Value value = dir;
        Label_0147: {
            if (up == null) {
                if (value != null) {
                    break Label_0147;
                }
            }
            else if (!up.equals(value)) {
                break Label_0147;
            }
            final WidgetContainer qual$1 = this.parent();
            final BaseRect x$1 = this.rect();
            final Texture x$2 = this.texture();
            final float x$3 = 0.0f;
            final float x$4 = 1 - fill;
            final float x$5 = 1.0f;
            final float x$6 = 1.0f;
            final Color x$7 = qual$1.drawTextureInterpolate$default$7();
            qual$1.drawTextureInterpolate(x$1, x$2, x$3, x$4, x$5, x$6, x$7);
            final BoxedUnit unit = BoxedUnit.UNIT;
            return;
        }
        final Enumeration.Value down = Direction$.MODULE$.DOWN();
        final Enumeration.Value value2 = dir;
        Label_0246: {
            if (down == null) {
                if (value2 != null) {
                    break Label_0246;
                }
            }
            else if (!down.equals(value2)) {
                break Label_0246;
            }
            final WidgetContainer qual$2 = this.parent();
            final BaseRect x$8 = this.rect();
            final Texture x$9 = this.texture();
            final float x$10 = 0.0f;
            final float x$11 = 0.0f;
            final float x$12 = 1.0f;
            final float x$13 = fill;
            final Color x$14 = qual$2.drawTextureInterpolate$default$7();
            qual$2.drawTextureInterpolate(x$8, x$9, x$10, x$11, x$12, x$13, x$14);
            final BoxedUnit unit2 = BoxedUnit.UNIT;
            return;
        }
        final Enumeration.Value left = Direction$.MODULE$.LEFT();
        final Enumeration.Value value3 = dir;
        Label_0348: {
            if (left == null) {
                if (value3 != null) {
                    break Label_0348;
                }
            }
            else if (!left.equals(value3)) {
                break Label_0348;
            }
            final WidgetContainer qual$3 = this.parent();
            final BaseRect x$15 = this.rect();
            final Texture x$16 = this.texture();
            final float x$17 = 1 - fill;
            final float x$18 = 0.0f;
            final float x$19 = 1.0f;
            final float x$20 = 1.0f;
            final Color x$21 = qual$3.drawTextureInterpolate$default$7();
            qual$3.drawTextureInterpolate(x$15, x$16, x$17, x$18, x$19, x$20, x$21);
            final BoxedUnit unit3 = BoxedUnit.UNIT;
            return;
        }
        final Enumeration.Value right = Direction$.MODULE$.RIGHT();
        final Enumeration.Value value4 = dir;
        if (right == null) {
            if (value4 != null) {
                throw new MatchError((Object)dir);
            }
        }
        else if (!right.equals(value4)) {
            throw new MatchError((Object)dir);
        }
        final WidgetContainer qual$4 = this.parent();
        final BaseRect x$22 = this.rect();
        final Texture x$23 = this.texture();
        final float x$24 = 0.0f;
        final float x$25 = 0.0f;
        final float x$26 = fill;
        final float x$27 = 1.0f;
        final Color x$28 = qual$4.drawTextureInterpolate$default$7();
        qual$4.drawTextureInterpolate(x$22, x$23, x$24, x$25, x$26, x$27, x$28);
        final BoxedUnit unit4 = BoxedUnit.UNIT;
    }
    
    public WidgetFillDataSlot(final BaseRect<Object> rect, final Texture texture, final Enumeration.Value dir, final DataSlotNumeric<T> dSlot, final T maxVal, final Numeric<T> num) {
        this.rect = rect;
        this.texture = texture;
        this.dir = dir;
        this.dSlot = dSlot;
        this.maxVal = maxVal;
        this.num = num;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
    }
}
