// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.tools.common.client.renderer;

import slimeknights.tconstruct.library.entity.EntityProjectileBase;
import net.minecraft.client.renderer.entity.RenderManager;
import slimeknights.tconstruct.tools.common.entity.EntityBolt;
import slimeknights.tconstruct.library.client.renderer.RenderProjectileBase;

public class RenderBolt extends RenderProjectileBase<EntityBolt>
{
    public RenderBolt(final RenderManager renderManager) {
        super(renderManager);
    }
    
    @Override
    protected void customCustomRendering(final EntityBolt entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
    }
}
