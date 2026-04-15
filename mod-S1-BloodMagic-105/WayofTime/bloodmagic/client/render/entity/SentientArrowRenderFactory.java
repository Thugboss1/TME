// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.projectile.EntitySentientArrow;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class SentientArrowRenderFactory implements IRenderFactory<EntitySentientArrow>
{
    public Render<? super EntitySentientArrow> createRenderFor(final RenderManager manager) {
        return new RenderEntitySentientArrow(manager);
    }
}
