// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.inventory.Container;
import scala.collection.mutable.Seq;
import scala.collection.JavaConversions$;
import scala.collection.mutable.MutableList$;
import scala.collection.mutable.MutableList;
import scala.Function0;
import org.lwjgl.opengl.GL11;
import net.bdew.lib.Client$;
import net.minecraft.client.gui.FontRenderer;
import scala.math.Numeric;
import scala.runtime.BoxesRunTime;
import scala.util.DynamicVariable;
import scala.reflect.ScalaSignature;
import net.minecraft.client.gui.inventory.GuiContainer;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rb!B\u0001\u0003\u0003\u0003Y!A\u0003\"bg\u0016\u001c6M]3f]*\u00111\u0001B\u0001\u0004OVL'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001a\u0005\u0002\u0001\u0019A\u0011Q\"F\u0007\u0002\u001d)\u0011q\u0002E\u0001\nS:4XM\u001c;pefT!aA\t\u000b\u0005I\u0019\u0012AB2mS\u0016tGO\u0003\u0002\u0015\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003-9\u0011AbR;j\u0007>tG/Y5oKJD\u0001\u0002\u0007\u0001\u0003\u0002\u0003\u0006I!G\u0001\u0005G>tG\u000f\u0005\u0002\u001b95\t1D\u0003\u0002\u0010'%\u0011Qd\u0007\u0002\n\u0007>tG/Y5oKJD\u0001b\b\u0001\u0003\u0002\u0003\u0006I\u0001I\u0001\u0004qNS\bCA\u0011%\u001b\u0005\u0011#\"A\u0012\u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0015\u0012#aA%oi\"Aq\u0005\u0001B\u0001B\u0003%\u0001%A\u0002z'jDQ!\u000b\u0001\u0005\u0002)\na\u0001P5oSRtD\u0003B\u0016.]=\u0002\"\u0001\f\u0001\u000e\u0003\tAQ\u0001\u0007\u0015A\u0002eAQa\b\u0015A\u0002\u0001BQa\n\u0015A\u0002\u0001Bq!\r\u0001C\u0002\u0013\u0005!'A\u0004xS\u0012<W\r^:\u0016\u0003M\u0002\"\u0001\f\u001b\n\u0005U\u0012!!F,jI\u001e,GoQ8oi\u0006Lg.\u001a:XS:$wn\u001e\u0005\u0007o\u0001\u0001\u000b\u0011B\u001a\u0002\u0011]LGmZ3ug\u0002Bq!\u000f\u0001C\u0002\u001b\u0005!(\u0001\u0006cC\u000e\\wM]8v]\u0012,\u0012a\u000f\t\u0003YqJ!!\u0010\u0002\u0003\u000fQ+\u0007\u0010^;sK\")q\b\u0001C\u0001\u0001\u0006!!/Z2u+\u0005\t\u0005c\u0001\u0017C\t&\u00111I\u0001\u0002\t\u0005\u0006\u001cXMU3diB\u0011\u0011%R\u0005\u0003\r\n\u0012QA\u00127pCRDQ\u0001\u0013\u0001\u0005\u0002%\u000bqbZ3u\r>tGOU3oI\u0016\u0014XM]\u000b\u0002\u0015B\u00111\nT\u0007\u0002!%\u0011Q\n\u0005\u0002\r\r>tGOU3oI\u0016\u0014XM\u001d\u0005\u0006\u001f\u0002!\t\u0001U\u0001\nO\u0016$(\fT3wK2,\u0012\u0001\u0012\u0005\b%\u0002\u0011\r\u0011\"\u0001T\u0003-\u0001\u0018M]5bY\u001a\u0013\u0018-\\3\u0016\u0003Q\u00032!\u0016-E\u001b\u00051&BA,#\u0003\u0011)H/\u001b7\n\u0005e3&a\u0004#z]\u0006l\u0017n\u0019,be&\f'\r\\3\t\rm\u0003\u0001\u0015!\u0003U\u00031\u0001\u0018M]5bY\u001a\u0013\u0018-\\3!\u0011\u0015i\u0006\u0001\"\u0011_\u0003\u001dIg.\u001b;Hk&$\u0012a\u0018\t\u0003C\u0001L!!\u0019\u0012\u0003\tUs\u0017\u000e\u001e\u0005\u0006G\u0002!\t\u0006Z\u0001\r[>,8/Z\"mS\u000e\\W\r\u001a\u000b\u0005?\u0016<\u0017\u000eC\u0003gE\u0002\u0007\u0001%A\u0001y\u0011\u0015A'\r1\u0001!\u0003\u0005I\b\"\u00026c\u0001\u0004\u0001\u0013A\u00012u\u0011\u0015a\u0007\u0001\"\u0015n\u0003!YW-\u001f+za\u0016$GcA0og\")qn\u001ba\u0001a\u0006\t1\r\u0005\u0002\"c&\u0011!O\t\u0002\u0005\u0007\"\f'\u000fC\u0003uW\u0002\u0007\u0001%A\u0001j\u0011\u00151\b\u0001\"\u0015x\u0003}!'/Y<Hk&\u001cuN\u001c;bS:,'OR8sK\u001e\u0014x.\u001e8e\u0019\u0006LXM\u001d\u000b\u0004?bL\b\"\u00024v\u0001\u0004\u0001\u0003\"\u00025v\u0001\u0004\u0001\u0003\"B>\u0001\t#b\u0018A\u00033sC^\u001c6M]3f]R!q, @\u0000\u0011\u00151'\u00101\u0001!\u0011\u0015A'\u00101\u0001!\u0011\u0019\t\tA\u001fa\u0001\t\u0006\ta\rC\u0004\u0002\u0006\u0001!\t\"a\u0002\u0002?\u0011\u0014\u0018m^$vS\u000e{g\u000e^1j]\u0016\u0014()Y2lOJ|WO\u001c3MCf,'\u000fF\u0004`\u0003\u0013\tY!!\u0004\t\u000f\u0005\u0005\u00111\u0001a\u0001\t\"1a-a\u0001A\u0002\u0001Ba\u0001[A\u0002\u0001\u0004\u0001\u0003BDA\t\u0001A\u0005\u0019\u0011!A\u0005\n\u0005M\u0011\u0011E\u0001\u0011gV\u0004XM\u001d\u0013ee\u0006<8k\u0019:fK:$raXA\u000b\u00033\ti\u0002C\u0005\u0002\u0018\u0005=\u0011\u0011!a\u0001A\u0005\u0019\u0001\u0010J\u0019\t\u0013\u0005m\u0011qBA\u0001\u0002\u0004\u0001\u0013a\u0001=%e!I\u0011qDA\b\u0003\u0003\u0005\r\u0001R\u0001\u0004q\u0012\u001a\u0014BA>\u0016\u0001")
public abstract class BaseScreen extends GuiContainer
{
    private final WidgetContainerWindow widgets;
    private final DynamicVariable<Object> parialFrame;
    
