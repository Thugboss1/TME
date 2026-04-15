// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import net.minecraft.client.gui.FontRenderer;
import scala.runtime.BoxesRunTime;
import scala.Predef$;
import scala.runtime.RichFloat$;
import scala.runtime.TraitSetter;
import scala.collection.mutable.MutableList;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.WidgetContainer;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;
import net.minecraft.client.gui.GuiTextField;

@ScalaSignature(bytes = "\u0006\u000154A!\u0001\u0002\u0001\u001b\tqq+\u001b3hKR$V\r\u001f;FI&$(BA\u0002\u0005\u0003\u001d9\u0018\u000eZ4fiNT!!\u0002\u0004\u0002\u0007\u001d,\u0018N\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\n\u0004\u000199\u0002CA\b\u0016\u001b\u0005\u0001\"BA\u0003\u0012\u0015\t\u00112#\u0001\u0004dY&,g\u000e\u001e\u0006\u0003))\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005Y\u0001\"\u0001D$vSR+\u0007\u0010\u001e$jK2$\u0007C\u0001\r\u001a\u001b\u0005\u0011\u0011B\u0001\u000e\u0003\u0005\u00199\u0016\u000eZ4fi\"AA\u0004\u0001B\u0001B\u0003%Q$\u0001\u0002jIB\u0011a$I\u0007\u0002?)\t\u0001%A\u0003tG\u0006d\u0017-\u0003\u0002#?\t\u0019\u0011J\u001c;\t\u0011\u0011\u0002!Q1A\u0005\u0002\u0015\nAA]3diV\ta\u0005\u0005\u0002(k9\u0011\u0001f\r\b\u0003SIr!AK\u0019\u000f\u0005-\u0002dB\u0001\u00170\u001b\u0005i#B\u0001\u0018\r\u0003\u0019a$o\\8u}%\t1\"\u0003\u0002\n\u0015%\u0011q\u0001C\u0005\u0003\u000b\u0019I!\u0001\u000e\u0003\u0002\u000fA\f7m[1hK&\u0011ag\u000e\u0002\u0005%\u0016\u001cGO\u0003\u00025\t!A\u0011\b\u0001B\u0001B\u0003%a%A\u0003sK\u000e$\b\u0005\u0003\u0005<\u0001\t\u0005\t\u0015!\u0003=\u0003\t1'\u000f\u0005\u0002\u0010{%\u0011a\b\u0005\u0002\r\r>tGOU3oI\u0016\u0014XM\u001d\u0005\u0006\u0001\u0002!\t!Q\u0001\u0007y%t\u0017\u000e\u001e \u0015\t\t\u001bE)\u0012\t\u00031\u0001AQ\u0001H A\u0002uAQ\u0001J A\u0002\u0019BQaO A\u0002qBQa\u0012\u0001\u0005B!\u000bA\"\\8vg\u0016\u001cE.[2lK\u0012$2!\u0013'R!\tq\"*\u0003\u0002L?\t!QK\\5u\u0011\u0015ie\t1\u0001O\u0003\u0005\u0001\bCA\u0014P\u0013\t\u0001vGA\u0003Q_&tG\u000fC\u0003S\r\u0002\u0007Q$\u0001\u0004ckR$xN\u001c\u0005\u0006)\u0002!\t%V\u0001\u000bY>|7/\u001a$pGV\u001cH#A%\t\u000b]\u0003A\u0011\t-\u0002\u0011-,\u0017\u0010V=qK\u0012$2!\u0017/b!\tq\",\u0003\u0002\\?\t9!i\\8mK\u0006t\u0007\"B/W\u0001\u0004q\u0016!A2\u0011\u0005yy\u0016B\u00011 \u0005\u0011\u0019\u0005.\u0019:\t\u000b\t4\u0006\u0019A\u000f\u0002\u0003%DQ\u0001\u001a\u0001\u0005B\u0015\fA\u0001\u001a:boR\u0019\u0011J\u001a5\t\u000b\u001d\u001c\u0007\u0019\u0001(\u0002\u000b5|Wo]3\t\u000b%\u001c\u0007\u0019\u00016\u0002\u000fA\f'\u000f^5bYB\u0011ad[\u0005\u0003Y~\u0011QA\u00127pCR\u0004")
public class WidgetTextEdit extends GuiTextField implements Widget
{
    private final BaseRect<Object> rect;
    private WidgetContainer parent;
    
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        Widget$class.handleTooltip(this, p, tip);
    }
    
    public void drawBackground(final BasePoint<Object> mouse) {
        Widget$class.drawBackground(this, mouse);
    }
    
    public WidgetContainer parent() {
        return this.parent;
    }
    
    @TraitSetter
    public void parent_$eq(final WidgetContainer x$1) {
        this.parent = x$1;
    }
    
    public void init(final WidgetContainer p) {
        BaseWidget$class.init(this, p);
    }
    
    public BaseRect<Object> rect() {
        return this.rect;
    }
    
    public void mouseClicked(final BasePoint<Object> p, final int button) {
        final BasePoint pp = p.$plus(this.rect().origin());
        super.func_146192_a(RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(pp.x()))), RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(pp.y()))), button);
    }
    
    public void looseFocus() {
        this.func_146195_b(false);
    }
    
    public boolean keyTyped(final char c, final int i) {
        return super.func_146201_a(c, i);
    }
    
    public void draw(final BasePoint<Object> mouse, final float partial) {
        super.func_146194_f();
    }
    
    public WidgetTextEdit(final int id, final BaseRect<Object> rect, final FontRenderer fr) {
        this.rect = rect;
        super(id, fr, RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(rect.x()))), RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(rect.y()))), RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(rect.w()))), RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(rect.h()))));
        BaseWidget$class.$init$(this);
        Widget$class.$init$(this);
    }
}
