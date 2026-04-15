// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.gui;

import net.bdew.lib.gui.package$;
import scala.math.Numeric;
import scala.collection.Seq;
import java.util.Locale;
import scala.collection.mutable.StringBuilder;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import net.bdew.lib.block.BlockFace;
import net.bdew.lib.Misc$;
import scala.collection.mutable.MutableList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import scala.Option$;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.collection.mutable.Map;
import scala.Function0;
import scala.Function1;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.gui.widgets.BaseWidget;
import net.bdew.lib.gui.widgets.BaseWidget$class;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.widgets.Widget$class;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import net.bdew.lib.multiblock.interact.CIOutputFaces;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.widgets.Widget;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005b\u0001B\u0001\u0003\u00015\u0011\u0001cV5eO\u0016$x*\u001e;qkRL5m\u001c8\u000b\u0005\r!\u0011aA4vS*\u0011QAB\u0001\u000b[VdG/\u001b2m_\u000e\\'BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u001dQ\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\u000b\u001a\u001b\u00051\"BA\f\u0019\u0003\u001d9\u0018\u000eZ4fiNT!a\u0001\u0004\n\u0005i1\"AB,jI\u001e,G\u000f\u0003\u0005\u001d\u0001\t\u0005\t\u0015!\u0003\u001e\u0003\u0005\u0001\bC\u0001\u0010-\u001d\ty\"F\u0004\u0002!S9\u0011\u0011\u0005\u000b\b\u0003E\u001dr!a\t\u0014\u000e\u0003\u0011R!!\n\u0007\u0002\rq\u0012xn\u001c;?\u0013\u0005Y\u0011BA\u0005\u000b\u0013\t9\u0001\"\u0003\u0002\u0004\r%\u00111\u0006G\u0001\ba\u0006\u001c7.Y4f\u0013\ticFA\u0003Q_&tGO\u0003\u0002,1!A\u0001\u0007\u0001B\u0001B\u0003%\u0011'\u0001\u0002uKB\u0011!'N\u0007\u0002g)\u0011A\u0007B\u0001\tS:$XM]1di&\u0011ag\r\u0002\u000e\u0007&{U\u000f\u001e9vi\u001a\u000b7-Z:\t\u0011a\u0002!\u0011!Q\u0001\ne\naa\\;uaV$\bCA\b;\u0013\tY\u0004CA\u0002J]RDQ!\u0010\u0001\u0005\u0002y\na\u0001P5oSRtD\u0003B B\u0005\u000e\u0003\"\u0001\u0011\u0001\u000e\u0003\tAQ\u0001\b\u001fA\u0002uAQ\u0001\r\u001fA\u0002EBQ\u0001\u000f\u001fA\u0002eBq!\u0012\u0001C\u0002\u0013\u0005a)\u0001\u0003sK\u000e$X#A$\u0011\u0007!K5*D\u0001\u0019\u0013\tQ\u0005D\u0001\u0005CCN,'+Z2u!\tyA*\u0003\u0002N!\t)a\t\\8bi\"1q\n\u0001Q\u0001\n\u001d\u000bQA]3di\u0002Bq!\u0015\u0001C\u0002\u0013\u0005a)\u0001\u0005ee\u0006<(+Z2u\u0011\u0019\u0019\u0006\u0001)A\u0005\u000f\u0006IAM]1x%\u0016\u001cG\u000f\t\u0005\u0006+\u0002!\tEV\u0001\u0005IJ\fw\u000fF\u0002X5r\u0003\"a\u0004-\n\u0005e\u0003\"\u0001B+oSRDQa\u0017+A\u0002u\tQ!\\8vg\u0016DQ!\u0018+A\u0002-\u000bq\u0001]1si&\fG\u000eC\u0003`\u0001\u0011\u0005\u0001-\u0001\thKR\u001c\u0016MZ3CY>\u001c7NT1nKR\u0019\u0011-\u001b:\u0011\u0005\t<W\"A2\u000b\u0005\u0011,\u0017\u0001\u00027b]\u001eT\u0011AZ\u0001\u0005U\u00064\u0018-\u0003\u0002iG\n11\u000b\u001e:j]\u001eDQA\u001b0A\u0002-\fQa^8sY\u0012\u0004\"\u0001\u001c9\u000e\u00035T!A\u001b8\u000b\u0005=T\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\tXNA\u0003X_JdG\rC\u0003t=\u0002\u0007A/A\u0002q_N\u0004\"!\u001e>\u000e\u0003YT!a\u001e=\u0002\t5\fG\u000f\u001b\u0006\u0003s:\fA!\u001e;jY&\u00111P\u001e\u0002\t\u00052|7m\u001b)pg\")Q\u0010\u0001C!}\u0006i\u0001.\u00198eY\u0016$vn\u001c7uSB$BaV@\u0002\u0002!)A\u0004 a\u0001;!9\u00111\u0001?A\u0002\u0005\u0015\u0011a\u0001;jaB1\u0011qAA\t\u0003+i!!!\u0003\u000b\t\u0005-\u0011QB\u0001\b[V$\u0018M\u00197f\u0015\r\ty\u0001E\u0001\u000bG>dG.Z2uS>t\u0017\u0002BA\n\u0003\u0013\u00111\"T;uC\ndW\rT5tiB!\u0011qCA\u000f\u001d\ry\u0011\u0011D\u0005\u0004\u00037\u0001\u0012A\u0002)sK\u0012,g-C\u0002i\u0003?Q1!a\u0007\u0011\u0001")
public class WidgetOutputIcon implements Widget
{
    public final CIOutputFaces net$bdew$lib$multiblock$gui$WidgetOutputIcon$$te;
    public final int net$bdew$lib$multiblock$gui$WidgetOutputIcon$$output;
    private final BaseRect<Object> rect;
    private final BaseRect<Object> drawRect;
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
    
