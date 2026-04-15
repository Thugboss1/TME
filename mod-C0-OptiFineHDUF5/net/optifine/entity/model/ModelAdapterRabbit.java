// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import java.util.HashMap;
import net.optifine.reflect.Reflector;
import java.util.Map;

public class ModelAdapterRabbit extends ModelAdapter
{
    private static Map<String, Integer> mapPartFields;
    
    public ModelAdapterRabbit() {
        super(aaf.class, "rabbit", 0.3f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqn();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqn)) {
            return null;
        }
        final bqn modelRabbit = (bqn)model;
        final Map<String, Integer> mapParts = getMapPartFields();
        if (mapParts.containsKey(modelPart)) {
            final int index = mapParts.get(modelPart);
            return (brs)Reflector.getFieldValue(modelRabbit, Reflector.ModelRabbit_renderers, index);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "left_foot", "right_foot", "left_thigh", "right_thigh", "body", "left_arm", "right_arm", "head", "right_ear", "left_ear", "tail", "nose" };
    }
    
    private static Map<String, Integer> getMapPartFields() {
        if (ModelAdapterRabbit.mapPartFields != null) {
            return ModelAdapterRabbit.mapPartFields;
        }
        (ModelAdapterRabbit.mapPartFields = new HashMap<String, Integer>()).put("left_foot", 0);
        ModelAdapterRabbit.mapPartFields.put("right_foot", 1);
        ModelAdapterRabbit.mapPartFields.put("left_thigh", 2);
        ModelAdapterRabbit.mapPartFields.put("right_thigh", 3);
        ModelAdapterRabbit.mapPartFields.put("body", 4);
        ModelAdapterRabbit.mapPartFields.put("left_arm", 5);
        ModelAdapterRabbit.mapPartFields.put("right_arm", 6);
        ModelAdapterRabbit.mapPartFields.put("head", 7);
        ModelAdapterRabbit.mapPartFields.put("right_ear", 8);
        ModelAdapterRabbit.mapPartFields.put("left_ear", 9);
        ModelAdapterRabbit.mapPartFields.put("tail", 10);
        ModelAdapterRabbit.mapPartFields.put("nose", 11);
        return ModelAdapterRabbit.mapPartFields;
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final can render = new can(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
    
    static {
        ModelAdapterRabbit.mapPartFields = null;
    }
}
