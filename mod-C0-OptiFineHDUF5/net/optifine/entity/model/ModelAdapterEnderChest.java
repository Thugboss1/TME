// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterEnderChest extends ModelAdapter
{
    public ModelAdapterEnderChest() {
        super(avs.class, "ender_chest", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpl();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpl)) {
            return null;
        }
        final bpl modelChest = (bpl)model;
        if (modelPart.equals("lid")) {
            return modelChest.a;
        }
        if (modelPart.equals("base")) {
            return modelChest.b;
        }
        if (modelPart.equals("knob")) {
            return modelChest.c;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "lid", "base", "knob" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bwx dispatcher = bwx.a;
        bwy renderer = dispatcher.a((Class)avs.class);
        if (!(renderer instanceof bxb)) {
            return null;
        }
        if (renderer.getEntityClass() == null) {
            renderer = (bwy)new bxb();
            renderer.a(dispatcher);
        }
        if (!Reflector.TileEntityEnderChestRenderer_modelChest.exists()) {
            Config.warn("Field not found: TileEntityEnderChestRenderer.modelChest");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntityEnderChestRenderer_modelChest, modelBase);
        return (IEntityRenderer)renderer;
    }
}
