// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.render;

import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import io.github.phantamanta44.libnine.LibNine;
import net.minecraftforge.fml.common.Loader;

public class RenderUtils
{
    private static OptifineStatus optifined;
    private static boolean lightmapCached;
    private static float cachedLightmapX;
    private static float cachedLightmapY;
    
    public static boolean checkOptifine() {
        if (RenderUtils.optifined == OptifineStatus.CHECK_NEEDED) {
            RenderUtils.optifined = (Loader.isModLoaded("optifine") ? OptifineStatus.PRESENT : OptifineStatus.NOT_PRESENT);
            if (RenderUtils.optifined == OptifineStatus.PRESENT) {
                LibNine.LOGGER.warn("Whoops! You have Optifine installed. That might cause some weird rendering issues.");
            }
        }
        return RenderUtils.optifined == OptifineStatus.PRESENT;
    }
    
    public static void setLightmapCoords(final float x, final float y) {
        if (checkOptifine()) {
            return;
        }
        if (!RenderUtils.lightmapCached) {
            cacheLightmapCoords(OpenGlHelper.lastBrightnessX, OpenGlHelper.lastBrightnessY);
        }
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, x, y);
    }
    
    private static void cacheLightmapCoords(final float x, final float y) {
        RenderUtils.cachedLightmapX = x;
        RenderUtils.cachedLightmapY = y;
        GlStateManager.func_179140_f();
        RenderUtils.lightmapCached = true;
    }
    
    public static void restoreLightmap() {
        if (checkOptifine()) {
            return;
        }
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, RenderUtils.cachedLightmapX, RenderUtils.cachedLightmapY);
        GlStateManager.func_179145_e();
        RenderUtils.lightmapCached = false;
    }
    
    public static void enableFullBrightness() {
        setLightmapCoords(240.0f, 240.0f);
    }
    
    public static Vec3d getInterpPos(final Entity entity, final float partialTicks) {
        return new Vec3d(entity.field_70169_q + (entity.field_70165_t - entity.field_70169_q) * partialTicks, entity.field_70167_r + (entity.field_70163_u - entity.field_70167_r) * partialTicks, entity.field_70166_s + (entity.field_70161_v - entity.field_70166_s) * partialTicks);
    }
    
    public static ITooltipFlag getTooltipFlags() {
        return (ITooltipFlag)(Minecraft.func_71410_x().field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL);
    }
    
    public static void renderWorldOrtho(final double x, final double y, final double z, final float scaleX, final float scaleY, final float angle, final float u1, final float v1, final float u2, final float v2, final float lookX, final float lookXZ, final float lookZ, final float lookYZ, final float lookXY) {
        final Vec3d[] vertices = { new Vec3d((double)(-lookX * scaleX - lookYZ * scaleY), (double)(-lookXZ * scaleY), (double)(-lookZ * scaleX - lookXY * scaleY)), new Vec3d((double)(-lookX * scaleX + lookYZ * scaleY), (double)(lookXZ * scaleY), (double)(-lookZ * scaleX + lookXY * scaleY)), new Vec3d((double)(lookX * scaleX + lookYZ * scaleY), (double)(lookXZ * scaleY), (double)(lookZ * scaleX + lookXY * scaleY)), new Vec3d((double)(lookX * scaleX - lookYZ * scaleY), (double)(-lookXZ * scaleY), (double)(lookZ * scaleX - lookXY * scaleY)) };
        final float angX = MathHelper.func_76134_b(angle * 0.5f);
        final Vec3d axial = Minecraft.func_71410_x().field_71439_g.func_70040_Z().func_186678_a((double)MathHelper.func_76126_a(angle * 0.5f));
        for (int i = 0; i < 4; ++i) {
            vertices[i] = axial.func_186678_a(2.0 * vertices[i].func_72430_b(axial)).func_178787_e(vertices[i].func_186678_a(angX * angX - axial.func_72430_b(axial))).func_178787_e(axial.func_72431_c(vertices[i]).func_186678_a((double)(2.0f * angX)));
        }
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder buf = tess.func_178180_c();
        buf.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buf.func_181662_b(x + vertices[0].field_72450_a, y + vertices[0].field_72448_b, z + vertices[0].field_72449_c).func_187315_a((double)u2, (double)v2).func_181675_d();
        buf.func_181662_b(x + vertices[1].field_72450_a, y + vertices[1].field_72448_b, z + vertices[1].field_72449_c).func_187315_a((double)u2, (double)v1).func_181675_d();
        buf.func_181662_b(x + vertices[2].field_72450_a, y + vertices[2].field_72448_b, z + vertices[2].field_72449_c).func_187315_a((double)u1, (double)v1).func_181675_d();
        buf.func_181662_b(x + vertices[3].field_72450_a, y + vertices[3].field_72448_b, z + vertices[3].field_72449_c).func_187315_a((double)u1, (double)v2).func_181675_d();
        tess.func_78381_a();
    }
    
    public static void renderWorldOrtho(final double x, final double y, final double z, final float scaleX, final float scaleY, final float angle, final float lookX, final float lookXZ, final float lookZ, final float lookYZ, final float lookXY) {
        renderWorldOrtho(x, y, z, scaleX, scaleY, angle, 0.0f, 0.0f, 1.0f, 1.0f, lookX, lookXZ, lookZ, lookYZ, lookXY);
    }
    
    public static void renderWorldOrtho(final double x, final double y, final double z, final float scaleX, final float scaleY, final float angle, final float u1, final float v1, final float u2, final float v2) {
        renderWorldOrtho(x, y, z, scaleX, scaleY, angle, u1, v1, u2, v2, ActiveRenderInfo.func_178808_b(), ActiveRenderInfo.func_178809_c(), ActiveRenderInfo.func_178803_d(), ActiveRenderInfo.func_178805_e(), ActiveRenderInfo.func_178807_f());
    }
    
    public static void renderWorldOrtho(final double x, final double y, final double z, final float scaleX, final float scaleY, final float angle, final TextureRegion icon) {
        icon.getTexture().bind();
        renderWorldOrtho(x, y, z, scaleX, scaleY, angle, icon.getU1(), icon.getV1(), icon.getU2(), icon.getV2());
    }
    
    public static void renderWorldOrtho(final double x, final double y, final double z, final float scaleX, final float scaleY, final float angle) {
        renderWorldOrtho(x, y, z, scaleX, scaleY, angle, 0.0f, 0.0f, 1.0f, 1.0f);
    }
    
    public static void renderScreenOverlay(final TextureRegion texture, final ScaledResolution res) {
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_179118_c();
        GlStateManager.func_179097_i();
        GlStateManager.func_179132_a(false);
        texture.draw(0, 0, res.func_78326_a(), res.func_78328_b());
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179126_j();
        GlStateManager.func_179141_d();
    }
    
    public static void renderItemIntoGui(@Nullable final EntityLivingBase owner, final int x, final int y, final ItemStack stack, @Nullable final String countText) {
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179126_j();
        RenderHelper.func_74520_c();
        final Minecraft mc = Minecraft.func_71410_x();
        final RenderItem itemRenderer = mc.func_175599_af();
        itemRenderer.func_184391_a(owner, stack, x, y);
        itemRenderer.func_180453_a(mc.field_71466_p, stack, x, y, countText);
        GlStateManager.func_179084_k();
        RenderHelper.func_74518_a();
    }
    
    public static void renderItemIntoGui(@Nullable final EntityLivingBase owner, final int x, final int y, final ItemStack stack) {
        renderItemIntoGui(owner, x, y, stack, null);
    }
    
    public static void renderItemIntoGui(final int x, final int y, final ItemStack stack) {
        renderItemIntoGui(null, x, y, stack);
    }
    
    static {
        RenderUtils.optifined = OptifineStatus.CHECK_NEEDED;
        RenderUtils.lightmapCached = false;
    }
    
    private enum OptifineStatus
    {
        CHECK_NEEDED, 
        PRESENT, 
        NOT_PRESENT;
    }
}
