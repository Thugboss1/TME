// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterEndermite extends ModelAdapter
{
    public ModelAdapterEndermite() {
        super(acv.class, "endermite", 0.3f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpr();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpr)) {
            return null;
        }
        final bpr modelEnderMite = (bpr)model;
        final String PREFIX_BODY = "body";
        if (!modelPart.startsWith(PREFIX_BODY)) {
            return null;
        }
        final brs[] bodyParts = (brs[])Reflector.getFieldValue(modelEnderMite, Reflector.ModelEnderMite_bodyParts);
        if (bodyParts == null) {
            return null;
        }
        final String numStr = modelPart.substring(PREFIX_BODY.length());
        int index = Config.parseInt(numStr, -1);
        --index;
        if (index < 0 || index >= bodyParts.length) {
            return null;
        }
        return bodyParts[index];
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body1", "body2", "body3", "body4" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bze render = new bze(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
