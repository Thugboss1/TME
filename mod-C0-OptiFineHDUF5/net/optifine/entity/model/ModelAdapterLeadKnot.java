// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterLeadKnot extends ModelAdapter
{
    public ModelAdapterLeadKnot() {
        super(acc.class, "lead_knot", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqb();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqb)) {
            return null;
        }
        final bqb modelLeashKnot = (bqb)model;
        if (modelPart.equals("knot")) {
            return modelLeashKnot.a;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "knot" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzy render = new bzy(renderManager);
        if (!Reflector.RenderLeashKnot_leashKnotModel.exists()) {
            Config.warn("Field not found: RenderLeashKnot.leashKnotModel");
            return null;
        }
        Reflector.setFieldValue(render, Reflector.RenderLeashKnot_leashKnotModel, modelBase);
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
