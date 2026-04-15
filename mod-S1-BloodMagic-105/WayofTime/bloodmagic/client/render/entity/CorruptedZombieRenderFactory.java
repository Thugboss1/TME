// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedZombie;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class CorruptedZombieRenderFactory implements IRenderFactory<EntityCorruptedZombie>
{
    public Render<? super EntityCorruptedZombie> createRenderFor(final RenderManager manager) {
        return (Render<? super EntityCorruptedZombie>)new RenderCorruptedZombie(manager);
    }
}
