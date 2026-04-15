// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterEvokerFangs extends ModelAdapter
{
    public ModelAdapterEvokerFangs() {
        super(aej.class, "evocation_fangs", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bps();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bps)) {
            return null;
        }
        final bps modelEvokerFangs = (bps)model;
        if (modelPart.equals("base")) {
            return (brs)Reflector.getFieldValue(modelEvokerFangs, Reflector.ModelEvokerFangs_ModelRenderers, 0);
        }
        if (modelPart.equals("upper_jaw")) {
            return (brs)Reflector.getFieldValue(modelEvokerFangs, Reflector.ModelEvokerFangs_ModelRenderers, 1);
        }
        if (modelPart.equals("lower_jaw")) {
            return (brs)Reflector.getFieldValue(modelEvokerFangs, Reflector.ModelEvokerFangs_ModelRenderers, 2);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "base", "upper_jaw", "lower_jaw" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzh render = new bzh(renderManager);
        if (!Reflector.RenderEvokerFangs_model.exists()) {
            Config.warn("Field not found: RenderEvokerFangs.model");
            return null;
        }
        Reflector.setFieldValue(render, Reflector.RenderEvokerFangs_model, modelBase);
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