    public BaseRect<Object> drawRect() {
        return this.drawRect;
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        final Map faces = this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$te.outputFaces().inverted();
        faces.get((Object)BoxesRunTime.boxToInteger(this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$output)).map((Function1)new WidgetOutputIcon$$anonfun$draw.WidgetOutputIcon$$anonfun$draw$2(this)).getOrElse((Function0)new WidgetOutputIcon$$anonfun$draw.WidgetOutputIcon$$anonfun$draw$1(this));
    }
    
    public String getSafeBlockName(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return (String)Option$.MODULE$.apply((Object)state.func_177230_c().func_185473_a(((TileEntity)this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$te).func_145831_w(), pos, state)).map((Function1)new WidgetOutputIcon$$anonfun$getSafeBlockName.WidgetOutputIcon$$anonfun$getSafeBlockName$1(this)).getOrElse((Function0)new WidgetOutputIcon$$anonfun$getSafeBlockName.WidgetOutputIcon$$anonfun$getSafeBlockName$2(this, state));
    }
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        final Map faces = this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$te.outputFaces().inverted();
        tip.$plus$eq((Object)Misc$.MODULE$.toLocal((String)this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$te.resources().unlocalizedOutputName().apply((Object)BoxesRunTime.boxToInteger(this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$output))));
        if (faces.isDefinedAt((Object)BoxesRunTime.boxToInteger(this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$output))) {
            final BlockFace bf = (BlockFace)faces.apply((Object)BoxesRunTime.boxToInteger(this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$output));
            tip.$plus$eq((Object)this.getSafeBlockName(((TileEntity)this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$te).func_145831_w(), bf.target()));
            tip.$plus$eq((Object)new StringOps(Predef$.MODULE$.augmentString("%d, %d, %d - %s")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { BoxesRunTime.boxToInteger(bf.x()), BoxesRunTime.boxToInteger(bf.y()), BoxesRunTime.boxToInteger(bf.z()), Misc$.MODULE$.toLocal(new StringBuilder().append((Object)"bdlib.multiblock.face.").append((Object)bf.face().toString().toLowerCase(Locale.US)).toString()) })));
        }
        else {
            tip.$plus$eq((Object)Misc$.MODULE$.toLocal("bdlib.multiblock.disabled"));
        }
    }
    
    public WidgetOutputIcon(final BasePoint<Object> p, final CIOutputFaces te, final int output) {
        this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$te = te;
        this.net$bdew$lib$multiblock$gui$WidgetOutputIcon$$output = output;
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
        this.rect = new BaseRect<Object>(p, BoxesRunTime.boxToFloat(16.0f), BoxesRunTime.boxToFloat(16.0f), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
        this.drawRect = package$.MODULE$.Rect(BoxesRunTime.unboxToFloat(p.x()) + 1, BoxesRunTime.unboxToFloat(p.y()) + 1, 14.0f, 14.0f);
    }
}
