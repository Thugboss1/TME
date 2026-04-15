// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterBanner extends ModelAdapter
{
    public ModelAdapterBanner() {
        super(avf.class, "banner", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpf();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpf)) {
            return null;
        }
        final bpf modelBanner = (bpf)model;
        if (modelPart.equals("slate")) {
            return modelBanner.a;
        }
        if (modelPart.equals("stand")) {
            return modelBanner.b;
        }
        if (modelPart.equals("top")) {
            return modelBanner.c;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "slate", "stand", "top" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bwx dispatcher = bwx.a;
        bwy renderer = dispatcher.a((Class)avf.class);
        if (!(renderer instanceof bwu)) {
            return null;
        }
        if (renderer.getEntityClass() == null) {
            renderer = (bwy)new bwu();
            renderer.a(dispatcher);
        }
        if (!Reflector.TileEntityBannerRenderer_bannerModel.exists()) {
            Config.warn("Field not found: TileEntityBannerRenderer.bannerModel");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntityBannerRenderer_bannerModel, modelBase);
        return (IEntityRenderer)renderer;
    }
}
