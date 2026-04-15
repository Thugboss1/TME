// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.apiary;

import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import scala.collection.immutable.List$;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import scala.collection.immutable.List;
import scala.collection.TraversableOnce;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.IconWrapper;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.Sprite;
import forestry.api.core.ForestryAPI;
import net.bdew.lib.gui.Texture$;
import net.bdew.lib.gui.Texture;
import net.bdew.gendustry.gui.Textures;
import com.google.common.collect.ImmutableSet;
import scala.Function1;
import scala.math.Ordering;
import java.util.Set;
import scala.collection.JavaConversions$;
import scala.collection.LinearSeqOptimized;
import net.bdew.lib.Client$;
import forestry.api.core.IErrorState;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import net.bdew.lib.gui.widgets.Widget$class;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001m4A!\u0001\u0002\u0001\u001b\tYq+\u001b3hKR,%O]8s\u0015\t\u0019A!\u0001\u0004ba&\f'/\u001f\u0006\u0003\u000b\u0019\t\u0001\"\\1dQ&tWm\u001d\u0006\u0003\u000f!\t\u0011bZ3oIV\u001cHO]=\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u00019!\u0002CA\b\u0013\u001b\u0005\u0001\"\"A\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005M\u0001\"AB!osJ+g\r\u0005\u0002\u001695\taC\u0003\u0002\u00181\u00059q/\u001b3hKR\u001c(BA\r\u001b\u0003\r9W/\u001b\u0006\u00037!\t1\u0001\\5c\u0013\tibC\u0001\u0004XS\u0012<W\r\u001e\u0005\t?\u0001\u0011\t\u0011)A\u0005A\u0005\t\u0001\u0010\u0005\u0002\u0010C%\u0011!\u0005\u0005\u0002\u0004\u0013:$\b\u0002\u0003\u0013\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0011\u0002\u0003eD\u0001b\u0001\u0001\u0003\u0002\u0003\u0006IA\n\t\u0003O!j\u0011AA\u0005\u0003S\t\u0011!\u0002V5mK\u0006\u0003\u0018.\u0019:z\u0011\u0015Y\u0003\u0001\"\u0001-\u0003\u0019a\u0014N\\5u}Q!QFL\u00181!\t9\u0003\u0001C\u0003 U\u0001\u0007\u0001\u0005C\u0003%U\u0001\u0007\u0001\u0005C\u0003\u0004U\u0001\u0007a\u0005C\u00043\u0001\t\u0007I\u0011A\u001a\u0002\tI,7\r^\u000b\u0002iA\u0011Qg\u0011\b\u0003m\u0005s!a\u000e!\u000f\u0005azdBA\u001d?\u001d\tQT(D\u0001<\u0015\taD\"\u0001\u0004=e>|GOP\u0005\u0002\u0017%\u0011\u0011BC\u0005\u00037!I!!\u0007\u000e\n\u0005\tC\u0012a\u00029bG.\fw-Z\u0005\u0003\t\u0016\u0013AAU3di*\u0011!\t\u0007\u0005\u0007\u000f\u0002\u0001\u000b\u0011\u0002\u001b\u0002\u000bI,7\r\u001e\u0011\t\u000b%\u0003A\u0011\u0001&\u0002#\u001d,G\u000fR5ta2\f\u00170\u001a3FeJ|'/F\u0001L!\ta5+D\u0001N\u0015\tqu*\u0001\u0003d_J,'B\u0001)R\u0003\r\t\u0007/\u001b\u0006\u0002%\u0006Aam\u001c:fgR\u0014\u00180\u0003\u0002U\u001b\nY\u0011*\u0012:s_J\u001cF/\u0019;f\u0011\u00151\u0006\u0001\"\u0011X\u0003\u0011!'/Y<\u0015\u0007a[\u0006\r\u0005\u0002\u00103&\u0011!\f\u0005\u0002\u0005+:LG\u000fC\u0003]+\u0002\u0007Q,A\u0003n_V\u001cX\r\u0005\u00026=&\u0011q,\u0012\u0002\u0006!>Lg\u000e\u001e\u0005\u0006CV\u0003\rAY\u0001\ba\u0006\u0014H/[1m!\ty1-\u0003\u0002e!\t)a\t\\8bi\")a\r\u0001C!O\u0006i\u0001.\u00198eY\u0016$vn\u001c7uSB$2\u0001\u00175k\u0011\u0015IW\r1\u0001^\u0003\u0005\u0001\b\"B6f\u0001\u0004a\u0017a\u0001;jaB\u0019QN\u001d;\u000e\u00039T!a\u001c9\u0002\u000f5,H/\u00192mK*\u0011\u0011\u000fE\u0001\u000bG>dG.Z2uS>t\u0017BA:o\u0005-iU\u000f^1cY\u0016d\u0015n\u001d;\u0011\u0005UDhBA\bw\u0013\t9\b#\u0001\u0004Qe\u0016$WMZ\u0005\u0003sj\u0014aa\u0015;sS:<'BA<\u0011\u0001")
public class WidgetError implements Widget
{
    private final TileApiary apiary;
    private final BaseRect<Object> rect;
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
    
