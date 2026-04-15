// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterWitherSkull extends ModelAdapter
{
    public ModelAdapterWitherSkull() {
        super(afb.class, "wither_skull", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqv();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqv)) {
            return null;
        }
        final bqv modelSkeletonHead = (bqv)model;
        if (modelPart.equals("head")) {
            return modelSkeletonHead.a;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbl render = new cbl(renderManager);
        if (!Reflector.RenderWitherSkull_model.exists()) {
            Config.warn("Field not found: RenderWitherSkull_model");
            return null;
        }
        Reflector.setFieldValue(render, Reflector.RenderWitherSkull_model, modelBase);
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
