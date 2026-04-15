// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterShulker extends ModelAdapter
{
    public ModelAdapterShulker() {
        super(adi.class, "shulker", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqs();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqs)) {
            return null;
        }
        final bqs modelShulker = (bqs)model;
        if (modelPart.equals("head")) {
            return modelShulker.c;
        }
        if (modelPart.equals("base")) {
            return modelShulker.a;
        }
        if (modelPart.equals("lid")) {
            return modelShulker.b;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "base", "lid", "head" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final caq render = new caq(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
