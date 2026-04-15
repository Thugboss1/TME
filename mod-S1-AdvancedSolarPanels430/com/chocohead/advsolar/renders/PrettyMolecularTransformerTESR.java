// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.advsolar.renders;

import net.minecraft.client.Minecraft;
import gnu.trove.map.hash.TObjectIntHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import java.awt.Color;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.tileentity.TileEntity;
import java.io.InputStream;
import com.chocohead.advsolar.AdvancedSolarPanels;
import javax.imageio.ImageIO;
import java.io.FileNotFoundException;
import java.util.Arrays;
import net.minecraft.client.resources.IResourceManager;
import java.io.Serializable;
import java.util.List;
import gnu.trove.map.TObjectIntMap;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.chocohead.advsolar.tiles.TileEntityMolecularAssembler;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class PrettyMolecularTransformerTESR extends TileEntitySpecialRenderer<TileEntityMolecularAssembler>
{
    private static final ResourceLocation transfTextloc;
    private static final ResourceLocation plazmaTextloc;
    private static final ResourceLocation particlesTextloc;
    public static final PrettyMolecularTransformerModel model;
    private static final TObjectIntMap<List<Serializable>> textureSizeCache;
    private static final IResourceManager resources;
    public static boolean drawActiveCore;
    public int ticker;
    
    public static int getTextureSize(final String s, final int dv) {
        if (PrettyMolecularTransformerTESR.textureSizeCache.containsKey((Object)Arrays.asList(s, dv))) {
            return PrettyMolecularTransformerTESR.textureSizeCache.get((Object)Arrays.asList(s, dv));
        }
        try {
            final InputStream inputstream = PrettyMolecularTransformerTESR.resources.func_110536_a(new ResourceLocation("advanced_solar_panels", s)).func_110527_b();
            if (inputstream == null) {
                throw new FileNotFoundException("Image not found: " + s);
            }
            final int size = ImageIO.read(inputstream).getWidth() / dv;
            PrettyMolecularTransformerTESR.textureSizeCache.put((Object)Arrays.asList(s, dv), size);
            return size;
        }
        catch (final Exception e) {
            AdvancedSolarPanels.log.error("Error getting size of texture " + s + " (" + dv + ')', (Throwable)e);
            return 16;
        }
    }
    
    public void renderCore(final TileEntity te, final double x, final double y, final double z) {
        ++this.ticker;
        if (this.ticker > 160) {
            this.ticker = 0;
        }
        final int plazmaSize = getTextureSize(PrettyMolecularTransformerTESR.plazmaTextloc.func_110623_a(), 64);
        final int particleSize = getTextureSize(PrettyMolecularTransformerTESR.particlesTextloc.func_110623_a(), 32);
        final float rotationX = ActiveRenderInfo.func_178808_b();
        final float rotationXZ = ActiveRenderInfo.func_178809_c();
        final float rotationZ = ActiveRenderInfo.func_178803_d();
        final float rotationYZ = ActiveRenderInfo.func_178805_e();
        final float rotationXY = ActiveRenderInfo.func_178807_f();
        float scaleCore = 0.35f;
        final float posX = (float)x + 0.5f;
        final float posY = (float)y + 0.5f;
        final float posZ = (float)z + 0.5f;
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        final Color colour = new Color(12648447);
        GL11.glPushMatrix();
        GL11.glDepthMask(false);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 1);
        this.func_147499_a(PrettyMolecularTransformerTESR.plazmaTextloc);
        int phase = this.ticker % 16;
        final float quadPlazmaSize = (float)(plazmaSize * 4);
        float plasmaEdge = plazmaSize - 0.01f;
        float xBottom = (phase % 4 * plazmaSize + 0.0f) / quadPlazmaSize;
        float xTop = (phase % 4 * plazmaSize + plasmaEdge) / quadPlazmaSize;
        float yBottom = (phase / 4 * plazmaSize + 0.0f) / quadPlazmaSize;
        float yTop = (phase / 4 * plazmaSize + plasmaEdge) / quadPlazmaSize;
        buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        GL11.glColor4f(colour.getRed() / 255.0f, colour.getGreen() / 255.0f, colour.getBlue() / 255.0f, 1.0f);
        buffer.func_181662_b((double)(posX - rotationX * scaleCore - rotationYZ * scaleCore), (double)(posY - rotationXZ * scaleCore), (double)(posZ - rotationZ * scaleCore - rotationXY * scaleCore)).func_187315_a((double)xTop, (double)yTop).func_181675_d();
        buffer.func_181662_b((double)(posX - rotationX * scaleCore + rotationYZ * scaleCore), (double)(posY + rotationXZ * scaleCore), (double)(posZ - rotationZ * scaleCore + rotationXY * scaleCore)).func_187315_a((double)xTop, (double)yBottom).func_181675_d();
        buffer.func_181662_b((double)(posX + rotationX * scaleCore + rotationYZ * scaleCore), (double)(posY + rotationXZ * scaleCore), (double)(posZ + rotationZ * scaleCore + rotationXY * scaleCore)).func_187315_a((double)xBottom, (double)yBottom).func_181675_d();
        buffer.func_181662_b((double)(posX + rotationX * scaleCore - rotationYZ * scaleCore), (double)(posY - rotationXZ * scaleCore), (double)(posZ + rotationZ * scaleCore - rotationXY * scaleCore)).func_187315_a((double)xBottom, (double)yTop).func_181675_d();
        tessellator.func_78381_a();
        GL11.glDisable(3042);
        GL11.glDepthMask(true);
        GL11.glPopMatrix();
        GL11.glPushMatrix();
        GL11.glDepthMask(false);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 1);
        this.func_147499_a(PrettyMolecularTransformerTESR.particlesTextloc);
        phase += 24;
        final float octParticleSize = (float)(particleSize * 8);
        plasmaEdge = particleSize - 0.01f;
        xBottom = (phase % 8 * particleSize + 0.0f) / octParticleSize;
        xTop = (phase % 8 * particleSize + plasmaEdge) / octParticleSize;
        yBottom = (phase / 8 * particleSize + 0.0f) / octParticleSize;
        yTop = (phase / 8 * particleSize + plasmaEdge) / octParticleSize;
        scaleCore = 0.4f + MathHelper.func_76126_a(this.ticker / 10.0f) * 0.1f;
        buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        GlStateManager.func_179140_f();
        buffer.func_181662_b((double)(posX - rotationX * scaleCore - rotationYZ * scaleCore), (double)(posY - rotationXZ * scaleCore), (double)(posZ - rotationZ * scaleCore - rotationXY * scaleCore)).func_187315_a((double)xTop, (double)yTop).func_181669_b(255, 255, 255, 255).func_181675_d();
        buffer.func_181662_b((double)(posX - rotationX * scaleCore + rotationYZ * scaleCore), (double)(posY + rotationXZ * scaleCore), (double)(posZ - rotationZ * scaleCore + rotationXY * scaleCore)).func_187315_a((double)xTop, (double)yBottom).func_181669_b(255, 255, 255, 255).func_181675_d();
        buffer.func_181662_b((double)(posX + rotationX * scaleCore + rotationYZ * scaleCore), (double)(posY + rotationXZ * scaleCore), (double)(posZ + rotationZ * scaleCore + rotationXY * scaleCore)).func_187315_a((double)xBottom, (double)yBottom).func_181669_b(255, 255, 255, 255).func_181675_d();
        buffer.func_181662_b((double)(posX + rotationX * scaleCore - rotationYZ * scaleCore), (double)(posY - rotationXZ * scaleCore), (double)(posZ + rotationZ * scaleCore - rotationXY * scaleCore)).func_187315_a((double)xBottom, (double)yTop).func_181669_b(255, 255, 255, 255).func_181675_d();
        GlStateManager.func_179145_e();
        tessellator.func_78381_a();
        GL11.glDisable(3042);
        GL11.glDepthMask(true);
        GL11.glPopMatrix();
    }
    
    protected int getTileLighting(final TileEntity tile, final int lightValue) {
        if (tile == null || !tile.func_145830_o()) {
            int blockLight = EnumSkyBlock.BLOCK.field_77198_c;
            if (blockLight < lightValue) {
                blockLight = lightValue;
            }
            return EnumSkyBlock.SKY.field_77198_c << 20 | blockLight << 4;
        }
        return tile.func_145831_w().func_175626_b(tile.func_174877_v(), lightValue);
    }
    
    public void render(final TileEntityMolecularAssembler tileTransformer, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        if (destroyStage >= 0) {
            this.func_147499_a(PrettyMolecularTransformerTESR.field_178460_a[destroyStage]);
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179094_E();
            GlStateManager.func_179152_a(4.0f, 4.0f, 1.0f);
            GlStateManager.func_179109_b(0.0625f, 0.0625f, 0.0625f);
            GlStateManager.func_179128_n(5888);
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        this.func_147499_a(PrettyMolecularTransformerTESR.transfTextloc);
        PrettyMolecularTransformerTESR.model.func_78088_a(null, 0.0f, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
        if (destroyStage >= 0) {
            GlStateManager.func_179128_n(5890);
            GlStateManager.func_179121_F();
            GlStateManager.func_179128_n(5888);
        }
        GlStateManager.func_179121_F();
        if (tileTransformer != null && PrettyMolecularTransformerTESR.drawActiveCore && tileTransformer.getActive()) {
            GL11.glPushMatrix();
            GlStateManager.func_179123_a();
            this.renderCore((TileEntity)tileTransformer, x, y, z);
            GlStateManager.func_179099_b();
            GL11.glPopMatrix();
        }
    }
    
    static {
        transfTextloc = new ResourceLocation("advanced_solar_panels", "textures/models/textureMolecularTransformer.png");
        plazmaTextloc = new ResourceLocation("advanced_solar_panels", "textures/models/plazma.png");
        particlesTextloc = new ResourceLocation("advanced_solar_panels", "textures/models/particles.png");
        model = new PrettyMolecularTransformerModel();
        textureSizeCache = (TObjectIntMap)new TObjectIntHashMap();
        resources = Minecraft.func_71410_x().func_110442_L();
        PrettyMolecularTransformerTESR.drawActiveCore = false;
    }
}
