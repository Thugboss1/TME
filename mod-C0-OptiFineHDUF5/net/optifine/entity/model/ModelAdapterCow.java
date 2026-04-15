// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterCow extends ModelAdapterQuadruped
{
    public ModelAdapterCow() {
        super(zx.class, "cow", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpn();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final byw render = new byw(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
