// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterEnderCrystal extends ModelAdapter
{
    public ModelAdapterEnderCrystal() {
        this("end_crystal");
    }
    
    protected ModelAdapterEnderCrystal(final String name) {
        super(abc.class, name, 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bro(0.0f, true);
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bro)) {
            return null;
        }
        final bro modelEnderCrystal = (bro)model;
        if (modelPart.equals("cube")) {
            return (brs)Reflector.getFieldValue(modelEnderCrystal, Reflector.ModelEnderCrystal_ModelRenderers, 0);
        }
        if (modelPart.equals("glass")) {
            return (brs)Reflector.getFieldValue(modelEnderCrystal, Reflector.ModelEnderCrystal_ModelRenderers, 1);
        }
        if (modelPart.equals("base")) {
            return (brs)Reflector.getFieldValue(modelEnderCrystal, Reflector.ModelEnderCrystal_ModelRenderers, 2);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "cube", "glass", "base" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzg renderObj = renderManager.getEntityRenderMap().get(abc.class);
        if (!(renderObj instanceof bzb)) {
            Config.warn("Not an instance of RenderEnderCrystal: " + renderObj);
            return null;
        }
        final bzb render = (bzb)renderObj;
        if (!Reflector.RenderEnderCrystal_modelEnderCrystal.exists()) {
            Config.warn("Field not found: RenderEnderCrystal.modelEnderCrystal");
            return null;
        }
        Reflector.setFieldValue(render, Reflector.RenderEnderCrystal_modelEnderCrystal, modelBase);
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
