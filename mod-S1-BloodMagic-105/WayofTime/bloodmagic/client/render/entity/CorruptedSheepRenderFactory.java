// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.render.entity;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import WayofTime.bloodmagic.entity.mob.EntityCorruptedSheep;
import net.minecraftforge.fml.client.registry.IRenderFactory;

public class CorruptedSheepRenderFactory implements IRenderFactory<EntityCorruptedSheep>
{
    public Render<? super EntityCorruptedSheep> createRenderFor(final RenderManager manager) {
        return (Render<? super EntityCorruptedSheep>)new RenderCorruptedSheep(manager);
    }
}
