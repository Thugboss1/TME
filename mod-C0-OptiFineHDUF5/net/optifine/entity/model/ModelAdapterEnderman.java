// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterEnderman extends ModelAdapterBiped
{
    public ModelAdapterEnderman() {
        super(acu.class, "enderman", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpq(0.0f);
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzd render = new bzd(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
