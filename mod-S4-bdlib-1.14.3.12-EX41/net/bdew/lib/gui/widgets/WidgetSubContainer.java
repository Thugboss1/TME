// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui.widgets;

import net.minecraft.client.gui.FontRenderer;
import scala.runtime.TraitSetter;
import net.bdew.lib.gui.DrawTarget;
import net.bdew.lib.gui.DrawTarget$class;
import net.bdew.lib.gui.WidgetContainer$class;
import scala.collection.Iterable;
import net.bdew.lib.gui.BasePoint;
import net.bdew.lib.gui.SimpleDrawTarget$class;
import net.bdew.lib.gui.Color;
import net.bdew.lib.gui.Texture;
import scala.collection.mutable.MutableList;
import net.minecraft.client.renderer.Tessellator;
import net.bdew.lib.gui.BaseRect;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.SimpleDrawTarget;
import net.bdew.lib.gui.WidgetContainer;

@ScalaSignature(bytes = "\u0006\u0001M3A!\u0001\u0002\u0001\u001b\t\u0011r+\u001b3hKR\u001cVOY\"p]R\f\u0017N\\3s\u0015\t\u0019A!A\u0004xS\u0012<W\r^:\u000b\u0005\u00151\u0011aA4vS*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019R\u0001\u0001\b\u00151q\u0001\"a\u0004\n\u000e\u0003AQ\u0011!E\u0001\u0006g\u000e\fG.Y\u0005\u0003'A\u0011a!\u00118z%\u00164\u0007CA\u000b\u0017\u001b\u0005\u0011\u0011BA\f\u0003\u0005)\u0011\u0015m]3XS\u0012<W\r\u001e\t\u00033ii\u0011\u0001B\u0005\u00037\u0011\u0011qbV5eO\u0016$8i\u001c8uC&tWM\u001d\t\u00033uI!A\b\u0003\u0003!MKW\u000e\u001d7f\tJ\fw\u000fV1sO\u0016$\b\u0002\u0003\u0011\u0001\u0005\u000b\u0007I\u0011A\u0011\u0002\tI,7\r^\u000b\u0002EA\u00111%\r\b\u0003I=r!!\n\u0018\u000f\u0005\u0019jcBA\u0014-\u001d\tA3&D\u0001*\u0015\tQC\"\u0001\u0004=e>|GOP\u0005\u0002\u0017%\u0011\u0011BC\u0005\u0003\u000f!I!!\u0002\u0004\n\u0005A\"\u0011a\u00029bG.\fw-Z\u0005\u0003eM\u0012AAU3di*\u0011\u0001\u0007\u0002\u0005\tk\u0001\u0011\t\u0011)A\u0005E\u0005)!/Z2uA!)q\u0007\u0001C\u0001q\u00051A(\u001b8jiz\"\"!\u000f\u001e\u0011\u0005U\u0001\u0001\"\u0002\u00117\u0001\u0004\u0011\u0003\"\u0002\u001f\u0001\t\u0003i\u0014!C4fijcUM^3m+\u0005q\u0004CA\b@\u0013\t\u0001\u0005CA\u0003GY>\fG\u000fC\u0003C\u0001\u0011\u00051)A\bhKR4uN\u001c;SK:$WM]3s+\u0005!\u0005CA#L\u001b\u00051%BA\u0003H\u0015\tA\u0015*\u0001\u0004dY&,g\u000e\u001e\u0006\u0003\u0015*\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u000513%\u0001\u0004$p]R\u0014VM\u001c3fe\u0016\u0014\b\"\u0002(\u0001\t\u0003y\u0015aE4fi>3gm]3u\rJ|WnV5oI><X#\u0001)\u0011\u0007e\tf(\u0003\u0002S\t\tI!)Y:f!>Lg\u000e\u001e")
public class WidgetSubContainer implements BaseWidget, WidgetContainer, SimpleDrawTarget
{
    private final BaseRect<Object> rect;
    private final Tessellator net$bdew$lib$gui$SimpleDrawTarget$$T;
    private final MutableList<BaseWidget> widgets;
    private WidgetContainer parent;
    
