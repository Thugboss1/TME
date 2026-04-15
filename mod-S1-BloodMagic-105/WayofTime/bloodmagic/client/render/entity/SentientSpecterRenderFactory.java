// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.mob.EntitySentientSpecter;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class SentientSpecterRenderFactory implements IRenderFactory<EntitySentientSpecter>
{
    public Render<? super EntitySentientSpecter> createRenderFor(final RenderManager manager) {
        return (Render<? super EntitySentientSpecter>)new RenderSentientSpecter(manager);
    }
}
