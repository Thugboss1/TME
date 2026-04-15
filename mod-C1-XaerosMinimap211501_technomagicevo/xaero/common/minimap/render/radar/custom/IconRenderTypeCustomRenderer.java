// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar.custom;

import xaero.common.minimap.render.radar.ModelRenderDetectionElement;
import xaero.common.minimap.render.radar.resource.EntityIconModelConfig;
import net.minecraft.client.model.ModelRenderer;
import java.util.ArrayList;
import xaero.common.minimap.render.radar.EntityIconModelPartsRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.Render;
import xaero.common.minimap.render.radar.EntityIconPrerenderer;

public abstract class IconRenderTypeCustomRenderer extends EntityIconCustomRenderer
{
    @Override
    public ModelRenderer render(final EntityIconPrerenderer prerenderer, final Render entityRenderer, final Entity entity, final ModelBase defaultModel, final EntityIconModelPartsRenderer modelPartsRenderer, final ArrayList<ModelRenderer> renderedModels, ModelRenderer mainPart, final EntityIconModelConfig modelConfig, final ModelRenderDetectionElement mrde) {
        if (!this.preRender(entityRenderer, entity)) {
            return mainPart;
        }
        mainPart = modelPartsRenderer.renderPartsIterable(renderedModels, this.getRenderedModelsDest(renderedModels), mainPart, modelConfig.modelPartsRotationReset, mrde);
        this.postRender(entity);
        return mainPart;
    }
    
    protected abstract boolean preRender(final Render p0, final Entity p1);
    
    protected abstract void postRender(final Entity p0);
    
    protected Iterable<ModelRenderer> getModelRenderers(final EntityIconModelPartsRenderer modelPartsRenderer, final ArrayList<ModelRenderer> renderedModels, final Entity entity, final ModelBase defaultModel) {
        return renderedModels;
    }
    
    protected ArrayList<ModelRenderer> getRenderedModelsDest(final ArrayList<ModelRenderer> renderedModels) {
        return new ArrayList<ModelRenderer>();
    }
}
