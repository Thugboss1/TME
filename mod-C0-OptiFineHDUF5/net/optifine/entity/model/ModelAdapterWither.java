// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterWither extends ModelAdapter
{
    public ModelAdapterWither() {
        super(abx.class, "wither", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new brj(0.0f);
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof brj)) {
            return null;
        }
        final brj modelWither = (brj)model;
        final String PREFIX_BODY = "body";
        if (modelPart.startsWith(PREFIX_BODY)) {
            final brs[] bodyParts = (brs[])Reflector.getFieldValue(modelWither, Reflector.ModelWither_bodyParts);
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
            final String PREFIX_HEAD = "head";
            if (!modelPart.startsWith(PREFIX_HEAD)) {
                return null;
            }
            final brs[] heads = (brs[])Reflector.getFieldValue(modelWither, Reflector.ModelWither_heads);
            if (heads == null) {
                return null;
            }
            final String numStr2 = modelPart.substring(PREFIX_HEAD.length());
            int index2 = Config.parseInt(numStr2, -1);
            --index2;
            if (index2 < 0 || index2 >= heads.length) {
                return null;
            }
            return heads[index2];
        }
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body1", "body2", "body3", "head1", "head2", "head3" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbj render = new cbj(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
