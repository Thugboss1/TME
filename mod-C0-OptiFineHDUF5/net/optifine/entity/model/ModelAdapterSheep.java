// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterSheep extends ModelAdapterQuadruped
{
    public ModelAdapterSheep() {
        super(aag.class, "sheep", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqp();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cao render = new cao(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
