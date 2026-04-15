// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import net.minecraft.client.renderer.BufferBuilder;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.handlers.ContributorHandler;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.draconicevolution.client.model.ModelContributorWings;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

@SideOnly(Side.CLIENT)
public class LayerContributorPerkRenderer implements LayerRenderer<AbstractClientPlayer>
{
    private final RenderPlayer renderPlayer;
    private ModelContributorWings modelWings;
    protected static final ResourceLocation ENCHANTED_ITEM_GLINT_RES;
    
    public LayerContributorPerkRenderer(final RenderPlayer renderPlayerIn) {
        this.modelWings = new ModelContributorWings();
        this.renderPlayer = renderPlayerIn;
    }
    
    public void doRenderLayer(final AbstractClientPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (!ContributorHandler.isPlayerContributor((EntityPlayer)player)) {
            return;
        }
        final ContributorHandler.Contributor contributor = ContributorHandler.contributors.get(player.func_70005_c_());
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (contributor.hasWings && contributor.contributorWingsEnabled) {
            GlStateManager.func_179084_k();
            ResourceHelperDE.bindTexture("textures/models/contributor_wings.png");
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.0f, 0.125f);
            this.modelWings.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, (Entity)player);
            this.modelWings.func_78088_a((Entity)player, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
            renderEnchantedGlint((RenderLivingBase<?>)this.renderPlayer, (EntityLivingBase)player, this.modelWings, limbSwing, limbSwingAmount, partialTicks, ageInTicks, netHeadYaw, headPitch, scale);
            GlStateManager.func_179121_F();
        }
        if (contributor.isPatreonSupporter && contributor.patreonBadgeEnabled) {
            this.renderBadge(player);
        }
        if (contributor.isLolnetContributor && contributor.lolnetBadgeEnabled) {
            this.renderLolnetBadge(player, contributor.isPatreonSupporter && contributor.patreonBadgeEnabled);
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void renderEnchantedGlint(final RenderLivingBase<?> livingBase, final EntityLivingBase entity, final ModelBase model, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        final float f = entity.field_70173_aa + partialTicks;
        livingBase.func_110776_a(LayerContributorPerkRenderer.ENCHANTED_ITEM_GLINT_RES);
        GlStateManager.func_179147_l();
        GlStateManager.func_179143_c(514);
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179131_c(0.5f, 0.5f, 0.5f, 1.0f);
        for (int i = 0; i < 2; ++i) {
            GlStateManager.func_179140_f();
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_COLOR, GlStateManager.DestFactor.ONE);
            final float f2 = 0.76f;
            GlStateManager.func_179131_c(0.9f * f2, 0.8f * f2, 0.1f * f2, 1.0f);
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179096_D();
            GlStateManager.func_179152_a(0.23333333f, 0.23333333f, 0.23333333f);
            GlStateManager.func_179114_b(30.0f - i * 60.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179109_b(0.0f, f * (0.003f + i * 0.003f) * -20.0f, 0.0f);
            GlStateManager.func_179128_n(5888);
            model.func_78088_a((Entity)entity, 0.0f, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale);
        }
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179096_D();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179145_e();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179084_k();
    }
    
    public boolean func_177142_b() {
        return false;
    }
    
    public void renderBadge(final AbstractClientPlayer player) {
        ResourceHelperDE.bindTexture("textures/special/patreon_badge.png");
        final Tessellator tess = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        if (player.func_70093_af()) {
            GlStateManager.func_179114_b(29.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179137_b(0.0, 0.15, -0.1);
        }
        final double x = 0.01;
        final double y = 0.04;
        final double z = -0.13 - (player.func_175148_a(EnumPlayerModelParts.JACKET) ? 0.02 : 0.0);
        final double xSize = 0.22;
        final double ySize = 0.22;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179092_a(516, 0.003921569f);
        final BufferBuilder buffer = tess.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y + ySize, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y + ySize, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179092_a(516, 0.1f);
        GlStateManager.func_179143_c(514);
        GlStateManager.func_179140_f();
        this.renderPlayer.func_110776_a(LayerContributorPerkRenderer.ENCHANTED_ITEM_GLINT_RES);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(768, 1);
        final float f11 = 0.76f;
        GlStateManager.func_179131_c(0.9f * f11, 0.8f * f11, 0.1f * f11, 1.0f);
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179094_E();
        final float f12 = 0.125f;
        GlStateManager.func_179152_a(f12, f12, f12);
        float f13 = Minecraft.func_71386_F() % 3000L / 3000.0f * 8.0f;
        GlStateManager.func_179109_b(f13, 0.0f, 0.0f);
        GL11.glRotatef(-50.0f, 0.0f, 0.0f, 1.0f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y + ySize, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y + ySize, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glScalef(f12, f12, f12);
        f13 = Minecraft.func_71386_F() % 4873L / 4873.0f * 8.0f;
        GL11.glTranslatef(-f13, 0.0f, 0.0f);
        GL11.glRotatef(10.0f, 0.0f, 0.0f, 1.0f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y + ySize, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y + ySize, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179121_F();
    }
    
    public void renderLolnetBadge(final AbstractClientPlayer player, final boolean offset) {
        ResourceHelperDE.bindTexture("textures/special/lolnet_badge.png");
        final Tessellator tess = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        if (player.func_70093_af()) {
            GlStateManager.func_179114_b(29.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179137_b(0.0, 0.15, -0.1);
        }
        final double x = 0.01;
        final double y = 0.04 + (offset ? 0.25 : 0.0);
        final double z = -0.13 - (player.func_175148_a(EnumPlayerModelParts.JACKET) ? 0.02 : 0.0);
        final double xSize = 0.22;
        final double ySize = 0.22;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179092_a(516, 0.003921569f);
        final BufferBuilder buffer = tess.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y + ySize, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y + ySize, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179143_c(514);
        GlStateManager.func_179140_f();
        this.renderPlayer.func_110776_a(LayerContributorPerkRenderer.ENCHANTED_ITEM_GLINT_RES);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(768, 1);
        final float f11 = 0.76f;
        GlStateManager.func_179131_c(0.9f * f11, 0.8f * f11, 0.1f * f11, 1.0f);
        GlStateManager.func_179128_n(5890);
        GlStateManager.func_179094_E();
        final float f12 = 0.125f;
        GlStateManager.func_179152_a(f12, f12, f12);
        float f13 = (Minecraft.func_71386_F() + 4352L) % 3000L / 3000.0f * 8.0f;
        GlStateManager.func_179109_b(f13, 0.0f, 0.0f);
        GL11.glRotatef(-50.0f, 0.0f, 0.0f, 1.0f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y + ySize, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y + ySize, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glScalef(f12, f12, f12);
        f13 = Minecraft.func_71386_F() % 4873L / 4873.0f * 8.0f;
        GL11.glTranslatef(-f13, 0.0f, 0.0f);
        GL11.glRotatef(10.0f, 0.0f, 0.0f, 1.0f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(x, y, z).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(x, y + ySize, z).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y + ySize, z).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(x + xSize, y, z).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179121_F();
        GlStateManager.func_179128_n(5888);
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179143_c(515);
        GlStateManager.func_179121_F();
    }
    
    static {
        ENCHANTED_ITEM_GLINT_RES = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    }
}
