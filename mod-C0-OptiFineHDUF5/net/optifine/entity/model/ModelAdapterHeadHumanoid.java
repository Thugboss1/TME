// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterHeadHumanoid extends ModelAdapter
{
    public ModelAdapterHeadHumanoid() {
        super(awd.class, "head_humanoid", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpw();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpw)) {
            return null;
        }
        final bpw modelHumanoidHead = (bpw)model;
        if (modelPart.equals("head")) {
            return modelHumanoidHead.a;
        }
        if (!modelPart.equals("head2")) {
            return null;
        }
        if (!Reflector.ModelHumanoidHead_head.exists()) {
            return null;
        }
        return (brs)Reflector.getFieldValue(modelHumanoidHead, Reflector.ModelHumanoidHead_head);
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
