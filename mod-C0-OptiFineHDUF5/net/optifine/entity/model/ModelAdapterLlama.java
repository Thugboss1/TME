// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterLlama extends ModelAdapterQuadruped
{
    public ModelAdapterLlama() {
        super(aas.class, "llama", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqc(0.0f);
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cab render = new cab(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
