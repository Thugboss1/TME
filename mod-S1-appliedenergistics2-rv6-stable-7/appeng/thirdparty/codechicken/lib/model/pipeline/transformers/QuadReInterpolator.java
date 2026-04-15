// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline.transformers;

import appeng.thirdparty.codechicken.lib.model.CachedFormat;
import appeng.thirdparty.codechicken.lib.math.InterpHelper;
import appeng.thirdparty.codechicken.lib.model.Quad;
import appeng.thirdparty.codechicken.lib.model.pipeline.IPipelineElementFactory;
import appeng.thirdparty.codechicken.lib.model.pipeline.QuadTransformer;

public class QuadReInterpolator extends QuadTransformer
{
    public static final IPipelineElementFactory<QuadReInterpolator> FACTORY;
    private Quad interpCache;
    private InterpHelper interpHelper;
    
    QuadReInterpolator() {
        this.interpCache = new Quad();
        this.interpHelper = new InterpHelper();
    }
    
    @Override
    public void reset(final CachedFormat format) {
        super.reset(format);
        this.interpCache.reset(format);
    }
    
    @Override
    public void setInputQuad(final Quad quad) {
        super.setInputQuad(quad);
        quad.resetInterp(this.interpHelper, quad.orientation.ordinal() >> 1);
    }
    
    @Override
    public boolean transform() {
        final int s = this.quad.orientation.ordinal() >> 1;
        if (this.format.hasColor || this.format.hasUV || this.format.hasLightMap) {
            this.interpCache.copyFrom(this.quad);
            this.interpHelper.setup();
            for (final Quad.Vertex v : this.quad.vertices) {
                this.interpHelper.locate(v.dx(s), v.dy(s));
                if (this.format.hasColor) {
                    v.interpColorFrom(this.interpHelper, this.interpCache.vertices);
                }
                if (this.format.hasUV) {
                    v.interpUVFrom(this.interpHelper, this.interpCache.vertices);
                }
                if (this.format.hasLightMap) {
                    v.interpLightMapFrom(this.interpHelper, this.interpCache.vertices);
                }
            }
        }
        return true;
    }
    
    static {
        FACTORY = QuadReInterpolator::new;
    }
}
