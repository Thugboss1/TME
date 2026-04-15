// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterWitherSkeleton extends ModelAdapterBiped
{
    public ModelAdapterWitherSkeleton() {
        super(ads.class, "wither_skeleton", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqw();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbk render = new cbk(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
