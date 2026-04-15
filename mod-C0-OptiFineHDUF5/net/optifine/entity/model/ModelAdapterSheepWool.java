// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model;

import java.util.Iterator;
import java.util.List;

public class ModelAdapterSheepWool extends ModelAdapterQuadruped
{
    public ModelAdapterSheepWool() {
        super(aag.class, "sheep_wool", 0.7f);
    }
    
    @Override
    public bqf makeModel() {
        return (bqf)new bqo();
    }
    
    @Override
    public IEntityRenderer makeEntityRender(final bqf modelBase, final float shadowSize) {
        final bzf renderManager = bib.z().ac();
        bzg render = renderManager.getEntityRenderMap().get(aag.class);
        if (!(render instanceof cao)) {
            Config.warn("Not a RenderSheep: " + render);
            return null;
        }
        if (render.getEntityClass() == null) {
            final cao rs = new cao(renderManager);
            rs.f = (bqf)new bqp();
            rs.c = 0.7f;
            render = (bzg)rs;
        }
        final cao renderSheep = (cao)render;
        final List<ccg<aag>> list = renderSheep.getLayerRenderers();
        final Iterator it = list.iterator();
        while (it.hasNext()) {
            final ccg layerRenderer = it.next();
            if (layerRenderer instanceof cch) {
                it.remove();
            }
        }
        final cch layer = new cch(renderSheep);
        layer.c = (bqo)modelBase;
        renderSheep.a((ccg)layer);
        return (IEntityRenderer)renderSheep;
    }
}
