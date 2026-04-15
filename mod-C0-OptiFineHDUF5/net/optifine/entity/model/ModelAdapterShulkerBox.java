// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterShulkerBox extends ModelAdapter
{
    public ModelAdapterShulkerBox() {
        super(awb.class, "shulker_box", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqs();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqs)) {
            return null;
        }
        final bqs modelShulker = (bqs)model;
        if (modelPart.equals("head")) {
            return modelShulker.c;
        }
        if (modelPart.equals("base")) {
            return modelShulker.a;
        }
        if (modelPart.equals("lid")) {
            return modelShulker.b;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "base", "lid", "head" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bwx dispatcher = bwx.a;
        bwy renderer = dispatcher.a((Class)awb.class);
        if (!(renderer instanceof bxe)) {
            return null;
        }
        if (renderer.getEntityClass() == null) {
            renderer = (bwy)new bxe((bqs)modelBase);
            renderer.a(dispatcher);
        }
        if (!Reflector.TileEntityShulkerBoxRenderer_model.exists()) {
            Config.warn("Field not found: TileEntityShulkerBoxRenderer.model");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntityShulkerBoxRenderer_model, modelBase);
        return (IEntityRenderer)renderer;
    }
}
