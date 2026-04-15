// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar.custom;

import java.util.Iterator;
import xaero.common.minimap.render.radar.ModelRenderDetectionElement;
import xaero.common.minimap.render.radar.resource.EntityIconModelConfig;
import net.minecraft.client.model.ModelRenderer;
import java.util.ArrayList;
import xaero.common.minimap.render.radar.EntityIconModelPartsRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.Render;
import xaero.common.minimap.render.radar.EntityIconPrerenderer;
import java.util.List;

public class MultiLayerIconCustomRenderer extends EntityIconCustomRenderer
{
    private List<EntityIconCustomRenderer> layers;
    
    public MultiLayerIconCustomRenderer(final List<EntityIconCustomRenderer> layers) {
        this.layers = layers;
    }
    
    @Override
    public ModelRenderer render(final EntityIconPrerenderer prerenderer, final Render entityRenderer, final Entity e, final ModelBase defaultModel, final EntityIconModelPartsRenderer modelPartsRenderer, final ArrayList<ModelRenderer> renderedModels, ModelRenderer mainPart, final EntityIconModelConfig modelConfig, final ModelRenderDetectionElement mrde) {
        for (final EntityIconCustomRenderer layer : this.layers) {
            mainPart = layer.render(prerenderer, entityRenderer, e, defaultModel, modelPartsRenderer, renderedModels, mainPart, modelConfig, mrde);
        }
        return mainPart;
    }
}
