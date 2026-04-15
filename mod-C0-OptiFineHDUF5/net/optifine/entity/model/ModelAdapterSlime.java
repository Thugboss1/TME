// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterSlime extends ModelAdapter
{
    public ModelAdapterSlime() {
        super(adl.class, "slime", 0.25f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqy(16);
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqy)) {
            return null;
        }
        final bqy modelSlime = (bqy)model;
        if (modelPart.equals("body")) {
            return (brs)Reflector.getFieldValue(modelSlime, Reflector.ModelSlime_ModelRenderers, 0);
        }
        if (modelPart.equals("left_eye")) {
            return (brs)Reflector.getFieldValue(modelSlime, Reflector.ModelSlime_ModelRenderers, 1);
        }
        if (modelPart.equals("right_eye")) {
            return (brs)Reflector.getFieldValue(modelSlime, Reflector.ModelSlime_ModelRenderers, 2);
        }
        if (modelPart.equals("mouth")) {
            return (brs)Reflector.getFieldValue(modelSlime, Reflector.ModelSlime_ModelRenderers, 3);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body", "left_eye", "right_eye", "mouth" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cat render = new cat(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
