// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterHeadDragon extends ModelAdapter
{
    public ModelAdapterHeadDragon() {
        super(awd.class, "head_dragon", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new brm(0.0f);
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof brm)) {
            return null;
        }
        final brm modelDragonHead = (brm)model;
        if (modelPart.equals("head")) {
            return (brs)Reflector.getFieldValue(modelDragonHead, Reflector.ModelDragonHead_head);
        }
        if (modelPart.equals("jaw")) {
            return (brs)Reflector.getFieldValue(modelDragonHead, Reflector.ModelDragonHead_jaw);
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head", "jaw" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bwx dispatcher = bwx.a;
        bwy renderer = dispatcher.a((Class)awd.class);
        if (!(renderer instanceof bxg)) {
            return null;
        }
        if (renderer.getEntityClass() == null) {
            renderer = (bwy)new bxg();
            renderer.a(dispatcher);
        }
        if (!Reflector.TileEntitySkullRenderer_dragonHead.exists()) {
            Config.warn("Field not found: TileEntitySkullRenderer.dragonHead");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntitySkullRenderer_dragonHead, modelBase);
        return (IEntityRenderer)renderer;
    }
}
