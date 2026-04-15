// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterBook extends ModelAdapter
{
    public ModelAdapterBook() {
        super(avr.class, "book", 0.0f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bpk();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bpk)) {
            return null;
        }
        final bpk modelBook = (bpk)model;
        if (modelPart.equals("cover_right")) {
            return modelBook.a;
        }
        if (modelPart.equals("cover_left")) {
            return modelBook.b;
        }
        if (modelPart.equals("pages_right")) {
            return modelBook.c;
        }
        if (modelPart.equals("pages_left")) {
            return modelBook.d;
        }
        if (modelPart.equals("flipping_page_right")) {
            return modelBook.e;
        }
        if (modelPart.equals("flipping_page_left")) {
            return modelBook.f;
        }
        if (modelPart.equals("book_spine")) {
            return modelBook.g;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "cover_right", "cover_left", "pages_right", "pages_left", "flipping_page_right", "flipping_page_left", "book_spine" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bwx dispatcher = bwx.a;
        bwy renderer = dispatcher.a((Class)avr.class);
        if (!(renderer instanceof bxa)) {
            return null;
        }
        if (renderer.getEntityClass() == null) {
            renderer = (bwy)new bxa();
            renderer.a(dispatcher);
        }
        if (!Reflector.TileEntityEnchantmentTableRenderer_modelBook.exists()) {
            Config.warn("Field not found: TileEntityEnchantmentTableRenderer.modelBook");
            return null;
        }
        Reflector.setFieldValue(renderer, Reflector.TileEntityEnchantmentTableRenderer_modelBook, modelBase);
        return (IEntityRenderer)renderer;
    }
}
