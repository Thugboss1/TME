// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.renderer;

import net.minecraftforge.fml.client.registry.IRenderFactory;
import artifacts.client.model.entity.ModelHallowStar;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import javax.annotation.ParametersAreNonnullByDefault;
import artifacts.common.entity.EntityHallowStar;
import net.minecraft.client.renderer.entity.Render;

@ParametersAreNonnullByDefault
public class RenderHallowStar extends Render<EntityHallowStar>
{
    public static final Factory FACTORY;
    private static final ResourceLocation TEXTURES;
    private static final ModelBase MODEL;
    
    public RenderHallowStar(final RenderManager manager) {
        super(manager);
        this.field_76989_e = 0.3f;
    }
    
    public void doRender(final EntityHallowStar entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        this.func_180548_c((Entity)entity);
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        RenderHallowStar.MODEL.func_78088_a((Entity)entity, 0.0f, 0.0f, (entity.ticksAlive + partialTicks) * 30.0f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityHallowStar entity) {
        return RenderHallowStar.TEXTURES;
    }
    
    static {
        FACTORY = new Factory();
        TEXTURES = new ResourceLocation("artifacts", "textures/entity/hallow_star/hallow_star.png");
        MODEL = new ModelHallowStar();
    }
    
    public static class Factory implements IRenderFactory<EntityHallowStar>
    {
        public Render<? super EntityHallowStar> createRenderFor(final RenderManager manager) {
            return new RenderHallowStar(manager);
        }
    }
}
