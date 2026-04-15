// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterGhast extends ModelAdapter
{
    public ModelAdapterGhast() {
        super(acy.class, "ghast", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpt();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpt)) {
            return null;
        }
        final bpt modelGhast = (bpt)model;
        if (modelPart.equals("body")) {
            return (brs)Reflector.getFieldValue(modelGhast, Reflector.ModelGhast_body);
        }
        final String PREFIX_TENTACLE = "tentacle";
        if (!modelPart.startsWith(PREFIX_TENTACLE)) {
            return null;
        }
        final brs[] tentacles = (brs[])Reflector.getFieldValue(modelGhast, Reflector.ModelGhast_tentacles);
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
        return new String[] { "body", "tentacle1", "tentacle2", "tentacle3", "tentacle4", "tentacle5", "tentacle6", "tentacle7", "tentacle8", "tentacle9" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzn render = new bzn(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
