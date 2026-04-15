// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterShulkerBullet extends ModelAdapter
{
    public ModelAdapterShulkerBullet() {
        super(aer.class, "shulker_bullet", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqr();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqr)) {
            return null;
        }
        final bqr modelShulkerBullet = (bqr)model;
        if (modelPart.equals("bullet")) {
            return modelShulkerBullet.a;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "bullet" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cap render = new cap(renderManager);
        if (!Reflector.RenderShulkerBullet_model.exists()) {
            Config.warn("Field not found: RenderShulkerBullet.model");
            return null;
        }
        Reflector.setFieldValue(render, Reflector.RenderShulkerBullet_model, modelBase);
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
