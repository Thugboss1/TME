// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterMagmaCube extends ModelAdapter
{
    public ModelAdapterMagmaCube() {
        super(add.class, "magma_cube", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqa();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqa)) {
            return null;
        }
        final bqa modelMagmaCube = (bqa)model;
        if (modelPart.equals("core")) {
            return (brs)Reflector.getFieldValue(modelMagmaCube, Reflector.ModelMagmaCube_core);
        }
        final String PREFIX_SEGMENTS = "segment";
        if (!modelPart.startsWith(PREFIX_SEGMENTS)) {
            return null;
        }
        final brs[] segments = (brs[])Reflector.getFieldValue(modelMagmaCube, Reflector.ModelMagmaCube_segments);
        if (segments == null) {
            return null;
        }
        final String numStr = modelPart.substring(PREFIX_SEGMENTS.length());
        int index = Config.parseInt(numStr, -1);
        --index;
        if (index < 0 || index >= segments.length) {
            return null;
        }
        return segments[index];
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "core", "segment1", "segment2", "segment3", "segment4", "segment5", "segment6", "segment7", "segment8" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzx render = new bzx(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