    @Override
    public final Tessellator net$bdew$lib$gui$SimpleDrawTarget$$T() {
        return this.net$bdew$lib$gui$SimpleDrawTarget$$T;
    }
    
    @Override
    public final void net$bdew$lib$gui$SimpleDrawTarget$_setter_$net$bdew$lib$gui$SimpleDrawTarget$$T_$eq(final Tessellator x$1) {
        this.net$bdew$lib$gui$SimpleDrawTarget$$T = x$1;
    }
    
    @Override
    public void drawTexture(final BaseRect<Object> r, final Texture t, final Color color) {
        SimpleDrawTarget$class.drawTexture(this, r, t, color);
    }
    
    @Override
    public void drawText(final String text, final BasePoint<Object> p, final Color color, final boolean shadow) {
        SimpleDrawTarget$class.drawText(this, text, p, color, shadow);
    }
    
    @Override
    public void drawTextMultiline(final String text, final BaseRect<Object> r, final Color color) {
        SimpleDrawTarget$class.drawTextMultiline(this, text, r, color);
    }
    
    @Override
    public Color drawTexture$default$3() {
        return SimpleDrawTarget$class.drawTexture$default$3(this);
    }
    
    @Override
    public MutableList<BaseWidget> widgets() {
        return this.widgets;
    }
    
    @Override
    public void net$bdew$lib$gui$WidgetContainer$_setter_$widgets_$eq(final MutableList x$1) {
        this.widgets = (MutableList<BaseWidget>)x$1;
    }
    
    @Override
    public Iterable<BaseWidget> activeWidgets() {
        return (Iterable<BaseWidget>)WidgetContainer$class.activeWidgets(this);
    }
    
    @Override
    public void clear() {
        WidgetContainer$class.clear(this);
    }
    
    @Override
    public <T extends BaseWidget> T add(final T w) {
        return (T)WidgetContainer$class.add(this, w);
    }
    
    @Override
    public void mouseClicked(final BasePoint<Object> p, final int bt) {
        WidgetContainer$class.mouseClicked(this, p, bt);
    }
    
    @Override
    public boolean keyTyped(final char c, final int i) {
        return WidgetContainer$class.keyTyped(this, c, i);
    }
    
    @Override
    public void drawBackground(final BasePoint<Object> mouse) {
        WidgetContainer$class.drawBackground(this, mouse);
    }
    
    @Override
    public void draw(final BasePoint<Object> mouse, final float partial) {
        WidgetContainer$class.draw(this, mouse, partial);
    }
    
    @Override
    public void handleTooltip(final BasePoint<Object> p, final MutableList<String> tip) {
        WidgetContainer$class.handleTooltip(this, p, tip);
    }
    
    @Override
    public void looseFocus() {
        WidgetContainer$class.looseFocus(this);
    }
    
    @Override
    public void drawTextureInterpolate(final BaseRect<Object> r, final Texture t, final float x1, final float y1, final float x2, final float y2, final Color color) {
        DrawTarget$class.drawTextureInterpolate(this, r, t, x1, y1, x2, y2, color);
    }
    
    @Override
    public Color drawTextureInterpolate$default$7() {
        return DrawTarget$class.drawTextureInterpolate$default$7(this);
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
    public float getZLevel() {
        return this.parent().getZLevel();
    }
    
    @Override
    public FontRenderer getFontRenderer() {
        return this.parent().getFontRenderer();
    }
    
    @Override
    public BasePoint<Object> getOffsetFromWindow() {
        return this.parent().getOffsetFromWindow().$plus(this.rect().origin());
    }
    
    public WidgetSubContainer(final BaseRect<Object> rect) {
        this.rect = rect;
        BaseWidget$class.$init$(this);
        DrawTarget$class.$init$(this);
        WidgetContainer$class.$init$(this);
        SimpleDrawTarget$class.$init$(this);
    }
}
