// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import net.optifine.reflect.Reflector;

public class ModelAdapterEnderCrystalNoBase extends ModelAdapterEnderCrystal
{
    public ModelAdapterEnderCrystalNoBase() {
        super("end_crystal_no_base");
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bro(0.0f, false);
    }
    
    @Override
    public String[] getModelRendererNames() {
        String[] names = super.getModelRendererNames();
        names = (String[])Config.removeObjectFromArray(names, "base");
        return names;
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        final bzg renderObj = renderManager.getEntityRenderMap().get(abc.class);
        if (!(renderObj instanceof bzb)) {
            Config.warn("Not an instance of RenderEnderCrystal: " + renderObj);
            return null;
        }
        final bzb render = (bzb)renderObj;
        if (!Reflector.RenderEnderCrystal_modelEnderCrystalNoBase.exists()) {
            Config.warn("Field not found: RenderEnderCrystal.modelEnderCrystalNoBase");
            return null;
        }
        Reflector.setFieldValue(render, Reflector.RenderEnderCrystal_modelEnderCrystalNoBase, modelBase);
        render.c = shadowSize;
        return (IEntityRenderer)render;
    }
}
