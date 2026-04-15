// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSpider;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class CorruptedSpiderRenderFactory implements IRenderFactory<EntityCorruptedSpider>
{
    public Render<? super EntityCorruptedSpider> createRenderFor(final RenderManager manager) {
        return (Render<? super EntityCorruptedSpider>)new RenderCorruptedSpider(manager);
    }
}
