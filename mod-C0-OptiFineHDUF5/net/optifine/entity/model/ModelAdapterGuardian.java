// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterGuardian extends ModelAdapter
{
    public ModelAdapterGuardian() {
        super(ada.class, "guardian", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpu();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpu)) {
            return null;
        }
        final bpu modelGuardian = (bpu)model;
        if (modelPart.equals("body")) {
            return (brs)Reflector.getFieldValue(modelGuardian, Reflector.ModelGuardian_body);
        }
        if (modelPart.equals("eye")) {
            return (brs)Reflector.getFieldValue(modelGuardian, Reflector.ModelGuardian_eye);
        }
        final String PREFIX_SPINE = "spine";
        if (modelPart.startsWith(PREFIX_SPINE)) {
            final brs[] spines = (brs[])Reflector.getFieldValue(modelGuardian, Reflector.ModelGuardian_spines);
            if (spines == null) {
                return null;
            }
            final String numStr = modelPart.substring(PREFIX_SPINE.length());
            int index = Config.parseInt(numStr, -1);
            --index;
            if (index < 0 || index >= spines.length) {
                return null;
            }
            return spines[index];
        }
        else {
            final String PREFIX_TAIL = "tail";
            if (!modelPart.startsWith(PREFIX_TAIL)) {
                return null;
            }
            final brs[] tails = (brs[])Reflector.getFieldValue(modelGuardian, Reflector.ModelGuardian_tail);
            if (tails == null) {
                return null;
            }
            final String numStr2 = modelPart.substring(PREFIX_TAIL.length());
            int index2 = Config.parseInt(numStr2, -1);
            --index2;
            if (index2 < 0 || index2 >= tails.length) {
                return null;
            }
            return tails[index2];
        }
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body", "eye", "spine1", "spine2", "spine3", "spine4", "spine5", "spine6", "spine7", "spine8", "spine9", "spine10", "spine11", "spine12", "tail1", "tail2", "tail3" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzp render = new bzp(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
