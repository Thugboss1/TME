// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import java.util.Collection;
import codechicken.lib.render.OBJParser;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.entity.RenderManager;
import codechicken.lib.render.CCModel;
import com.brandon3055.draconicevolution.entity.EntityChaosImplosion;
import net.minecraft.client.renderer.entity.Render;

public class RenderEntityChaosVortex extends Render<EntityChaosImplosion>
{
    private static CCModel model;
    
    public RenderEntityChaosVortex(final RenderManager manager) {
        super(manager);
        final Map<String, CCModel> map = OBJParser.parseModels(ResourceHelperDE.getResource("models/reactor_core_model.obj"));
        RenderEntityChaosVortex.model = CCModel.combine((Collection)map.values());
    }
    
    public void doRender(final EntityChaosImplosion entity, final double x, final double y, final double z, final float f1, final float tick) {
    }
    
    protected ResourceLocation getEntityTexture(final EntityChaosImplosion entity) {
        return null;
    }
}
