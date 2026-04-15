// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.client.renderer.Tessellator;
import scala.Predef$;
import scala.runtime.RichFloat$;
import net.minecraft.client.renderer.BufferBuilder;
import scala.runtime.BoxesRunTime;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

public abstract class SimpleDrawTarget$class
{
    public static void drawTexture(final SimpleDrawTarget $this, final BaseRect r, final Texture t, final Color color) {
        final float z = $this.getZLevel();
        t.bind();
        color.activate();
        final BufferBuilder B = $this.net$bdew$lib$gui$SimpleDrawTarget$$T().func_178180_c();
        B.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        B.func_181662_b((double)BoxesRunTime.unboxToFloat(r.x1()), (double)BoxesRunTime.unboxToFloat(r.y2()), (double)z).func_187315_a((double)t.u1(), (double)t.v2()).func_181675_d();
        B.func_181662_b((double)BoxesRunTime.unboxToFloat(r.x2()), (double)BoxesRunTime.unboxToFloat(r.y2()), (double)z).func_187315_a((double)t.u2(), (double)t.v2()).func_181675_d();
        B.func_181662_b((double)BoxesRunTime.unboxToFloat(r.x2()), (double)BoxesRunTime.unboxToFloat(r.y1()), (double)z).func_187315_a((double)t.u2(), (double)t.v1()).func_181675_d();
        B.func_181662_b((double)BoxesRunTime.unboxToFloat(r.x1()), (double)BoxesRunTime.unboxToFloat(r.y1()), (double)z).func_187315_a((double)t.u1(), (double)t.v1()).func_181675_d();
        $this.net$bdew$lib$gui$SimpleDrawTarget$$T().func_78381_a();
    }
    
    public static void drawText(final SimpleDrawTarget $this, final String text, final BasePoint p, final Color color, final boolean shadow) {
        color.activate();
        $this.getFontRenderer().func_175065_a(text, (float)RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(p.x()))), (float)RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(p.y()))), color.asARGB(), shadow);
    }
    
    public static Color drawTexture$default$3(final SimpleDrawTarget $this) {
        return Color$.MODULE$.white();
    }
    
    public static void drawTextMultiline(final SimpleDrawTarget $this, final String text, final BaseRect r, final Color color) {
        color.activate();
        $this.getFontRenderer().func_78279_b(text, RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(r.x()))), RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(r.y()))), RichFloat$.MODULE$.round$extension(Predef$.MODULE$.floatWrapper(BoxesRunTime.unboxToFloat(r.w()))), color.asARGB());
    }
    
    public static void $init$(final SimpleDrawTarget $this) {
        $this.net$bdew$lib$gui$SimpleDrawTarget$_setter_$net$bdew$lib$gui$SimpleDrawTarget$$T_$eq(Tessellator.func_178181_a());
    }
}