    public IErrorState getDisplayedError() {
        final ImmutableSet errors = this.apiary.getErrorLogic().getErrorStates();
        final int pos = (int)(Client$.MODULE$.world().func_82737_E() / 40L % errors.size());
        return (IErrorState)((LinearSeqOptimized)JavaConversions$.MODULE$.asScalaSet((Set)errors).toList().sortBy((Function1)new WidgetError$$anonfun$getDisplayedError.WidgetError$$anonfun$getDisplayedError$1(this), (Ordering)Ordering.Ordering$Short$.MODULE$)).apply(pos);
    }
    
    public void draw(final BasePoint<Object> mouse, final float partial) {
        if (this.apiary.errorConditions().isOk()) {
            final WidgetContainer qual$1 = this.parent();
            final BaseRect x$3 = this.rect();
            final Sprite x$4 = Textures.Textures$errors$.MODULE$.ok();
            final Color x$5 = qual$1.drawTexture$default$3();
            qual$1.drawTexture(x$3, (Texture)x$4, x$5);
        }
        else {
            final WidgetContainer qual$2 = this.parent();
            final BaseRect x$6 = this.rect();
            final IconWrapper x$7 = Texture$.MODULE$.apply(ForestryAPI.textureManager.getGuiTextureMap(), this.getDisplayedError().getSprite());
            final Color x$8 = qual$2.drawTexture$default$3();
            qual$2.drawTexture(x$6, (Texture)x$7, x$8);
        }
    }
    
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        tip.$plus$plus$eq((TraversableOnce)((List)((TraversableOnce)DataSlotVal$.MODULE$.slot2val((DataSlotVal)this.apiary.errorConditions())).toList().sortBy((Function1)new WidgetError$$anonfun$handleTooltip.WidgetError$$anonfun$handleTooltip$1(this), (Ordering)Ordering.Ordering$Short$.MODULE$)).map((Function1)new WidgetError$$anonfun$handleTooltip.WidgetError$$anonfun$handleTooltip$2(this), List$.MODULE$.canBuildFrom()));
        tip.$plus$plus$eq((TraversableOnce)this.apiary.getStats());
    }
    
    public WidgetError(final int x, final int y, final TileApiary apiary) {
        this.apiary = apiary;
        BaseWidget$class.$init$((BaseWidget)this);
        Widget$class.$init$((Widget)this);
        this.rect = (BaseRect<Object>)new BaseRect((Object)BoxesRunTime.boxToFloat((float)x), (Object)BoxesRunTime.boxToFloat((float)y), (Object)BoxesRunTime.boxToFloat(16.0f), (Object)BoxesRunTime.boxToFloat(16.0f), (Numeric)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
}
