// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterSnowman extends ModelAdapter
{
    public ModelAdapterSnowman() {
        super(aai.class, "snow_golem", 0.5f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqz();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqz)) {
            return null;
        }
        final bqz modelSnowman = (bqz)model;
        if (modelPart.equals("body")) {
            return modelSnowman.a;
        }
        if (modelPart.equals("body_bottom")) {
            return modelSnowman.b;
        }
        if (modelPart.equals("head")) {
            return modelSnowman.c;
        }
        if (modelPart.equals("left_hand")) {
            return modelSnowman.e;
        }
        if (modelPart.equals("right_hand")) {
            return modelSnowman.d;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "body", "body_bottom", "head", "right_hand", "left_hand" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cau render = new cau(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
