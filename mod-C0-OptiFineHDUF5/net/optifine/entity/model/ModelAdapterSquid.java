// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterSquid extends ModelAdapter
{
    public ModelAdapterSquid() {
        super(aaj.class, "squid", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new brb();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof brb)) {
            return null;
        }
        final brb modelSquid = (brb)model;
        if (modelPart.equals("body")) {
            return (brs)Reflector.getFieldValue(modelSquid, Reflector.ModelSquid_body);
        }
        final String PREFIX_TENTACLE = "tentacle";
        if (!modelPart.startsWith(PREFIX_TENTACLE)) {
            return null;
        }
        final brs[] tentacles = (brs[])Reflector.getFieldValue(modelSquid, Reflector.ModelSquid_tentacles);
        if (tentacles == null) {
            return null;
        }
        final String numStr = modelPart.substring(PREFIX_TENTACLE.length());
        int index = Config.parseInt(numStr, -1);
        --index;
        if (index < 0 || index >= tentacles.length) {
            return null;
        }
        return tentacles[index];
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body", "tentacle1", "tentacle2", "tentacle3", "tentacle4", "tentacle5", "tentacle6", "tentacle7", "tentacle8" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cax render = new cax(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
