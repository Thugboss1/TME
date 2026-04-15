// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterZombie extends ModelAdapterBiped
{
    public ModelAdapterZombie() {
        super(adt.class, "zombie", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new brl();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbn render = new cbn(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
