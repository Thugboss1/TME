// 
// Decompiled by Procyon v0.6.0
// 

package appeng.thirdparty.codechicken.lib.model.pipeline;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import javax.annotation.OverridingMethodsMustInvokeSuper;
import net.minecraft.client.renderer.vertex.VertexFormat;
import appeng.thirdparty.codechicken.lib.model.Quad;
import appeng.thirdparty.codechicken.lib.model.CachedFormat;
import appeng.thirdparty.codechicken.lib.model.ISmartVertexConsumer;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;

public abstract class QuadTransformer implements IVertexConsumer, ISmartVertexConsumer, IPipelineConsumer
{
    protected CachedFormat format;
    protected IVertexConsumer consumer;
    protected Quad quad;
    private static final double EPSILON = 1.0E-5;
    
    protected QuadTransformer() {
        this.quad = new Quad();
    }
    
    public QuadTransformer(final IVertexConsumer consumer) {
        this(consumer.getVertexFormat(), consumer);
    }
    
    public QuadTransformer(final VertexFormat format, final IVertexConsumer consumer) {
        this(CachedFormat.lookup(format), consumer);
    }
    
    public QuadTransformer(final CachedFormat format, final IVertexConsumer consumer) {
        this.format = format;
        this.consumer = consumer;
        this.quad = new Quad(format);
    }
    
    @OverridingMethodsMustInvokeSuper
    public void reset(final CachedFormat format) {
        this.format = format;
        this.quad.reset(format);
    }
    
    public void setParent(final IVertexConsumer parent) {
        this.consumer = parent;
    }
    
    @OverridingMethodsMustInvokeSuper
    public void setInputQuad(final Quad quad) {
        if (this.consumer instanceof IPipelineConsumer) {
            ((IPipelineConsumer)this.consumer).setInputQuad(quad);
        }
    }
    
    public VertexFormat getVertexFormat() {
        return this.format.format;
    }
    
    public void setQuadTint(final int tint) {
        this.quad.setQuadTint(tint);
    }
    
    public void setQuadOrientation(final EnumFacing orientation) {
        this.quad.setQuadOrientation(orientation);
    }
    
    public void setApplyDiffuseLighting(final boolean diffuse) {
        this.quad.setApplyDiffuseLighting(diffuse);
    }
    
    public void setTexture(final TextureAtlasSprite texture) {
        this.quad.setTexture(texture);
    }
    
    public void put(final int element, final float... data) {
        this.quad.put(element, data);
        if (this.quad.full) {
            this.onFull();
        }
    }
    
    public void put(final Quad quad) {
        this.quad.put(quad);
        this.onFull();
    }
    
    public abstract boolean transform();
    
    public void onFull() {
        if (this.transform()) {
            this.quad.pipe(this.consumer);
        }
    }
    
    public static boolean epsComp(final float a, final float b) {
        return a == b || Math.abs(a - b) < 1.0E-5;
    }
}
