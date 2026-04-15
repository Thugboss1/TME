// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterParrot extends ModelAdapter
{
    public ModelAdapterParrot() {
        super(aac.class, "parrot", 0.3f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqh();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqh)) {
            return null;
        }
        final bqh modelParrot = (bqh)model;
        if (modelPart.equals("body")) {
            return (brs)Reflector.getFieldValue(modelParrot, Reflector.ModelParrot_ModelRenderers, 0);
        }
        if (modelPart.equals("tail")) {
            return (brs)Reflector.getFieldValue(modelParrot, Reflector.ModelParrot_ModelRenderers, 1);
        }
        if (modelPart.equals("left_wing")) {
            return (brs)Reflector.getFieldValue(modelParrot, Reflector.ModelParrot_ModelRenderers, 2);
        }
        if (modelPart.equals("right_wing")) {
            return (brs)Reflector.getFieldValue(modelParrot, Reflector.ModelParrot_ModelRenderers, 3);
        }
        if (modelPart.equals("head")) {
            return (brs)Reflector.getFieldValue(modelParrot, Reflector.ModelParrot_ModelRenderers, 4);
        }
        if (modelPart.equals("left_leg")) {
            return (brs)Reflector.getFieldValue(modelParrot, Reflector.ModelParrot_ModelRenderers, 9);
        }
        if (modelPart.equals("right_leg")) {
            return (brs)Reflector.getFieldValue(modelParrot, Reflector.ModelParrot_ModelRenderers, 10);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body", "tail", "left_wing", "right_wing", "head", "left_leg", "right_leg" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final caj render = new caj(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
