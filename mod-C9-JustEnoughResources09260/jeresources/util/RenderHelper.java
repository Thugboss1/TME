// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.world.World;
import java.nio.FloatBuffer;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.BufferUtils;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.util.ResourceLocation;
import jeresources.api.render.IScissorHook;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelChest;
import jeresources.reference.Resources;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import jeresources.compatibility.MobRegistryImpl;
import jeresources.api.render.IMobRenderHook;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import jeresources.api.render.ColourHelper;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;

public class RenderHelper
{
    public static void drawArrow(final double xBegin, final double yBegin, final double xEnd, final double yEnd, final int color) {
        final Minecraft mc = Minecraft.func_71410_x();
        final int scale = new ScaledResolution(mc).func_78325_e();
        GlStateManager.func_179124_c(ColourHelper.getRed(color), ColourHelper.getGreen(color), ColourHelper.getBlue(color));
        GL11.glLineWidth(scale * 1.3f);
        GL11.glBegin(1);
        GL11.glVertex2d(xBegin, yBegin);
        GL11.glVertex2d(xEnd, yEnd);
        GL11.glEnd();
        final double angle = Math.atan2(yEnd - yBegin, xEnd - xBegin) * 180.0 / 3.141592653589793;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(xEnd, yEnd, 0.0);
        GlStateManager.func_179114_b((float)angle, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179139_a((double)scale, (double)scale, 1.0);
        GL11.glBegin(4);
        GL11.glVertex2d(3.0, 0.0);
        GL11.glVertex2d(0.0, -1.5);
        GL11.glVertex2d(0.0, 1.5);
        GL11.glEnd();
        GlStateManager.func_179121_F();
    }
    
    public static void drawLine(final double xBegin, final double yBegin, final double xEnd, final double yEnd, final int color) {
        final Minecraft mc = Minecraft.func_71410_x();
        final int scale = new ScaledResolution(mc).func_78325_e();
        GlStateManager.func_179124_c(ColourHelper.getRed(color), ColourHelper.getGreen(color), ColourHelper.getBlue(color));
        GL11.glLineWidth(scale * 1.3f);
        GL11.glBegin(1);
        GL11.glVertex2d(xBegin, yBegin);
        GL11.glVertex2d(xEnd, yEnd);
        GL11.glEnd();
    }
    
    public static void drawPoint(final double x, final double y, final int color) {
        final Minecraft mc = Minecraft.func_71410_x();
        final int scale = new ScaledResolution(mc).func_78325_e();
        GlStateManager.func_179124_c(ColourHelper.getRed(color), ColourHelper.getGreen(color), ColourHelper.getBlue(color));
        GL11.glPointSize(scale * 1.3f);
        GL11.glBegin(0);
        GL11.glVertex2d(x, y);
        GL11.glEnd();
    }
    
    public static void renderEntity(int x, int y, float scale, float yaw, float pitch, final EntityLivingBase entityLivingBase) {
        if (entityLivingBase.field_70170_p == null) {
            entityLivingBase.field_70170_p = (World)Minecraft.func_71410_x().field_71441_e;
        }
        GlStateManager.func_179142_g();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x, (float)y, 50.0f);
        GlStateManager.func_179152_a(-scale, scale, scale);
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        final float renderYawOffset = entityLivingBase.field_70761_aq;
        final float rotationYaw = entityLivingBase.field_70177_z;
        final float rotationPitch = entityLivingBase.field_70125_A;
        final float prevRotationYawHead = entityLivingBase.field_70758_at;
        final float rotationYawHead = entityLivingBase.field_70759_as;
        net.minecraft.client.renderer.RenderHelper.func_74519_b();
        final IMobRenderHook.RenderInfo renderInfo = MobRegistryImpl.applyRenderHooks(entityLivingBase, new IMobRenderHook.RenderInfo(x, y, scale, yaw, pitch));
        x = renderInfo.x;
        y = renderInfo.y;
        scale = renderInfo.scale;
        yaw = renderInfo.yaw;
        pitch = renderInfo.pitch;
        GlStateManager.func_179114_b(-(float)Math.atan(pitch / 40.0f) * 20.0f, 1.0f, 0.0f, 0.0f);
        entityLivingBase.field_70761_aq = (float)Math.atan(yaw / 40.0f) * 20.0f;
        entityLivingBase.field_70177_z = (float)Math.atan(yaw / 40.0f) * 40.0f;
        entityLivingBase.field_70125_A = -(float)Math.atan(pitch / 40.0f) * 20.0f;
        entityLivingBase.field_70759_as = entityLivingBase.field_70177_z;
        entityLivingBase.field_70758_at = entityLivingBase.field_70177_z;
        GlStateManager.func_179137_b(0.0, entityLivingBase.func_70033_W(), 0.0);
        getRenderManager().func_178631_a(180.0f);
        getRenderManager().func_188391_a((Entity)entityLivingBase, 0.0, 0.0, 0.0, 0.0f, 1.0f, false);
        entityLivingBase.field_70761_aq = renderYawOffset;
        entityLivingBase.field_70177_z = rotationYaw;
        entityLivingBase.field_70125_A = rotationPitch;
        entityLivingBase.field_70758_at = prevRotationYawHead;
        entityLivingBase.field_70759_as = rotationYawHead;
        GlStateManager.func_179121_F();
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179138_g(OpenGlHelper.field_77476_b);
        GlStateManager.func_179090_x();
        GlStateManager.func_179138_g(OpenGlHelper.field_77478_a);
    }
    
