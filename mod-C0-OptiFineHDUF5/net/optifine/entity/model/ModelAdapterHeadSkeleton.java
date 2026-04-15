// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterHeadSkeleton extends ModelAdapter
{
    public ModelAdapterHeadSkeleton() {
        super(awd.class, "head_skeleton", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqv(0, 0, 64, 32);
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqv)) {
            return null;
        }
        final bqv modelSkeletonHead = (bqv)model;
        if (modelPart.equals("head")) {
            return modelSkeletonHead.a;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head" };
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
        if (!Reflector.TileEntitySkullRenderer_humanoidHead.exists()) {
            Config.warn("Field not found: TileEntitySkullRenderer.humanoidHead");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntitySkullRenderer_humanoidHead, modelBase);
        return (IEntityRenderer)renderer;
    }
}
