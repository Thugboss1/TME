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

public abstract class EntityIconCustomRenderer
{
    public abstract ModelRenderer render(final EntityIconPrerenderer p0, final Render p1, final Entity p2, final ModelBase p3, final EntityIconModelPartsRenderer p4, final ArrayList<ModelRenderer> p5, final ModelRenderer p6, final EntityIconModelConfig p7, final ModelRenderDetectionElement p8);
}
