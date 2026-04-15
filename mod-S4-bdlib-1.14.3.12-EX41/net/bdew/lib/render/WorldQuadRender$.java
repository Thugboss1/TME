// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import net.minecraftforge.client.model.pipeline.VertexBufferConsumer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import scala.Function1;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.bdew.lib.render.primitive.TQuad;
import scala.collection.Traversable;

public final class WorldQuadRender$
{
    public static final WorldQuadRender$ MODULE$;
    
    static {
        new WorldQuadRender$();
    }
    
    public void renderQuads(final Traversable<TQuad> quads) {
        final Tessellator T = Tessellator.func_178181_a();
        final BufferBuilder B = T.func_178180_c();
        B.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        quads.foreach((Function1)new WorldQuadRender$$anonfun$renderQuads.WorldQuadRender$$anonfun$renderQuads$1(B));
        T.func_78381_a();
    }
    
    public void renderBakedQuads(final Traversable<BakedQuad> quads) {
        final Tessellator T = Tessellator.func_178181_a();
        final BufferBuilder B = T.func_178180_c();
        B.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        final VertexBufferConsumer consumer = new VertexBufferConsumer(B);
        quads.foreach((Function1)new WorldQuadRender$$anonfun$renderBakedQuads.WorldQuadRender$$anonfun$renderBakedQuads$1(consumer));
        T.func_78381_a();
    }
    
    private WorldQuadRender$() {
        MODULE$ = this;
    }
}