    public WidgetContainerWindow widgets() {
        return this.widgets;
    }
    
    public abstract Texture background();
    
    public BaseRect<Object> rect() {
        return new BaseRect<Object>(BoxesRunTime.boxToFloat((float)this.field_147003_i), BoxesRunTime.boxToFloat((float)this.field_147009_r), BoxesRunTime.boxToFloat((float)this.field_146999_f), BoxesRunTime.boxToFloat((float)this.field_147000_g), (scala.math.Numeric<Object>)Numeric.Numeric$FloatIsFractional$.MODULE$);
    }
    
    public FontRenderer getFontRenderer() {
        return Client$.MODULE$.fontRenderer();
    }
    
    public float getZLevel() {
        return this.field_73735_i;
    }
    
    public DynamicVariable<Object> parialFrame() {
        return this.parialFrame;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.widgets().clear();
        this.field_146292_n.clear();
    }
    
    public void func_73864_a(final int x, final int y, final int bt) {
        super.func_73864_a(x, y, bt);
        this.widgets().mouseClicked(package$.MODULE$.Point((float)x, (float)y).$minus(this.rect().origin()), bt);
    }
    
    public void func_73869_a(final char c, final int i) {
        if (!this.widgets().keyTyped(c, i)) {
            super.func_73869_a(c, i);
        }
    }
    
    public void func_146979_b(final int x, final int y) {
        GL11.glPushAttrib(8512);
        GL11.glDisable(2929);
        GL11.glAlphaFunc(516, 0.1f);
        GL11.glEnable(3008);
        GL11.glBlendFunc(770, 771);
        GL11.glEnable(3042);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.widgets().draw(package$.MODULE$.Point((float)x, (float)y).$minus(this.rect().origin()), BoxesRunTime.unboxToFloat(this.parialFrame().value()));
        GL11.glPopAttrib();
    }
    
    public void func_73863_a(final int x, final int y, final float f) {
        this.func_146276_q_();
        this.parialFrame().withValue((Object)BoxesRunTime.boxToFloat(f), (Function0)new BaseScreen$$anonfun$drawScreen.BaseScreen$$anonfun$drawScreen$1(this, x, y, f));
        final MutableList tip = (MutableList)MutableList$.MODULE$.empty();
        this.widgets().handleTooltip(package$.MODULE$.Point((float)x, (float)y).$minus(this.rect().origin()), (MutableList<String>)tip);
        if (tip.nonEmpty()) {
            this.drawHoveringText(JavaConversions$.MODULE$.mutableSeqAsJavaList((Seq)tip), x, y, this.getFontRenderer());
        }
        else {
            this.func_191948_b(x, y);
        }
    }
    
    public void func_146976_a(final float f, final int x, final int y) {
        if (this.background() != null) {
            this.widgets().drawTexture(this.rect(), this.background(), this.widgets().drawTexture$default$3());
        }
        GL11.glPushMatrix();
        GL11.glTranslatef(BoxesRunTime.unboxToFloat(this.rect().x()), BoxesRunTime.unboxToFloat(this.rect().y()), 0.0f);
        this.widgets().drawBackground(package$.MODULE$.Point((float)x, (float)y).$minus(this.rect().origin()));
        GL11.glPopMatrix();
    }
    
    public BaseScreen(final Container cont, final int xSz, final int ySz) {
        super(cont);
        super.field_146999_f = xSz;
        super.field_147000_g = ySz;
        this.widgets = new WidgetContainerWindow(this, xSz, ySz);
        this.parialFrame = (DynamicVariable<Object>)new DynamicVariable((Object)BoxesRunTime.boxToFloat(0.0f));
    }
}
