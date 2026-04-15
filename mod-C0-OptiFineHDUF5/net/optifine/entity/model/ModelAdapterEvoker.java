// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterEvoker extends ModelAdapterIllager
{
    public ModelAdapterEvoker() {
        super(acx.class, "evocation_illager", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpy(0.0f, 0.0f, 64, 64);
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzi render = new bzi(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
