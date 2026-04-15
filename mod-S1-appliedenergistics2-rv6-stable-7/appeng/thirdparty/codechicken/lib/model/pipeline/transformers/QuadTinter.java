// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline.transformers;

import appeng.thirdparty.codechicken.lib.model.Quad;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import appeng.thirdparty.codechicken.lib.model.pipeline.IPipelineElementFactory;
import appeng.thirdparty.codechicken.lib.model.pipeline.QuadTransformer;

public class QuadTinter extends QuadTransformer
{
    public static final IPipelineElementFactory<QuadTinter> FACTORY;
    private int tint;
    
    QuadTinter() {
    }
    
    public QuadTinter(final IVertexConsumer consumer, final int tint) {
        super(consumer);
        this.tint = tint;
    }
    
    public QuadTinter setTint(final int tint) {
        this.tint = tint;
        return this;
    }
    
    @Override
    public boolean transform() {
        this.quad.tintIndex = -1;
        if (this.format.hasColor) {
            final float r = (this.tint >> 16 & 0xFF) / 255.0f;
            final float g = (this.tint >> 8 & 0xFF) / 255.0f;
            final float b = (this.tint & 0xFF) / 255.0f;
            for (final Quad.Vertex v : this.quad.vertices) {
                final float[] color = v.color;
                final int n = 0;
                color[n] *= r;
                final float[] color2 = v.color;
                final int n2 = 1;
                color2[n2] *= g;
                final float[] color3 = v.color;
                final int n3 = 2;
                color3[n3] *= b;
            }
        }
        return true;
    }
    
    static {
        FACTORY = QuadTinter::new;
    }
}
