// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.Function1;
import net.bdew.lib.render.primitive.List4$;
import net.bdew.lib.render.primitive.TQuad;
import net.bdew.lib.render.primitive.TVertex;
import net.bdew.lib.render.primitive.UV;
import net.bdew.lib.render.primitive.Vertex;
import net.minecraft.client.renderer.block.model.BakedQuad;

public abstract class ReadableQuad$class
{
    public static VertexFormatHelper helper(final ReadableQuad $this) {
        return VertexFormatHelper$.MODULE$.get(((BakedQuad)$this).getFormat());
    }
    
    public static Vertex getPosition(final ReadableQuad $this, final int i) {
        final float[] v = $this.getUnpackedData()[i][$this.helper().positionIndex()];
        return new Vertex(v[0], v[1], v[2]);
    }
    
    public static UV getTexture(final ReadableQuad $this, final int i) {
        final float[] v = $this.getUnpackedData()[i][$this.helper().textureIndex()];
        return new UV(v[0], v[1]);
    }
    
    public static TVertex getVertex(final ReadableQuad $this, final int i) {
        final float[][] v = $this.getUnpackedData()[i];
        final float[] p = v[$this.helper().positionIndex()];
        final float[] t = v[$this.helper().textureIndex()];
        return new TVertex(p[0], p[1], p[2], t[0], t[1]);
    }
    
    public static TQuad getQuad(final ReadableQuad $this, final boolean shaded) {
        return new TQuad(List4$.MODULE$.from((scala.Function1<Object, TVertex>)new ReadableQuad$$anonfun$getQuad.ReadableQuad$$anonfun$getQuad$1($this)), ((BakedQuad)$this).func_178210_d(), ((BakedQuad)$this).func_187508_a(), ((BakedQuad)$this).func_178211_c(), shaded, ((BakedQuad)$this).shouldApplyDiffuseLighting());
    }
    
    public static boolean getQuad$default$1(final ReadableQuad $this) {
        return true;
    }
    
    public static void $init$(final ReadableQuad $this) {
    }
}
