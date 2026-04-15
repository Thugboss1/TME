// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterArmorStand extends ModelAdapterBiped
{
    public ModelAdapterArmorStand() {
        super(abz.class, "armor_stand", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpe();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpe)) {
            return null;
        }
        final bpe modelArmorStand = (bpe)model;
        if (modelPart.equals("right")) {
            return modelArmorStand.a;
        }
        if (modelPart.equals("left")) {
            return modelArmorStand.b;
        }
        if (modelPart.equals("waist")) {
            return modelArmorStand.c;
        }
        if (modelPart.equals("base")) {
            return modelArmorStand.d;
        }
        return super.getModelRenderer((bqf)modelArmorStand, modelPart);
    }
    
    @Override
    public String[] getModelRendererNames() {
        String[] names = super.getModelRendererNames();
        names = (String[])Config.addObjectsToArray(names, new String[] { "right", "left", "waist", "base" });
        return names;
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final byp render = new byp(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
