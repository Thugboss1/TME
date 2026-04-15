// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.projectile.EntitySoulSnare;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class SoulSnareRenderFactory implements IRenderFactory<EntitySoulSnare>
{
    public Render<? super EntitySoulSnare> createRenderFor(final RenderManager manager) {
        return new RenderEntitySoulSnare(manager);
    }
}
