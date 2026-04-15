// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.mob.EntityMimic;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class MimicRenderFactory implements IRenderFactory<EntityMimic>
{
    public Render<? super EntityMimic> createRenderFor(final RenderManager manager) {
        return (Render<? super EntityMimic>)new RenderEntityMimic(manager);
    }
}
