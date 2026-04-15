// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline.transformers;

import appeng.thirdparty.codechicken.lib.model.Quad;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import appeng.thirdparty.codechicken.lib.model.pipeline.IPipelineElementFactory;
import appeng.thirdparty.codechicken.lib.model.pipeline.QuadTransformer;

public class QuadAlphaOverride extends QuadTransformer
{
    public static final IPipelineElementFactory<QuadAlphaOverride> FACTORY;
    private float alphaOverride;
    
    QuadAlphaOverride() {
    }
    
    public QuadAlphaOverride(final IVertexConsumer consumer, final float alphaOverride) {
        super(consumer);
        this.alphaOverride = alphaOverride;
    }
    
    public QuadAlphaOverride setAlphaOverride(final float alphaOverride) {
        this.alphaOverride = alphaOverride;
        return this;
    }
    
    @Override
    public boolean transform() {
        if (this.format.hasColor) {
            for (final Quad.Vertex v : this.quad.vertices) {
                v.color[3] = this.alphaOverride;
            }
        }
        return true;
    }
    
    static {
        FACTORY = QuadAlphaOverride::new;
    }
}
