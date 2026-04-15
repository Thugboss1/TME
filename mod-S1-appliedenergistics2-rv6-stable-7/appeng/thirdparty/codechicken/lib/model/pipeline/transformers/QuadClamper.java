// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline.transformers;

import appeng.thirdparty.codechicken.lib.model.Quad;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraft.util.math.AxisAlignedBB;
import appeng.thirdparty.codechicken.lib.model.pipeline.IPipelineElementFactory;
import appeng.thirdparty.codechicken.lib.model.pipeline.QuadTransformer;

public class QuadClamper extends QuadTransformer
{
    public static IPipelineElementFactory<QuadClamper> FACTORY;
    private AxisAlignedBB clampBounds;
    
    QuadClamper() {
    }
    
    public QuadClamper(final IVertexConsumer parent, final AxisAlignedBB bounds) {
        super(parent);
        this.clampBounds = bounds;
    }
    
    public void setClampBounds(final AxisAlignedBB bounds) {
        this.clampBounds = bounds;
    }
    
    @Override
    public boolean transform() {
        final int s = this.quad.orientation.ordinal() >> 1;
        this.quad.clamp(this.clampBounds);
        final Quad.Vertex[] vertices = this.quad.vertices;
        final float x1 = vertices[0].dx(s);
        final float x2 = vertices[1].dx(s);
        final float x3 = vertices[2].dx(s);
        final float x4 = vertices[3].dx(s);
        final float y1 = vertices[0].dy(s);
        final float y2 = vertices[1].dy(s);
        final float y3 = vertices[2].dy(s);
        final float y4 = vertices[3].dy(s);
        final boolean flag1 = x1 == x2 && x2 == x3 && x3 == x4;
        final boolean flag2 = y1 == y2 && y2 == y3 && y3 == y4;
        return !flag1 && !flag2;
    }
    
    static {
        QuadClamper.FACTORY = QuadClamper::new;
    }
}
