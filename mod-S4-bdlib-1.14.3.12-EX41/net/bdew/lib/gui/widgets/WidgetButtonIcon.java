// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.Minecraft;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.Color;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import net.bdew.lib.gui.Texture;
import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005]a\u0001B\u0001\u0003\u00015\u0011\u0001cV5eO\u0016$()\u001e;u_:L5m\u001c8\u000b\u0005\r!\u0011aB<jI\u001e,Go\u001d\u0006\u0003\u000b\u0019\t1aZ;j\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0019\u0001A\u0004\u000b\u0011\u0005=\u0011R\"\u0001\t\u000b\u0003E\tQa]2bY\u0006L!a\u0005\t\u0003\r\u0005s\u0017PU3g!\t)b#D\u0001\u0003\u0013\t9\"A\u0001\u0004XS\u0012<W\r\u001e\u0005\t3\u0001\u0011\t\u0011)A\u00055\u0005\t\u0001\u000f\u0005\u0002\u001cS9\u0011Ad\n\b\u0003;\u0019r!AH\u0013\u000f\u0005}!cB\u0001\u0011$\u001b\u0005\t#B\u0001\u0012\r\u0003\u0019a$o\\8u}%\t1\"\u0003\u0002\n\u0015%\u0011q\u0001C\u0005\u0003\u000b\u0019I!\u0001\u000b\u0003\u0002\u000fA\f7m[1hK&\u0011!f\u000b\u0002\u0006!>Lg\u000e\u001e\u0006\u0003Q\u0011A\u0001\"\f\u0001\u0003\u0002\u0003\u0006IAL\u0001\bG2L7m[3e!\u0011yq&\r\u001a\n\u0005A\u0002\"!\u0003$v]\u000e$\u0018n\u001c82!\t)\u0002\u0001\u0005\u0002\u0010g%\u0011A\u0007\u0005\u0002\u0005+:LG\u000f\u0003\u00057\u0001\t\u0005\t\u0015!\u00038\u0003\u001d\u0011\u0017m]3UKb\u0004\"\u0001O\u001d\u000e\u0003\u0011I!A\u000f\u0003\u0003\u000fQ+\u0007\u0010^;sK\"AA\b\u0001B\u0001B\u0003%q'\u0001\u0005i_Z,'\u000fV3y\u0011\u0015q\u0004\u0001\"\u0001@\u0003\u0019a\u0014N\\5u}Q)\u0011\u0007Q!C\u0007\")\u0011$\u0010a\u00015!)Q&\u0010a\u0001]!)a'\u0010a\u0001o!)A(\u0010a\u0001o!9Q\t\u0001b\u0001\n\u00031\u0015\u0001\u0002:fGR,\u0012a\u0012\t\u0004q!S\u0015BA%\u0005\u0005!\u0011\u0015m]3SK\u000e$\bCA\bL\u0013\ta\u0005CA\u0003GY>\fG\u000f\u0003\u0004O\u0001\u0001\u0006IaR\u0001\u0006e\u0016\u001cG\u000f\t\u0005\b!\u0002\u0011\r\u0011\"\u0001G\u0003!I7m\u001c8SK\u000e$\bB\u0002*\u0001A\u0003%q)A\u0005jG>t'+Z2uA!IA\u000b\u0001a\u0001\u0002\u0004%\t!V\u0001\u0005S\u000e|g.F\u00018\u0011%9\u0006\u00011AA\u0002\u0013\u0005\u0001,\u0001\u0005jG>tw\fJ3r)\t\u0011\u0014\fC\u0004[-\u0006\u0005\t\u0019A\u001c\u0002\u0007a$\u0013\u0007\u0003\u0004]\u0001\u0001\u0006KaN\u0001\u0006S\u000e|g\u000e\t\u0005\n=\u0002\u0001\r\u00111A\u0005\u0002}\u000bQ\u0001[8wKJ,\u0012\u0001\u0019\t\u0003C\u0012t!a\u00042\n\u0005\r\u0004\u0012A\u0002)sK\u0012,g-\u0003\u0002fM\n11\u000b\u001e:j]\u001eT!a\u0019\t\t\u0013!\u0004\u0001\u0019!a\u0001\n\u0003I\u0017!\u00035pm\u0016\u0014x\fJ3r)\t\u0011$\u000eC\u0004[O\u0006\u0005\t\u0019\u00011\t\r1\u0004\u0001\u0015)\u0003a\u0003\u0019AwN^3sA!)a\u000e\u0001C!_\u0006!AM]1x)\r\u0011\u0004O\u001d\u0005\u0006c6\u0004\rAG\u0001\u0006[>,8/\u001a\u0005\u0006g6\u0004\rAS\u0001\ba\u0006\u0014H/[1m\u0011\u0015)\b\u0001\"\u0011w\u00035A\u0017M\u001c3mKR{w\u000e\u001c;jaR\u0019!g\u001e=\t\u000be!\b\u0019\u0001\u000e\t\u000be$\b\u0019\u0001>\u0002\u0007QL\u0007\u000f\u0005\u0003|\u0003\u0003\u0001W\"\u0001?\u000b\u0005ut\u0018aB7vi\u0006\u0014G.\u001a\u0006\u0003\u007fB\t!bY8mY\u0016\u001cG/[8o\u0013\r\t\u0019\u0001 \u0002\f\u001bV$\u0018M\u00197f\u0019&\u001cH\u000fC\u0004\u0002\b\u0001!\t%!\u0003\u0002\u00195|Wo]3DY&\u001c7.\u001a3\u0015\u000bI\nY!!\u0004\t\re\t)\u00011\u0001\u001b\u0011!\ty!!\u0002A\u0002\u0005E\u0011A\u00022viR|g\u000eE\u0002\u0010\u0003'I1!!\u0006\u0011\u0005\rIe\u000e\u001e")
public class WidgetButtonIcon implements Widget
{
    private final Function1<WidgetButtonIcon, BoxedUnit> clicked;
    private final Texture baseTex;
    private final Texture hoverTex;
    private final BaseRect<Object> rect;
    private final BaseRect<Object> iconRect;
    private Texture icon;
    private String hover;
    private WidgetContainer parent;
    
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
    
