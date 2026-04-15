// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.renderer.entity;

import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import thaumcraft.common.entities.monster.boss.EntityEldritchWarden;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchWarden;
import thecodex6824.thaumicaugmentation.common.entity.EntityTAEldritchGuardian;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBase;
import thaumcraft.client.renderers.models.entity.ModelEldritchGuardian;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderTAEldritchGuardian extends RenderLiving<EntityLiving>
{
    protected static final ResourceLocation GUARDIAN;
    protected static final ResourceLocation WARDEN;
    
    public RenderTAEldritchGuardian(final RenderManager manager, final ModelEldritchGuardian model, final float shadowSize) {
        super(manager, (ModelBase)model, shadowSize);
    }
    
    public void func_76986_a(final EntityLiving entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179147_l();
        GlStateManager.func_179092_a(516, 0.003921569f);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        float alpha = 1.0f;
        Entity e = Minecraft.func_71410_x().func_175606_aa();
        if (e == null) {
            e = (Entity)Minecraft.func_71410_x().field_71439_g;
        }
        final float maxDist = (e.field_70170_p.func_175659_aa() == EnumDifficulty.HARD) ? 576.0f : 1024.0f;
        final float distThreshold = 256.0f;
        if ((entity instanceof EntityTAEldritchGuardian && !((EntityTAEldritchGuardian)entity).isTransparent()) || (entity instanceof EntityTAEldritchWarden && !((EntityTAEldritchWarden)entity).isTransparent())) {
            alpha = 1.0f;
        }
        else {
            final double dist = entity.func_70068_e(e);
            if (dist < 256.0) {
                alpha = 0.6f;
            }
            else {
                alpha = (float)(1.0 - Math.min(maxDist - distThreshold, dist - distThreshold) / (maxDist - distThreshold)) * 0.6f;
            }
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        double ry = y;
        if (entity instanceof EntityEldritchWarden) {
            ry -= entity.field_70131_O * (((EntityEldritchWarden)entity).getSpawnTimer() / 150.0);
        }
        super.func_76986_a(entity, x, ry, z, entityYaw, partialTicks);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glAlphaFunc(516, 0.1f);
        GlStateManager.func_179092_a(516, 0.1f);
        GL11.glBlendFunc(770, 771);
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GL11.glDisable(3042);
        GlStateManager.func_179084_k();
    }
    
    @Nullable
    protected ResourceLocation getEntityTexture(final EntityLiving entity) {
        return (entity instanceof EntityEldritchWarden) ? RenderTAEldritchGuardian.WARDEN : RenderTAEldritchGuardian.GUARDIAN;
    }
    
    static {
        GUARDIAN = new ResourceLocation("thaumcraft", "textures/entity/eldritch_guardian.png");
        WARDEN = new ResourceLocation("thaumcraft", "textures/entity/eldritch_warden.png");
    }
}
