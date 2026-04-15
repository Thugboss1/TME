// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterMinecart extends ModelAdapter
{
    public ModelAdapterMinecart() {
        super(afe.class, "minecart", 0.5f);
    }
    
    protected ModelAdapterMinecart(final Class entityClass, final String name, final float shadow) {
        super(entityClass, name, shadow);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqe();
    }
    
    @Override
    public brs getModelRenderer(final bqf model, final String modelPart) {
        if (!(model instanceof bqe)) {
            return null;
        }
        final bqe modelMinecart = (bqe)model;
        if (modelPart.equals("bottom")) {
            return modelMinecart.a[0];
        }
        if (modelPart.equals("back")) {
            return modelMinecart.a[1];
        }
        if (modelPart.equals("front")) {
            return modelMinecart.a[2];
        }
        if (modelPart.equals("right")) {
            return modelMinecart.a[3];
        }
        if (modelPart.equals("left")) {
            return modelMinecart.a[4];
        }
        if (modelPart.equals("dirt")) {
            return modelMinecart.a[5];
        }
        return null;
    }
    
    @Override
    public String[] getModelRendererNames() {
        return new String[] { "bottom", "back", "front", "right", "left", "dirt" };
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final cad render = new cad(renderManager);
        if (!Reflector.RenderMinecart_modelMinecart.exists()) {
            Config.warn("Field not found: RenderMinecart.modelMinecart");
            return null;
        }
        Reflector.setFieldValue(render, Reflector.RenderMinecart_modelMinecart, modelBase);
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