    public BaseRect<Object> iconRect() {
        return this.iconRect;
    }
    
    public Texture icon() {
        return this.icon;
    }
    
    public void icon_$eq(final Texture x$1) {
        this.icon = x$1;
    }
    
    public String hover() {
        return this.hover;
    }
    
    public void hover_$eq(final String x$1) {
        this.hover = x$1;
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        if (this.rect().contains(mouse)) {
            final WidgetContainer qual$1 = this.parent();
            final BaseRect x$1 = this.rect();
            final Texture x$2 = this.hoverTex;
            final Color x$3 = qual$1.drawTexture$default$3();
            qual$1.drawTexture(x$1, x$2, x$3);
        }
        else {
            final WidgetContainer qual$2 = this.parent();
            final BaseRect x$4 = this.rect();
            final Texture x$5 = this.baseTex;
            final Color x$6 = qual$2.drawTexture$default$3();
            qual$2.drawTexture(x$4, x$5, x$6);
        }
        if (this.icon() != null) {
            final WidgetContainer qual$3 = this.parent();
            final BaseRect x$7 = this.iconRect();
            final Texture x$8 = this.icon();
            final Color x$9 = qual$3.drawTexture$default$3();
            qual$3.drawTexture(x$7, x$8, x$9);
        }
    }
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        if (this.hover() != null && new StringOps(Predef$.MODULE$.augmentString(this.hover())).$greater((Object)"")) {
            tip.$plus$eq((Object)this.hover());
        }
    }
    
    @Override
    public void mouseClicked(final BasePoint<Object> p, final int button) {
        Minecraft.func_71410_x().func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
        this.clicked.apply((Object)this);
    }
    
    public WidgetButtonIcon(final BasePoint<Object> p, final Function1<WidgetButtonIcon, BoxedUnit> clicked, final Texture baseTex, final Texture hoverTex) {
        this.clicked = clicked;
        this.baseTex = baseTex;
        this.hoverTex = hoverTex;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.rect = new BaseRect<Object>(p, BoxesRunTime.boxToFloat(16.0f), BoxesRunTime.boxToFloat(16.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
        this.iconRect = new BaseRect<Object>((BasePoint<Object>)p.$plus(BoxesRunTime.boxToFloat(1.0f), BoxesRunTime.boxToFloat(1.0f)), BoxesRunTime.boxToFloat(14.0f), BoxesRunTime.boxToFloat(14.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
}
