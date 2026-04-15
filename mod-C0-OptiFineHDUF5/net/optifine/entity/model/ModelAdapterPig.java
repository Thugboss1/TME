// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterPig extends ModelAdapterQuadruped
{
    public ModelAdapterPig() {
        super(aad.class, "pig", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqi();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cak render = new cak(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