    public static void renderChest(final float x, final float y, final float rotate, final float scale, final float lidAngle) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(Resources.Vanilla.CHEST);
        final ModelChest modelchest = new ModelChest();
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179109_b(x, y, 50.0f);
        GlStateManager.func_179114_b(-160.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(scale, -scale, -scale);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(rotate, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        float lidAngleF = lidAngle / 180.0f;
        lidAngleF = 1.0f - lidAngleF;
        lidAngleF = 1.0f - lidAngleF * lidAngleF * lidAngleF;
        modelchest.field_78234_a.field_78795_f = -(lidAngleF * 3.1415927f / 2.0f);
        final ModelRenderer field_78233_c = modelchest.field_78233_c;
        field_78233_c.field_82906_o += 0.1f;
        final ModelRenderer field_78233_c2 = modelchest.field_78233_c;
        field_78233_c2.field_82907_q += 0.12f;
        final ModelRenderer field_78232_b = modelchest.field_78232_b;
        field_78232_b.field_82906_o -= 0.755f;
        final ModelRenderer field_78232_b2 = modelchest.field_78232_b;
        field_78232_b2.field_82908_p -= 0.4f;
        final ModelRenderer field_78232_b3 = modelchest.field_78232_b;
        field_78232_b3.field_82907_q -= 0.9f;
        modelchest.func_78231_a();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    public static void renderBlock(final IBlockState block, final float x, final float y, final float z, final float rotate, float scale) {
        final Minecraft mc = Minecraft.func_71410_x();
        GlStateManager.func_179091_B();
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(-30.0f, 0.0f, 1.0f, 0.0f);
        net.minecraft.client.renderer.RenderHelper.func_74519_b();
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(x, y, 50.0f + z);
        GlStateManager.func_179114_b(20.0f, 1.0f, 0.0f, 0.0f);
        scale *= 50.0f;
        GlStateManager.func_179152_a(scale, -scale, -scale);
        GlStateManager.func_179109_b(0.5f, 0.5f, 0.5f);
        GlStateManager.func_179114_b(rotate, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
        mc.func_110434_K().func_110577_a(TextureMap.field_110575_b);
        mc.func_175602_ab().func_175016_a(block, 1.0f);
        GlStateManager.func_179121_F();
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        GlStateManager.func_179101_C();
    }
    
    public static void scissor(final Minecraft mc, int x, int y, int w, int h) {
        final int scale = new ScaledResolution(mc).func_78325_e();
        final float[] xyzTranslation = getGLTranslation(scale);
        x *= scale;
        y *= scale;
        w *= scale;
        h *= scale;
        final int scissorX = Math.round(xyzTranslation[0] + x);
        final int scissorY = Math.round(mc.field_71440_d - y - h - xyzTranslation[1]);
        final int scissorW = Math.round((float)w);
        final int scissorH = Math.round((float)h);
        final IScissorHook.ScissorInfo scissorInfo = MobRegistryImpl.applyScissorHooks(new IScissorHook.ScissorInfo(scissorX, scissorY, scissorW, scissorH));
        GL11.glEnable(3089);
        GL11.glScissor(scissorInfo.x, scissorInfo.y, scissorInfo.width, scissorInfo.height);
    }
    
    public static void stopScissor() {
        GL11.glDisable(3089);
    }
    
    public static void drawTexture(final int x, final int y, final int u, final int v, final int width, final int height, final ResourceLocation resource) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(resource);
        GuiUtils.drawTexturedModalRect(x, y, u, v, width, height, 0.0f);
    }
    
    private static RenderManager getRenderManager() {
        return Minecraft.func_71410_x().func_175598_ae();
    }
    
    public static float[] getGLTranslation(final int scale) {
        final FloatBuffer buf = BufferUtils.createFloatBuffer(16);
        GL11.glGetFloat(2982, buf);
        buf.rewind();
        final Matrix4f mat = new Matrix4f();
        mat.load(buf);
        return new float[] { mat.m30 * scale, mat.m31 * scale, mat.m32 * scale };
    }
}
