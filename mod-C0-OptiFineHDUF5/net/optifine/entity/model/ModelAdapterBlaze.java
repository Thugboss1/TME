// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterBlaze extends ModelAdapter
{
    public ModelAdapterBlaze() {
        super(acq.class, "blaze", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpi();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpi)) {
            return null;
        }
        final bpi modelBlaze = (bpi)model;
        if (modelPart.equals("head")) {
            return (brs)Reflector.getFieldValue(modelBlaze, Reflector.ModelBlaze_blazeHead);
        }
        final String PREFIX_STICK = "stick";
        if (!modelPart.startsWith(PREFIX_STICK)) {
            return null;
        }
        final brs[] sticks = (brs[])Reflector.getFieldValue(modelBlaze, Reflector.ModelBlaze_blazeSticks);
        if (sticks == null) {
            return null;
        }
        final String numStr = modelPart.substring(PREFIX_STICK.length());
        int index = Config.parseInt(numStr, -1);
        --index;
        if (index < 0 || index >= sticks.length) {
            return null;
        }
        return sticks[index];
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head", "stick1", "stick2", "stick3", "stick4", "stick5", "stick6", "stick7", "stick8", "stick9", "stick10", "stick11", "stick12" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bys render = new bys(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
