// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import net.bdew.lib.gui.Color;
import net.minecraftforge.fluids.FluidStack;
import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.gui.Color$;
import scala.collection.Seq;
import net.bdew.lib.DecFormat$;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import net.bdew.lib.Misc$;
import scala.collection.mutable.MutableList;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.data.DataSlotTankBase;
import net.bdew.lib.gui.Texture;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001)4A!\u0001\u0002\u0001\u001b\t\u0001r+\u001b3hKR4E.^5e\u000f\u0006,x-\u001a\u0006\u0003\u0007\u0011\tqa^5eO\u0016$8O\u0003\u0002\u0006\r\u0005\u0019q-^5\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001a\u0002\u0006\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\u0011\u0005U1R\"\u0001\u0002\n\u0005]\u0011!AB,jI\u001e,G\u000f\u0003\u0005\u001a\u0001\t\u0015\r\u0011\"\u0001\u001b\u0003\u0011\u0011Xm\u0019;\u0016\u0003m\u0001\"\u0001\b\u0016\u000f\u0005uAcB\u0001\u0010(\u001d\tybE\u0004\u0002!K9\u0011\u0011\u0005J\u0007\u0002E)\u00111\u0005D\u0001\u0007yI|w\u000e\u001e \n\u0003-I!!\u0003\u0006\n\u0005\u001dA\u0011BA\u0003\u0007\u0013\tIC!A\u0004qC\u000e\\\u0017mZ3\n\u0005-b#\u0001\u0002*fGRT!!\u000b\u0003\t\u00119\u0002!\u0011!Q\u0001\nm\tQA]3di\u0002B\u0001\u0002\r\u0001\u0003\u0002\u0003\u0006I!M\u0001\b_Z,'\u000f\\1z!\t\u00114'D\u0001\u0005\u0013\t!DAA\u0004UKb$XO]3\t\u0011Y\u0002!\u0011!Q\u0001\n]\nQ\u0001Z*m_R\u0004\"\u0001O\u001e\u000e\u0003eR!A\u000f\u0004\u0002\t\u0011\fG/Y\u0005\u0003ye\u0012\u0001\u0003R1uCNcw\u000e\u001e+b].\u0014\u0015m]3\t\u000by\u0002A\u0011A \u0002\rqJg.\u001b;?)\u0011\u0001\u0015IQ\"\u0011\u0005U\u0001\u0001\"B\r>\u0001\u0004Y\u0002\"\u0002\u0019>\u0001\u0004\t\u0004\"\u0002\u001c>\u0001\u00049\u0004\"B#\u0001\t\u00032\u0015!\u00045b]\u0012dW\rV8pYRL\u0007\u000fF\u0002H\u0015>\u0003\"a\u0004%\n\u0005%\u0003\"\u0001B+oSRDQa\u0013#A\u00021\u000b\u0011\u0001\u001d\t\u000395K!A\u0014\u0017\u0003\u000bA{\u0017N\u001c;\t\u000bA#\u0005\u0019A)\u0002\u0007QL\u0007\u000fE\u0002S/fk\u0011a\u0015\u0006\u0003)V\u000bq!\\;uC\ndWM\u0003\u0002W!\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005a\u001b&aC'vi\u0006\u0014G.\u001a'jgR\u0004\"AW/\u000f\u0005=Y\u0016B\u0001/\u0011\u0003\u0019\u0001&/\u001a3fM&\u0011al\u0018\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005q\u0003\u0002\"B1\u0001\t\u0003\u0012\u0017\u0001\u00023sC^$2aR2f\u0011\u0015!\u0007\r1\u0001M\u0003\u0015iw.^:f\u0011\u00151\u0007\r1\u0001h\u0003\u001d\u0001\u0018M\u001d;jC2\u0004\"a\u00045\n\u0005%\u0004\"!\u0002$m_\u0006$\b")
public class WidgetFluidGauge implements Widget
{
    private final BaseRect<Object> rect;
    private final Texture overlay;
    private final DataSlotTankBase dSlot;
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
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        if (this.dSlot.getFluid() == null) {
            tip.$plus$eq((Object)Misc$.MODULE$.toLocal("bdlib.label.empty"));
        }
        else {
            tip.$plus$eq((Object)this.dSlot.getFluid().getFluid().getLocalizedName(this.dSlot.getFluid()));
            tip.$plus$eq((Object)new StringOps(Predef$.MODULE$.augmentString("%s/%s mB")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { DecFormat$.MODULE$.round(this.dSlot.getFluidAmount()), DecFormat$.MODULE$.round(this.dSlot.getCapacity()) })));
        }
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        final FluidStack fStack = this.dSlot.getFluid();
        if (fStack != null) {
            final Color color = Color$.MODULE$.fromInt(Misc$.MODULE$.getFluidColor(fStack));
            final Texture icon = Misc$.MODULE$.getFluidIcon(fStack);
            float fillHeight = (this.dSlot.getCapacity() > 0) ? (BoxesRunTime.unboxToFloat(this.rect().h()) * fStack.amount / this.dSlot.getCapacity()) : 0.0f;
            int yStart = 0;
            while (fillHeight > 0) {
                if (fillHeight > 16) {
                    this.parent().drawTexture(new BaseRect<Object>(this.rect().x(), BoxesRunTime.boxToFloat(BoxesRunTime.unboxToFloat(this.rect().y2()) - 16 - yStart), this.rect().w(), BoxesRunTime.boxToFloat(16.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$), icon, color);
                    fillHeight -= 16;
                }
                else {
                    this.parent().drawTextureInterpolate(new BaseRect<Object>(this.rect().x(), BoxesRunTime.boxToFloat(BoxesRunTime.unboxToFloat(this.rect().y2()) - 16 - yStart), this.rect().w(), BoxesRunTime.boxToFloat(16.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$), icon, 0.0f, 1 - fillHeight / 16, 1.0f, 1.0f, color);
                    fillHeight = 0.0f;
                }
                yStart += 16;
            }
        }
        if (this.overlay != null) {
            final WidgetContainer qual$1 = this.parent();
            final BaseRect x$1 = this.rect();
            final Texture x$2 = this.overlay;
            final Color x$3 = qual$1.drawTexture$default$3();
            qual$1.drawTexture(x$1, x$2, x$3);
        }
    }
    
    public WidgetFluidGauge(final BaseRect<Object> rect, final Texture overlay, final DataSlotTankBase dSlot) {
        this.rect = rect;
        this.overlay = overlay;
        this.dSlot = dSlot;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
    }
}
