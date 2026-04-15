// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.Function1;
import scala.runtime.BoxesRunTime;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.collection.JavaConversions$;
import scala.collection.immutable.Map;
import net.minecraft.client.renderer.vertex.VertexFormat;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001Y3A!\u0001\u0002\u0001\u0017\t\u0011b+\u001a:uKb4uN]7bi\"+G\u000e]3s\u0015\t\u0019A!\u0001\u0004sK:$WM\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osJ+g\r\u0003\u0005\u0014\u0001\t\u0015\r\u0011\"\u0001\u0015\u0003\u00191wN]7biV\tQ\u0003\u0005\u0002\u0017?5\tqC\u0003\u0002\u00193\u00051a/\u001a:uKbT!AG\u000e\u0002\u0011I,g\u000eZ3sKJT!\u0001H\u000f\u0002\r\rd\u0017.\u001a8u\u0015\tq\u0002\"A\u0005nS:,7M]1gi&\u0011\u0001e\u0006\u0002\r-\u0016\u0014H/\u001a=G_Jl\u0017\r\u001e\u0005\tE\u0001\u0011\t\u0011)A\u0005+\u00059am\u001c:nCR\u0004\u0003\"\u0002\u0013\u0001\t\u0003)\u0013A\u0002\u001fj]&$h\b\u0006\u0002'QA\u0011q\u0005A\u0007\u0002\u0005!)1c\ta\u0001+!9!\u0006\u0001b\u0001\n\u0003Y\u0013!\u00049pg&$\u0018n\u001c8J]\u0012,\u00070F\u0001-!\tiQ&\u0003\u0002/\u001d\t\u0019\u0011J\u001c;\t\rA\u0002\u0001\u0015!\u0003-\u00039\u0001xn]5uS>t\u0017J\u001c3fq\u0002BqA\r\u0001C\u0002\u0013\u00051&\u0001\u0007uKb$XO]3J]\u0012,\u0007\u0010\u0003\u00045\u0001\u0001\u0006I\u0001L\u0001\u000ei\u0016DH/\u001e:f\u0013:$W\r\u001f\u0011\b\u000bY\u0012\u0001\u0012A\u001c\u0002%Y+'\u000f^3y\r>\u0014X.\u0019;IK2\u0004XM\u001d\t\u0003Oa2Q!\u0001\u0002\t\u0002e\u001a\"\u0001\u000f\u0007\t\u000b\u0011BD\u0011A\u001e\u0015\u0003]Bq!\u0010\u001dA\u0002\u0013\u0005a(A\u0003dC\u000eDW-F\u0001@!\u0011\u0001U)\u0006\u0014\u000e\u0003\u0005S!AQ\"\u0002\u0013%lW.\u001e;bE2,'B\u0001#\u000f\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003\r\u0006\u00131!T1q\u0011\u001dA\u0005\b1A\u0005\u0002%\u000b\u0011bY1dQ\u0016|F%Z9\u0015\u0005)k\u0005CA\u0007L\u0013\taeB\u0001\u0003V]&$\bb\u0002(H\u0003\u0003\u0005\raP\u0001\u0004q\u0012\n\u0004B\u0002)9A\u0003&q(\u0001\u0004dC\u000eDW\r\t\u0005\u0006%b\"\taU\u0001\u0004O\u0016$HC\u0001\u0014U\u0011\u0015)\u0016\u000b1\u0001\u0016\u0003\u00051\u0007")
public class VertexFormatHelper
{
    private final VertexFormat format;
    private final int positionIndex;
    private final int textureIndex;
    
    public static VertexFormatHelper get(final VertexFormat f) {
        return VertexFormatHelper$.MODULE$.get(f);
    }
    
    public static void cache_$eq(final Map<VertexFormat, VertexFormatHelper> x$1) {
        VertexFormatHelper$.MODULE$.cache_$eq(x$1);
    }
    
    public static Map<VertexFormat, VertexFormatHelper> cache() {
        return VertexFormatHelper$.MODULE$.cache();
    }
    
    public VertexFormat format() {
        return this.format;
    }
    
    public int positionIndex() {
        return this.positionIndex;
    }
    
    public int textureIndex() {
        return this.textureIndex;
    }
    
    public VertexFormatHelper(final VertexFormat format) {
        this.format = format;
        this.positionIndex = JavaConversions$.MODULE$.asScalaBuffer(format.func_177343_g()).indexWhere((Function1)new Serializable(this) {
            public final boolean apply(final VertexFormatElement x$1) {
                final VertexFormatElement.EnumUsage func_177375_c = x$1.func_177375_c();
                final VertexFormatElement.EnumUsage position = VertexFormatElement.EnumUsage.POSITION;
                if (func_177375_c == null) {
                    if (position != null) {
                        return false;
                    }
                }
                else if (!func_177375_c.equals(position)) {
                    return false;
                }
                return true;
                b = false;
                return b;
            }
        });
        this.textureIndex = JavaConversions$.MODULE$.asScalaBuffer(format.func_177343_g()).indexWhere((Function1)new Serializable(this) {
            public final boolean apply(final VertexFormatElement e) {
                final VertexFormatElement.EnumUsage func_177375_c = e.func_177375_c();
                final VertexFormatElement.EnumUsage uv = VertexFormatElement.EnumUsage.UV;
                if (func_177375_c == null) {
                    if (uv != null) {
                        return false;
                    }
                }
                else if (!func_177375_c.equals(uv)) {
                    return false;
                }
                if (e.func_177369_e() == 0) {
                    return true;
                }
                return false;
            }
        });
    }
}
