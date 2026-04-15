// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.projectile.EntityBloodLight;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class BloodLightRenderFactory implements IRenderFactory<EntityBloodLight>
{
    public Render<? super EntityBloodLight> createRenderFor(final RenderManager manager) {
        return new RenderEntityBloodLight(manager);
    }
}
