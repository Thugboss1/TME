// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterSign extends ModelAdapter
{
    public ModelAdapterSign() {
        super(awc.class, "sign", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqt();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqt)) {
            return null;
        }
        final bqt modelSign = (bqt)model;
        if (modelPart.equals("board")) {
            return modelSign.a;
        }
        if (modelPart.equals("stick")) {
            return modelSign.b;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "board", "stick" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bwx dispatcher = bwx.a;
        bwy renderer = dispatcher.a((Class)awc.class);
        if (!(renderer instanceof bxf)) {
            return null;
        }
        if (renderer.getEntityClass() == null) {
            renderer = (bwy)new bxf();
            renderer.a(dispatcher);
        }
        if (!Reflector.TileEntitySignRenderer_model.exists()) {
            Config.warn("Field not found: TileEntitySignRenderer.model");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntitySignRenderer_model, modelBase);
        return (IEntityRenderer)renderer;
    }
}
