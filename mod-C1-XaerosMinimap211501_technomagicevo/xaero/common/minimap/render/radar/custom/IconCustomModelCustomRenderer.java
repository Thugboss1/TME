// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.render.radar.custom;

import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import xaero.common.minimap.render.radar.EntityIconModelPartsRenderer;
import net.minecraft.client.model.ModelRenderer;
import java.util.ArrayList;

public abstract class IconCustomModelCustomRenderer extends IconRenderTypeCustomRenderer
{
    @Override
    protected ArrayList<ModelRenderer> getRenderedModelsDest(final ArrayList<ModelRenderer> renderedModels) {
        return renderedModels;
    }
    
    @Override
    protected abstract Iterable<ModelRenderer> getModelRenderers(final EntityIconModelPartsRenderer p0, final ArrayList<ModelRenderer> p1, final Entity p2, final ModelBase p3);
}
