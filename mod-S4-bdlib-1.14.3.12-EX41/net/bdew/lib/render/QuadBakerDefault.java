// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.collection.immutable.List;
import scala.collection.immutable.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.bdew.lib.render.primitive.TQuad;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001Y9Q!\u0001\u0002\t\u0002-\t\u0001#U;bI\n\u000b7.\u001a:EK\u001a\fW\u000f\u001c;\u000b\u0005\r!\u0011A\u0002:f]\u0012,'O\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001\u0001\t\u0003\u00195i\u0011A\u0001\u0004\u0006\u001d\tA\ta\u0004\u0002\u0011#V\fGMQ1lKJ$UMZ1vYR\u001c\"!\u0004\t\u0011\u00051\t\u0012B\u0001\n\u0003\u0005%\tV/\u00193CC.,'\u000fC\u0003\u0015\u001b\u0011\u0005Q#\u0001\u0004=S:LGO\u0010\u000b\u0002\u0017\u0001")
public final class QuadBakerDefault
{
    public static BakedQuad bakeQuad(final TQuad quad) {
        return QuadBakerDefault$.MODULE$.bakeQuad(quad);
    }
    
    public static <T> Map<T, List<BakedQuad>> bakeListMap(final Map<T, List<TQuad>> quads) {
        return QuadBakerDefault$.MODULE$.bakeListMap(quads);
    }
    
    public static <T> Map<T, BakedQuad> bakeMap(final Map<T, TQuad> quads) {
        return QuadBakerDefault$.MODULE$.bakeMap(quads);
    }
    
    public static List<BakedQuad> bakeList(final List<TQuad> quads) {
        return QuadBakerDefault$.MODULE$.bakeList(quads);
    }
}
