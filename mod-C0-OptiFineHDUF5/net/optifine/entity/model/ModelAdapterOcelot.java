// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import java.util.HashMap;
import net.optifine.reflect.Reflector;
import java.util.Map;

public class ModelAdapterOcelot extends ModelAdapter
{
    private static Map<String, Integer> mapPartFields;
    
    public ModelAdapterOcelot() {
        super(aab.class, "ocelot", 0.4f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqg();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqg)) {
            return null;
        }
        final bqg modelOcelot = (bqg)model;
        final Map<String, Integer> mapParts = getMapPartFields();
        if (mapParts.containsKey(modelPart)) {
            final int index = mapParts.get(modelPart);
            return (brs)Reflector.getFieldValue(modelOcelot, Reflector.ModelOcelot_ModelRenderers, index);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "back_left_leg", "back_right_leg", "front_left_leg", "front_right_leg", "tail", "tail2", "head", "body" };
    }
    
    private static Map<String, Integer> getMapPartFields() {
        if (ModelAdapterOcelot.mapPartFields != null) {
            return ModelAdapterOcelot.mapPartFields;
        }
        (ModelAdapterOcelot.mapPartFields = new HashMap<String, Integer>()).put("back_left_leg", 0);
        ModelAdapterOcelot.mapPartFields.put("back_right_leg", 1);
        ModelAdapterOcelot.mapPartFields.put("front_left_leg", 2);
        ModelAdapterOcelot.mapPartFields.put("front_right_leg", 3);
        ModelAdapterOcelot.mapPartFields.put("tail", 4);
        ModelAdapterOcelot.mapPartFields.put("tail2", 5);
        ModelAdapterOcelot.mapPartFields.put("head", 6);
        ModelAdapterOcelot.mapPartFields.put("body", 7);
        return ModelAdapterOcelot.mapPartFields;
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cah render = new cah(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
    
    static {
        ModelAdapterOcelot.mapPartFields = null;
    }
}
