// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterVindicator extends ModelAdapterIllager
{
    public ModelAdapterVindicator() {
        super(adq.class, "vindication_illager", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpy(0.0f, 0.0f, 64, 64);
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbh render = new cbh(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
