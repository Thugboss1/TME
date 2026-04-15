// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterSilverfish extends ModelAdapter
{
    public ModelAdapterSilverfish() {
        super(adj.class, "silverfish", 0.3f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqu();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqu)) {
            return null;
        }
        final bqu modelSilverfish = (bqu)model;
        final String PREFIX_BODY = "body";
        if (modelPart.startsWith(PREFIX_BODY)) {
            final brs[] bodyParts = (brs[])Reflector.getFieldValue(modelSilverfish, Reflector.ModelSilverfish_bodyParts);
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
        else {
            final String PREFIX_WINGS = "wing";
            if (!modelPart.startsWith(PREFIX_WINGS)) {
                return null;
            }
            final brs[] wings = (brs[])Reflector.getFieldValue(modelSilverfish, Reflector.ModelSilverfish_wingParts);
            if (wings == null) {
                return null;
            }
            final String numStr2 = modelPart.substring(PREFIX_WINGS.length());
            int index2 = Config.parseInt(numStr2, -1);
            --index2;
            if (index2 < 0 || index2 >= wings.length) {
                return null;
            }
            return wings[index2];
        }
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body1", "body2", "body3", "body4", "body5", "body6", "body7", "wing1", "wing2", "wing3" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final car render = new car(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
