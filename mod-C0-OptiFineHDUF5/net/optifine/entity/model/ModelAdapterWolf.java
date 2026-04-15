// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterWolf extends ModelAdapter
{
    public ModelAdapterWolf() {
        super(aam.class, "wolf", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new brk();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof brk)) {
            return null;
        }
        final brk modelWolf = (brk)model;
        if (modelPart.equals("head")) {
            return modelWolf.a;
        }
        if (modelPart.equals("body")) {
            return modelWolf.b;
        }
        if (modelPart.equals("leg1")) {
            return modelWolf.c;
        }
        if (modelPart.equals("leg2")) {
            return modelWolf.d;
        }
        if (modelPart.equals("leg3")) {
            return modelWolf.e;
        }
        if (modelPart.equals("leg4")) {
            return modelWolf.f;
        }
        if (modelPart.equals("tail")) {
            return (brs)Reflector.getFieldValue(modelWolf, Reflector.ModelWolf_tail);
        }
        if (modelPart.equals("mane")) {
            return (brs)Reflector.getFieldValue(modelWolf, Reflector.ModelWolf_mane);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head", "body", "leg1", "leg2", "leg3", "leg4", "tail", "mane" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbm render = new cbm(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
