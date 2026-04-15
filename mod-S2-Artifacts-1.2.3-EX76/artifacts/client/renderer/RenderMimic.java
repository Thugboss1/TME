// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.renderer;

import net.minecraft.client.renderer.entity.Render;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import artifacts.client.model.entity.ModelMimic;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import javax.annotation.ParametersAreNonnullByDefault;
import artifacts.common.entity.EntityMimic;
import net.minecraft.client.renderer.entity.RenderLiving;

@ParametersAreNonnullByDefault
public class RenderMimic extends RenderLiving<EntityMimic>
{
    public static final Factory FACTORY;
    private static final ResourceLocation TEXTURES;
    
    protected RenderMimic(final RenderManager renderManager) {
        super(renderManager, (ModelBase)new ModelMimic(), 0.45f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityMimic entity) {
        return RenderMimic.TEXTURES;
    }
    
    static {
        FACTORY = new Factory();
        TEXTURES = new ResourceLocation("artifacts", "textures/entity/mimic/mimic.png");
    }
    
    public static class Factory implements IRenderFactory<EntityMimic>
    {
        public Render<? super EntityMimic> createRenderFor(final RenderManager manager) {
            return (Render<? super EntityMimic>)new RenderMimic(manager);
        }
    }
}
