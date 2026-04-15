// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedChicken;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class CorruptedChickenRenderFactory implements IRenderFactory<EntityCorruptedChicken>
{
    public Render<? super EntityCorruptedChicken> createRenderFor(final RenderManager manager) {
        return (Render<? super EntityCorruptedChicken>)new RenderCorruptedChicken(manager);
    }
}
