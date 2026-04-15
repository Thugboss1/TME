// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterStray extends ModelAdapterBiped
{
    public ModelAdapterStray() {
        super(ado.class, "stray", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqw();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cay render = new cay(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
