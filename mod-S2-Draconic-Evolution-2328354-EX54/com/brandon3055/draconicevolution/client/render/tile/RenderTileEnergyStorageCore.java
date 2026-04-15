// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import com.brandon3055.brandonscore.lib.Vec3I;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import com.brandon3055.brandonscore.lib.datamanager.ManagedVec3I;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import com.brandon3055.brandonscore.utils.ModelUtils;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.machines.EnergyStorageCore;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.MinecraftForgeClient;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyStorageCore;
import com.brandon3055.brandonscore.client.render.TESRBase;

public class RenderTileEnergyStorageCore extends TESRBase<TileEnergyStorageCore>
{
    private static final double[] SCALES;
    
    public void render(final TileEnergyStorageCore te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te.buildGuide.value && MinecraftForgeClient.getRenderPass() == 0) {
            GlStateManager.func_179144_i(Minecraft.func_71410_x().func_147117_R().func_110552_b());
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            te.coreStructure.renderTier(te.tier.value);
            GlStateManager.func_179121_F();
        }
        if (!te.active.value) {
            return;
        }
        final float rotation = (ClientEventHandler.elapsedTicks + partialTicks) / 2.0f;
        final float brightness = (float)Math.abs(Math.sin(ClientEventHandler.elapsedTicks / 100.0f) * 100.0);
        final double scale = RenderTileEnergyStorageCore.SCALES[te.tier.value - 1];
        final double colour = 1.0 - te.getExtendedStorage() / (double)te.getExtendedCapacity();
        float red = 1.0f;
        float green = (float)colour * 0.3f;
        float blue = (float)colour * 0.7f;
        if (te.tier.value == 8) {
            red = 1.0f;
            green = 0.28f;
            blue = 0.05f;
        }
        GlStateManager.func_179144_i(Minecraft.func_71410_x().func_147117_R().func_110552_b());
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        if (MinecraftForgeClient.getRenderPass() == 0) {
            GlStateManager.func_179089_o();
            GlStateManager.func_179084_k();
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179094_E();
            this.translateScaleTranslate(0.5, scale, scale, scale);
            this.setLighting(80.0f + brightness);
            this.translateRotateTranslate(0.5, rotation, 0.0f, 1.0f, 0.5f);
            final List<BakedQuad> innerQuads = ModelUtils.getModelQuads(DEFeatures.energyStorageCore.func_176223_P().func_177226_a((IProperty)EnergyStorageCore.RENDER_TYPE, (Comparable)1));
            ModelUtils.renderQuadsRGB((List)innerQuads, red, green, blue);
            GlStateManager.func_179121_F();
            this.setLighting(200.0f);
            this.renderStabilizers(te, false, partialTicks);
        }
        else {
            GlStateManager.func_179147_l();
            GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
            this.setLighting(200.0f);
            this.renderStabilizers(te, true, partialTicks);
            this.translateScaleTranslate(0.5, scale, scale, scale);
            this.translateRotateTranslate(0.5, rotation * 0.5f, 0.0f, -1.0f, -0.5f);
            final List<BakedQuad> outerQuads = ModelUtils.getModelQuads(DEFeatures.energyStorageCore.func_176223_P().func_177226_a((IProperty)EnergyStorageCore.RENDER_TYPE, (Comparable)2));
            if (te.tier.value == 8) {
                ModelUtils.renderQuadsRGB((List)outerQuads, 0.95f, 0.45f, 0.0f);
            }
            else {
                ModelUtils.renderQuadsRGB((List)outerQuads, 0.2f, 1.0f, 1.0f);
            }
        }
        GlStateManager.func_179098_w();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179084_k();
        this.resetLighting();
        GlStateManager.func_179121_F();
    }
    
    private void renderStabilizers(final TileEnergyStorageCore te, final boolean renderStage, final float partialTick) {
        if (!te.stabilizersOK.value) {
            return;
        }
        for (final ManagedVec3I vec3I : te.stabOffsets) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(-vec3I.vec.x + 0.5, -vec3I.vec.y + 0.5, -vec3I.vec.z + 0.5);
            final EnumFacing facing = EnumFacing.func_176737_a((float)vec3I.vec.x, (float)vec3I.vec.y, (float)vec3I.vec.z);
            if (facing.func_176740_k() == EnumFacing.Axis.X || facing.func_176740_k() == EnumFacing.Axis.Y) {
                GlStateManager.func_179114_b(-90.0f, (float)(-facing.func_96559_d()), (float)facing.func_82601_c(), 0.0f);
            }
            else if (facing == EnumFacing.SOUTH) {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            }
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            this.renderStabilizerBeam(te, vec3I.vec, renderStage, partialTick);
            if (te.tier.value >= 5) {
                GlStateManager.func_179152_a(1.2f, 0.5f, 1.2f);
            }
            else {
                GlStateManager.func_179139_a(0.45, 0.45, 0.45);
            }
            this.renderStabilizer(renderStage, partialTick);
            GlStateManager.func_179121_F();
        }
    }
    
    private void renderStabilizer(final boolean renderStage, final float partialTick) {
        final IBakedModel bakedModel = ModelUtils.loadBakedModel(ResourceHelperDE.getResource("block/obj_models/stabilizer_sphere.obj"));
        final List<BakedQuad> listQuads = bakedModel.func_188616_a(DEFeatures.energyStorageCore.func_176223_P(), (EnumFacing)null, 0L);
        GlStateManager.func_179144_i(Minecraft.func_71410_x().func_147117_R().func_110552_b());
        if (!renderStage) {
            GlStateManager.func_179152_a(0.9f, 0.9f, 0.9f);
            GlStateManager.func_179114_b(ClientEventHandler.elapsedTicks + partialTick, 0.0f, -1.0f, 0.0f);
            ModelUtils.renderQuadsARGB((List)listQuads, -16711681);
        }
        else {
            GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + partialTick) * 0.5f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(1.1f, 1.1f, 1.1f);
            ModelUtils.renderQuadsARGB((List)listQuads, 1342242815);
        }
    }
    
    private void renderStabilizerBeam(final TileEnergyStorageCore te, final Vec3I vec, final boolean renderStage, final float partialTick) {
        ResourceHelperDE.bindTexture("textures/models/stabilizer_beam.png");
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexBuffer = tessellator.func_178180_c();
        GL11.glPushMatrix();
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        final double beamLength = Math.abs(vec.x + vec.y + vec.z) - 0.5;
        final float time = ClientEventHandler.elapsedTicks + partialTick;
        double rotation = time * 0.025 * -1.5;
        final float beamMotion = -time * 0.2f - MathHelper.func_76141_d(-time * 0.1f);
        if (!renderStage) {
            final double scale = 0.2;
            double d7 = 0.5 + Math.cos(rotation + 2.356194490192345) * scale;
            double d8 = 0.5 + Math.sin(rotation + 2.356194490192345) * scale;
            double d9 = 0.5 + Math.cos(rotation + 0.7853981633974483) * scale;
            double d10 = 0.5 + Math.sin(rotation + 0.7853981633974483) * scale;
            double d11 = 0.5 + Math.cos(rotation + 3.9269908169872414) * scale;
            double d12 = 0.5 + Math.sin(rotation + 3.9269908169872414) * scale;
            double d13 = 0.5 + Math.cos(rotation + 5.497787143782138) * scale;
            double d14 = 0.5 + Math.sin(rotation + 5.497787143782138) * scale;
            final double texXMin = 0.0;
            final double texXMax = 1.0;
            double d15 = -1.0f + beamMotion;
            double texHeight = beamLength * (0.5 / scale) + d15;
            if (te.tier.value >= 5) {
                GlStateManager.func_179139_a(3.5, 1.0, 3.5);
            }
            GlStateManager.func_179137_b(-0.5, 0.0, -0.5);
            vertexBuffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            vertexBuffer.func_181662_b(d7, beamLength, d8).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d7, 0.0, d8).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d9, 0.0, d10).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d9, beamLength, d10).func_187315_a(texXMin, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d13, beamLength, d14).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d13, 0.0, d14).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d11, 0.0, d12).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d11, beamLength, d12).func_187315_a(texXMin, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d9, beamLength, d10).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d9, 0.0, d10).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d13, 0.0, d14).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d13, beamLength, d14).func_187315_a(texXMin, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d11, beamLength, d12).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d11, 0.0, d12).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d7, 0.0, d8).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d7, beamLength, d8).func_187315_a(texXMin, texHeight).func_181675_d();
            rotation += 0.7699999809265137;
            d7 = 0.5 + Math.cos(rotation + 2.356194490192345) * scale;
            d8 = 0.5 + Math.sin(rotation + 2.356194490192345) * scale;
            d9 = 0.5 + Math.cos(rotation + 0.7853981633974483) * scale;
            d10 = 0.5 + Math.sin(rotation + 0.7853981633974483) * scale;
            d11 = 0.5 + Math.cos(rotation + 3.9269908169872414) * scale;
            d12 = 0.5 + Math.sin(rotation + 3.9269908169872414) * scale;
            d13 = 0.5 + Math.cos(rotation + 5.497787143782138) * scale;
            d14 = 0.5 + Math.sin(rotation + 5.497787143782138) * scale;
            d15 = -1.0f + beamMotion * 1.0f;
            texHeight = beamLength * (0.5 / scale) + d15;
            vertexBuffer.func_181662_b(d7, beamLength, d8).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d7, 0.0, d8).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d9, 0.0, d10).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d9, beamLength, d10).func_187315_a(texXMin, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d13, beamLength, d14).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d13, 0.0, d14).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d11, 0.0, d12).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d11, beamLength, d12).func_187315_a(texXMin, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d9, beamLength, d10).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d9, 0.0, d10).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d13, 0.0, d14).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d13, beamLength, d14).func_187315_a(texXMin, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d11, beamLength, d12).func_187315_a(texXMax, texHeight).func_181675_d();
            vertexBuffer.func_181662_b(d11, 0.0, d12).func_187315_a(texXMax, d15).func_181675_d();
            vertexBuffer.func_181662_b(d7, 0.0, d8).func_187315_a(texXMin, d15).func_181675_d();
            vertexBuffer.func_181662_b(d7, beamLength, d8).func_187315_a(texXMin, texHeight).func_181675_d();
        }
        else {
            GlStateManager.func_179114_b(90.0f, -1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(45.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179137_b(0.0, 0.0, 0.4);
            GlStateManager.func_179132_a(true);
            int sides = 4;
            float enlarge = 0.35f;
            if (te.tier.value >= 5) {
                sides = 12;
                enlarge = 0.5f + (te.tier.value - 5) * 0.1f;
                GlStateManager.func_179114_b((ClientEventHandler.elapsedTicks + partialTick) * 0.6f, 0.0f, 0.0f, -1.0f);
                GlStateManager.func_179139_a(3.5, 3.5, 1.0);
            }
            vertexBuffer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
            for (int i = 0; i <= sides; ++i) {
                final float verX = MathHelper.func_76126_a(i % sides * 3.1415927f * 2.0f / sides) * 1.0f;
                final float verY = MathHelper.func_76134_b(i % sides * 3.1415927f * 2.0f / sides) * 1.0f;
                vertexBuffer.func_181662_b((double)(verX * 0.35f), (double)(verY * 0.35f), 0.0).func_187315_a((double)i, (double)(beamMotion * 2.0f)).func_181669_b(255, 255, 255, 32).func_181675_d();
                vertexBuffer.func_181662_b(verX * (double)enlarge, verY * (double)enlarge, beamLength).func_187315_a((double)i, beamLength + beamMotion * 2.0f).func_181669_b(255, 255, 255, 32).func_181675_d();
            }
            GlStateManager.func_179132_a(false);
        }
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
    }
    
    public boolean isGlobalRenderer(final TileEnergyStorageCore p_188185_1_) {
        return true;
    }
    
    static {
        SCALES = new double[] { 1.1, 1.7, 2.3, 3.6, 5.5, 7.1, 8.6, 10.2 };
    }
}
