// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterChicken extends ModelAdapter
{
    public ModelAdapterChicken() {
        super(zw.class, "chicken", 0.3f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpm();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpm)) {
            return null;
        }
        final bpm modelChicken = (bpm)model;
        if (modelPart.equals("head")) {
            return modelChicken.a;
        }
        if (modelPart.equals("body")) {
            return modelChicken.b;
        }
        if (modelPart.equals("right_leg")) {
            return modelChicken.c;
        }
        if (modelPart.equals("left_leg")) {
            return modelChicken.d;
        }
        if (modelPart.equals("right_wing")) {
            return modelChicken.e;
        }
        if (modelPart.equals("left_wing")) {
            return modelChicken.f;
        }
        if (modelPart.equals("bill")) {
            return modelChicken.g;
        }
        if (modelPart.equals("chin")) {
            return modelChicken.h;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head", "body", "right_leg", "left_leg", "right_wing", "left_wing", "bill", "chin" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final byv render = new byv(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
