// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterIronGolem extends ModelAdapter
{
    public ModelAdapterIronGolem() {
        super(aak.class, "iron_golem", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new brf();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof brf)) {
            return null;
        }
        final brf modelIronGolem = (brf)model;
        if (modelPart.equals("head")) {
            return modelIronGolem.a;
        }
        if (modelPart.equals("body")) {
            return modelIronGolem.b;
        }
        if (modelPart.equals("left_arm")) {
            return modelIronGolem.d;
        }
        if (modelPart.equals("right_arm")) {
            return modelIronGolem.c;
        }
        if (modelPart.equals("left_leg")) {
            return modelIronGolem.e;
        }
        if (modelPart.equals("right_leg")) {
            return modelIronGolem.f;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head", "body", "right_arm", "left_arm", "left_leg", "right_leg" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cbf render = new cbf(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
