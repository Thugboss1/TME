// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.RenderManager;
import com.brandon3055.draconicevolution.client.model.ModelChaosGuardian;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderChaosGuardian extends RenderLiving<EntityChaosGuardian>
{
    protected ModelChaosGuardian modelDragon;
    
    public RenderChaosGuardian(final RenderManager manager) {
        super(manager, (ModelBase)new ModelChaosGuardian(0.0f), 0.5f);
        this.modelDragon = (ModelChaosGuardian)this.field_77045_g;
        this.func_177094_a((LayerRenderer)new LayerChaosGuardianEyes(this));
        this.func_177094_a((LayerRenderer)new LayerCHaosGuardianDeath());
    }
    
    protected void applyRotations(final EntityChaosGuardian entityLiving, final float p_77043_2_, final float p_77043_3_, final float partialTicks) {
        final float f3 = (float)entityLiving.getMovementOffsets(7, partialTicks)[0];
        final float f4 = (float)(entityLiving.getMovementOffsets(5, partialTicks)[1] - entityLiving.getMovementOffsets(10, partialTicks)[1]);
        GL11.glRotatef(-f3, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(f4 * 10.0f, 1.0f, 0.0f, 0.0f);
        GL11.glTranslatef(0.0f, 0.0f, 1.0f);
        if (entityLiving.field_70725_aQ > 0) {
            float f5 = (entityLiving.field_70725_aQ + partialTicks - 1.0f) / 20.0f * 1.6f;
            f5 = MathHelper.func_76129_c(f5);
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            GL11.glRotatef(f5 * this.func_77037_a((EntityLivingBase)entityLiving), 0.0f, 0.0f, 1.0f);
        }
    }
    
    protected void renderModel(final EntityChaosGuardian chaosGuardian, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor) {
        if (chaosGuardian.deathTicks > 0) {
            final float f6 = chaosGuardian.deathTicks / 200.0f;
            GL11.glDepthFunc(515);
            GL11.glEnable(3008);
            GL11.glAlphaFunc(516, f6);
            this.func_110776_a(ResourceHelperDE.getResourceRAW("textures/entity/enderdragon/dragon_exploding.png"));
            this.field_77045_g.func_78088_a((Entity)chaosGuardian, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
            GL11.glAlphaFunc(516, 0.1f);
            GL11.glDepthFunc(514);
        }
        this.func_180548_c((Entity)chaosGuardian);
        this.field_77045_g.func_78088_a((Entity)chaosGuardian, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
        if (chaosGuardian.field_70737_aN > 0) {
            GL11.glDepthFunc(514);
            GL11.glDisable(3553);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glColor4f(1.0f, 0.0f, 0.0f, 0.5f);
            this.field_77045_g.func_78088_a((Entity)chaosGuardian, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDepthFunc(515);
        }
    }
    
    public void doRender(final EntityChaosGuardian chaosGuardian, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        super.func_76986_a((EntityLiving)chaosGuardian, x, y, z, entityYaw, partialTicks);
        final BlockPos pos = chaosGuardian.getCrystalPos();
        if (pos != null) {
            final float innerRotation = (chaosGuardian.healingChaosCrystal != null) ? (chaosGuardian.healingChaosCrystal.innerRotation + partialTicks) : 0.0f;
            float bob = MathHelper.func_76126_a(innerRotation * 0.2f) / 2.0f + 0.5f;
            bob = (bob * bob + bob) * 0.2f;
            final float renderX = (float)(pos.func_177958_n() + 0.5 - chaosGuardian.field_70165_t - (chaosGuardian.field_70169_q - chaosGuardian.field_70165_t) * (1.0f - partialTicks));
            final float renderY = (float)(bob + (double)pos.func_177956_o() - 1.0 - chaosGuardian.field_70163_u - (chaosGuardian.field_70167_r - chaosGuardian.field_70163_u) * (1.0f - partialTicks));
            final float renderZ = (float)(pos.func_177952_p() + 0.5 - chaosGuardian.field_70161_v - (chaosGuardian.field_70166_s - chaosGuardian.field_70161_v) * (1.0f - partialTicks));
            final float f7 = MathHelper.func_76129_c(renderX * renderX + renderZ * renderZ);
            final float f8 = MathHelper.func_76129_c(renderX * renderX + renderY * renderY + renderZ * renderZ);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)x, (float)y + 2.0f, (float)z);
            GL11.glRotatef((float)(-Math.atan2(renderZ, renderX)) * 180.0f / 3.1415927f - 90.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)(-Math.atan2(f7, renderY)) * 180.0f / 3.1415927f - 90.0f, 1.0f, 0.0f, 0.0f);
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
            RenderHelper.func_74518_a();
            GL11.glDisable(2884);
            this.func_110776_a(ResourceHelperDE.getResourceRAW("textures/entity/endercrystal/endercrystal_beam.png"));
            GL11.glShadeModel(7425);
            final float f9 = 0.0f - (chaosGuardian.field_70173_aa + partialTicks) * 0.01f;
            final float f10 = MathHelper.func_76129_c(renderX * renderX + renderY * renderY + renderZ * renderZ) / 32.0f - (chaosGuardian.field_70173_aa + partialTicks) * 0.01f;
            buffer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
            final byte b0 = 8;
            for (int i = 0; i <= b0; ++i) {
                final float f11 = MathHelper.func_76126_a(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f12 = MathHelper.func_76134_b(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f13 = i % b0 * 1.0f / b0;
                buffer.func_181662_b((double)(f11 * 0.2f), (double)(f12 * 0.2f), 0.0).func_187315_a((double)f13, (double)f10).func_181666_a(0.0f, 0.0f, 0.0f, 1.0f).func_181675_d();
                buffer.func_181662_b((double)f11, (double)f12, (double)f8).func_187315_a((double)f13, (double)f9).func_181666_a(1.0f, 0.0f, 0.0f, 1.0f).func_181675_d();
            }
            tessellator.func_78381_a();
            GL11.glEnable(2884);
            GL11.glShadeModel(7424);
            RenderHelper.func_74519_b();
            GL11.glPopMatrix();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityChaosGuardian entity) {
        return ResourceHelperDE.getResource("textures/entity/chaos_guardian.png");
    }
    
    public static class LayerChaosGuardianEyes implements LayerRenderer<EntityChaosGuardian>
    {
        private static final ResourceLocation TEXTURE;
        private final RenderChaosGuardian dragonRenderer;
        
        public LayerChaosGuardianEyes(final RenderChaosGuardian dragonRendererIn) {
            this.dragonRenderer = dragonRendererIn;
        }
        
        public void doRenderLayer(final EntityChaosGuardian entitylivingbaseIn, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
            this.dragonRenderer.func_110776_a(LayerChaosGuardianEyes.TEXTURE);
            GlStateManager.func_179147_l();
            GlStateManager.func_179118_c();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ONE);
            GlStateManager.func_179140_f();
            GlStateManager.func_179143_c(514);
            final int i = 61680;
            final int j = i % 65536;
            final int k = i / 65536;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)j, (float)k);
            GlStateManager.func_179145_e();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            this.dragonRenderer.func_177087_b().func_78088_a((Entity)entitylivingbaseIn, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            this.dragonRenderer.func_177105_a((EntityLiving)entitylivingbaseIn);
            GlStateManager.func_179084_k();
            GlStateManager.func_179141_d();
            GlStateManager.func_179143_c(515);
        }
        
        public boolean func_177142_b() {
            return false;
        }
        
        static {
            TEXTURE = new ResourceLocation("textures/entity/enderdragon/dragon_eyes.png");
        }
    }
}
