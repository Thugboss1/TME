// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import java.util.HashMap;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.utils.QuadHelper;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import java.util.Iterator;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import java.util.List;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.image.BufferedImage;
import com.zeitheron.hammercore.HammerCore;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureUtil;
import com.zeitheron.hammercore.lib.zlib.io.IOUtils;
import java.io.InputStream;
import com.zeitheron.hammercore.client.utils.texture.TexLocUploader;
import com.zeitheron.hammercore.lib.zlib.utils.MD5;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class UtilsFX
{
    private static final ResourceLocation PARTICLE_TEXTURES;
    private static Map<String, ResourceLocation> textures;
    
    public static boolean bindTextureURL(final String url) {
        final String withoutHTTP = url.substring(url.indexOf("://") + 3);
        final String protocol = url.substring(0, url.indexOf("://"));
        final ResourceLocation loca = new ResourceLocation("hammercore", protocol + "/" + MD5.encrypt(withoutHTTP));
        if (!TexLocUploader.cleanup.contains(loca)) {
            final String lpa = loca.toString();
            new Thread(() -> {
                try {
                    final InputStream input = IOUtils.getInput(url).get1();
                    try {
                        final BufferedImage bufferedimage = TextureUtil.func_177053_a(input);
                        Minecraft.func_71410_x().func_152343_a(() -> TexLocUploader.upload(loca, bufferedimage));
                    }
                    catch (final Throwable t) {
                        throw t;
                    }
                    finally {
                        if (input != null) {
                            final Throwable t2;
                            if (t2 != null) {
                                try {
                                    input.close();
                                }
                                catch (final Throwable t3) {
                                    t2.addSuppressed(t3);
                                }
                            }
                            else {
                                input.close();
                            }
                        }
                    }
                }
                catch (final Throwable ioe) {
                    HammerCore.LOG.error("Failed to load texture from url \"" + url + "\"", ioe);
                }
                return;
            }).start();
            TexLocUploader.cleanupAfterLogoff(loca, () -> {
                final ResourceLocation resourceLocation = UtilsFX.textures.remove(lpa);
                return;
            });
            UtilsFX.textures.put(lpa, loca);
        }
        final boolean b = Minecraft.func_71410_x().func_110434_K().field_110585_a.containsKey(loca);
        if (b) {
            bindTexture(loca);
        }
        return b;
    }
    
    public static void bindTexture(final String tex) {
        if (tex.startsWith("http")) {
            bindTextureURL(tex);
        }
        else {
            bindTexture("hammercore", tex);
        }
    }
    
    public static void bindTexture(final ResourceLocation loca) {
        bindTexture(loca.func_110624_b(), loca.func_110623_a());
    }
    
    public static void bindTexture(final String dom, final String tex) {
        if (UtilsFX.textures.containsKey(dom + ":" + tex)) {
            Minecraft.func_71410_x().func_110434_K().func_110577_a((ResourceLocation)UtilsFX.textures.get(dom + ":" + tex));
            return;
        }
        final ResourceLocation value = new ResourceLocation(dom, tex);
        UtilsFX.textures.put(dom + ":" + tex, value);
        Minecraft.func_71410_x().func_110434_K().func_110577_a(value);
    }
    
    public static void drawTexturedQuadFull(final int par1, final int par2, final double zLevel) {
        final Tessellator var9 = Tessellator.func_178181_a();
        final BufferBuilder b = var9.func_178180_c();
        b.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        b.func_181662_b((double)(par1 + 0), (double)(par2 + 16), zLevel).func_187315_a(0.0, 1.0).func_181675_d();
        b.func_181662_b((double)(par1 + 16), (double)(par2 + 16), zLevel).func_187315_a(1.0, 1.0).func_181675_d();
        b.func_181662_b((double)(par1 + 16), (double)(par2 + 0), zLevel).func_187315_a(1.0, 0.0).func_181675_d();
        b.func_181662_b((double)(par1 + 0), (double)(par2 + 0), zLevel).func_187315_a(0.0, 0.0).func_181675_d();
        var9.func_78381_a();
    }
    
    public static void drawCustomTooltip(final GuiScreen gui, final RenderItem itemRenderer, final FontRenderer fr, final List<String> var4, final int par2, final int par3, final int subTipColor) {
        GL11.glDisable(32826);
        GL11.glDisable(2929);
        GlStateManager.func_179147_l();
        if (!var4.isEmpty()) {
            int var5 = 0;
            for (final String var6 : var4) {
                var5 = Math.max(var5, fr.func_78256_a(var6));
            }
            final int var7 = par2 + 12;
            int var8 = par3 - 12;
            int var9 = 8;
            if (var4.size() > 1) {
                var9 += 2 + (var4.size() - 1) * 10;
            }
            itemRenderer.field_77023_b = 300.0f;
            final int var10 = -267386864;
            RenderUtil.drawGradientRect(var7 - 3, var8 - 4, var5 + 3, 1.0, var10, var10);
            RenderUtil.drawGradientRect(var7 - 3, var8 + var9 + 3, var5 + 3, 1.0, var10, var10);
            RenderUtil.drawGradientRect(var7 - 3, var8 - 3, var5 + 3, var9 + 6, var10, var10);
            RenderUtil.drawGradientRect(var7 - 4, var8 - 3, 1.0, var9 + 6, var10, var10);
            RenderUtil.drawGradientRect(var7 + var5, var8 - 3, 1.0, var9 + 6, var10, var10);
            final int var11 = 1347420415;
            final int var12 = (var11 & 0xFEFEFE) >> 1 | (var11 & 0xFF000000);
            RenderUtil.drawGradientRect(var7 - 3, var8 - 2, 1.0, var9 + 5, var11, var12);
            RenderUtil.drawGradientRect(var7 + var5 - 1, var8 - 3 + 1, 1.0, var9 + 5, var11, var12);
            RenderUtil.drawGradientRect(var7 - 3, var8 - 3, var5 + 3, 1.0, var11, var11);
            RenderUtil.drawGradientRect(var7 - 2, var8 + var9 + 2, var5 + 1, 1.0, var12, var12);
            for (int var13 = 0; var13 < var4.size(); ++var13) {
                String var14 = var4.get(var13);
                var14 = ((var13 == 0) ? ("§" + Integer.toHexString(subTipColor) + var14) : ("§7" + var14));
                fr.func_175063_a(var14, (float)var7, (float)var8, -1);
                if (var13 == 0) {
                    var8 += 2;
                }
                var8 += 10;
            }
        }
        itemRenderer.field_77023_b = 0.0f;
        GL11.glEnable(2929);
        GlStateManager.func_179147_l();
    }
    
    public static ResourceLocation getMCParticleTexture() {
        return UtilsFX.PARTICLE_TEXTURES;
    }
    
    public static void drawBeam(final Vec3d S, final Vec3d E, final Vec3d P, final float width, final int bright) {
        drawBeam(S, E, P, width, bright, 1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public static void drawBeam(final Vec3d S, final Vec3d E, final Vec3d P, final float width, final int bright, final float r, final float g, final float b, final float a) {
        final Vec3d PS = Sub(S, P);
        final Vec3d SE = Sub(E, S);
        Vec3d normal = Cross(PS, SE);
        normal = normal.func_72432_b();
        final Vec3d half = Mul(normal, width);
        final Vec3d p1 = Add(S, half);
        final Vec3d p2 = Sub(S, half);
        final Vec3d p3 = Add(E, half);
        final Vec3d p4 = Sub(E, half);
        drawQuad(Tessellator.func_178181_a().func_178180_c(), p1, p3, p4, p2, bright, r, g, b, a);
    }
    
    public static void drawQuad(final BufferBuilder buf, final Vec3d p1, final Vec3d p2, final Vec3d p3, final Vec3d p4, final int bright, final float r, final float g, final float b, final float a) {
        final int j = bright >> 16 & 0xFFFF;
        final int k = bright & 0xFFFF;
        buf.func_181662_b(p1.field_72450_a, p1.field_72448_b, p1.field_72449_c).func_187315_a(0.0, 0.0).func_187314_a(j, k).func_181666_a(r, g, b, a).func_181675_d();
        buf.func_181662_b(p2.field_72450_a, p2.field_72448_b, p2.field_72449_c).func_187315_a(1.0, 0.0).func_187314_a(j, k).func_181666_a(r, g, b, a).func_181675_d();
        buf.func_181662_b(p3.field_72450_a, p3.field_72448_b, p3.field_72449_c).func_187315_a(1.0, 1.0).func_187314_a(j, k).func_181666_a(r, g, b, a).func_181675_d();
        buf.func_181662_b(p4.field_72450_a, p4.field_72448_b, p4.field_72449_c).func_187315_a(0.0, 1.0).func_187314_a(j, k).func_181666_a(r, g, b, a).func_181675_d();
    }
    
    private static Vec3d Cross(final Vec3d a, final Vec3d b) {
        final double xCoord = a.field_72448_b * b.field_72449_c - a.field_72449_c * b.field_72448_b;
        final double yCoord = a.field_72449_c * b.field_72450_a - a.field_72450_a * b.field_72449_c;
        final double zCoord = a.field_72450_a * b.field_72448_b - a.field_72448_b * b.field_72450_a;
        return new Vec3d(xCoord, yCoord, zCoord);
    }
    
    public static Vec3d Sub(final Vec3d a, final Vec3d b) {
        return new Vec3d(a.field_72450_a - b.field_72450_a, a.field_72448_b - b.field_72448_b, a.field_72449_c - b.field_72449_c);
    }
    
    private static Vec3d Add(final Vec3d a, final Vec3d b) {
        return new Vec3d(a.field_72450_a + b.field_72450_a, a.field_72448_b + b.field_72448_b, a.field_72449_c + b.field_72449_c);
    }
    
    private static Vec3d Mul(final Vec3d a, final float f) {
        return new Vec3d(a.field_72450_a * f, a.field_72448_b * f, a.field_72449_c * f);
    }
    
    public static void renderFacingStrip(final double px, final double py, final double pz, final float angle, final float scale, final float alpha, final int frames, final int strip, final int frame, final float partialTicks, final int color) {
        if (Minecraft.func_71410_x().func_175606_aa() instanceof EntityPlayer) {
            final Tessellator tessellator = Tessellator.func_178181_a();
            final float arX = ActiveRenderInfo.func_178808_b();
            final float arZ = ActiveRenderInfo.func_178803_d();
            final float arYZ = ActiveRenderInfo.func_178805_e();
            final float arXY = ActiveRenderInfo.func_178807_f();
            final float arXZ = ActiveRenderInfo.func_178809_c();
            final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().func_175606_aa();
            final double iPX = player.field_70169_q + (player.field_70165_t - player.field_70169_q) * partialTicks;
            final double iPY = player.field_70167_r + (player.field_70163_u - player.field_70167_r) * partialTicks;
            final double iPZ = player.field_70166_s + (player.field_70161_v - player.field_70166_s) * partialTicks;
            final BufferBuilder buf = tessellator.func_178180_c();
            buf.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            final Vector3 v1 = new Vector3(-arX * scale - arYZ * scale, -arXZ * scale, -arZ * scale - arXY * scale);
            final Vector3 v2 = new Vector3(-arX * scale + arYZ * scale, arXZ * scale, -arZ * scale + arXY * scale);
            final Vector3 v3 = new Vector3(arX * scale + arYZ * scale, arXZ * scale, arZ * scale + arXY * scale);
            final Vector3 v4 = new Vector3(arX * scale - arYZ * scale, -arXZ * scale, arZ * scale - arXY * scale);
            if (angle != 0.0f) {
                final Vector3 f2 = new Vector3(iPX, iPY, iPZ);
                final Vector3 f3 = new Vector3(px, py, pz);
                final Vector3 f4 = f2.subtract(f3).normalize();
                QuadHelper.setAxis(f4, angle).rotate(v1);
                QuadHelper.setAxis(f4, angle).rotate(v2);
                QuadHelper.setAxis(f4, angle).rotate(v3);
                QuadHelper.setAxis(f4, angle).rotate(v4);
            }
            final float f5 = frame / (float)frames;
            final float f6 = (frame + 1) / (float)frames;
            final float f7 = strip / (float)frames;
            final float f8 = (strip + 1.0f) / frames;
            buf.func_181662_b(px + v1.x, py + v1.y, pz + v1.z).func_187315_a((double)f6, (double)f8).func_181666_a(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color), alpha).func_181675_d();
            buf.func_181662_b(px + v2.x, py + v2.y, pz + v2.z).func_187315_a((double)f6, (double)f7).func_181666_a(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color), alpha).func_181675_d();
            buf.func_181662_b(px + v3.x, py + v3.y, pz + v3.z).func_187315_a((double)f5, (double)f7).func_181666_a(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color), alpha).func_181675_d();
            buf.func_181662_b(px + v4.x, py + v4.y, pz + v4.z).func_187315_a((double)f5, (double)f8).func_181666_a(ColorHelper.getRed(color), ColorHelper.getGreen(color), ColorHelper.getBlue(color), alpha).func_181675_d();
            tessellator.func_78381_a();
        }
    }
    
    static {
        PARTICLE_TEXTURES = new ResourceLocation("textures/particle/particles.png");
        UtilsFX.textures = new HashMap<String, ResourceLocation>();
    }
}
