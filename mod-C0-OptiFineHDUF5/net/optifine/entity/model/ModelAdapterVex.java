// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterVex extends ModelAdapterBiped
{
    public ModelAdapterVex() {
        super(adp.class, "vex", 0.3f);
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bre)) {
            return null;
        }
        final brs modelRenderer = super.getModelRenderer(model, modelPart);
        if (modelRenderer != null) {
            return modelRenderer;
        }
        final bre modelVex = (bre)model;
        if (modelPart.equals("left_wing")) {
            return (brs)Reflector.getFieldValue(modelVex, Reflector.ModelVex_leftWing);
        }
        if (modelPart.equals("right_wing")) {
            return (brs)Reflector.getFieldValue(modelVex, Reflector.ModelVex_rightWing);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        String[] names = super.getModelRendererNames();
        names = (String[])Config.addObjectsToArray(names, new String[] { "left_wing", "right_wing" });
        return names;
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bre();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbe render = new cbe(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
