// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterChestLarge extends ModelAdapter
{
    public ModelAdapterChestLarge() {
        super(avl.class, "chest_large", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpz();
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
        bwy renderer = dispatcher.a((Class)avl.class);
        if (!(renderer instanceof bwz)) {
            return null;
        }
        if (renderer.getEntityClass() == null) {
            renderer = (bwy)new bwz();
            renderer.a(dispatcher);
        }
        if (!Reflector.TileEntityChestRenderer_largeChest.exists()) {
            Config.warn("Field not found: TileEntityChestRenderer.largeChest");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntityChestRenderer_largeChest, modelBase);
        return (IEntityRenderer)renderer;
    }
}
