// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

public class ModelAdapterSpider extends ModelAdapter
{
    public ModelAdapterSpider() {
        super(adn.class, "spider", 1.0f);
    }
    
    protected ModelAdapterSpider(final Class entityClass, final String name, final float shadowSize) {
        super(entityClass, name, shadowSize);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bra();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bra)) {
            return null;
        }
        final bra modelSpider = (bra)model;
        if (modelPart.equals("head")) {
            return modelSpider.a;
        }
        if (modelPart.equals("neck")) {
            return modelSpider.b;
        }
        if (modelPart.equals("body")) {
            return modelSpider.c;
        }
        if (modelPart.equals("leg1")) {
            return modelSpider.d;
        }
        if (modelPart.equals("leg2")) {
            return modelSpider.e;
        }
        if (modelPart.equals("leg3")) {
            return modelSpider.f;
        }
        if (modelPart.equals("leg4")) {
            return modelSpider.g;
        }
        if (modelPart.equals("leg5")) {
            return modelSpider.h;
        }
        if (modelPart.equals("leg6")) {
            return modelSpider.i;
        }
        if (modelPart.equals("leg7")) {
            return modelSpider.j;
        }
        if (modelPart.equals("leg8")) {
            return modelSpider.k;
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "head", "neck", "body", "leg1", "leg2", "leg3", "leg4", "leg5", "leg6", "leg7", "leg8" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final caw render = new caw(renderManager);
        render.f = modelBase;
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
