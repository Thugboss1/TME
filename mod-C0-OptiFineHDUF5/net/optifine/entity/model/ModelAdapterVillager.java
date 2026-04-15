// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterVillager extends ModelAdapter
{
    public ModelAdapterVillager() {
        super(ady.class, "villager", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new brg(0.0f);
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof brg)) {
            return null;
        }
        final brg modelVillager = (brg)model;
        if (modelPart.equals("head")) {
            return modelVillager.a;
        }
        if (modelPart.equals("body")) {
            return modelVillager.b;
        }
        if (modelPart.equals("arms")) {
            return modelVillager.c;
        }
        if (modelPart.equals("left_leg")) {
            return modelVillager.e;
        }
        if (modelPart.equals("right_leg")) {
            return modelVillager.d;
        }
        if (modelPart.equals("nose")) {
            return modelVillager.f;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head", "body", "arms", "right_leg", "left_leg", "nose" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbg render = new cbg(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
