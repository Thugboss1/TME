// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.OpenGlHelper;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.api.tool.RailgunHandler;
import blusunrize.immersiveengineering.common.entities.EntityRailgunShot;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.Render;

public class EntityRenderRailgunShot extends Render
{
    public EntityRenderRailgunShot(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void func_76986_a(final Entity entity, final double x, final double y, final double z, final float f0, final float f1) {
        final double yaw = entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * f1 - 90.0f;
        final double pitch = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * f1;
        final ItemStack ammo = ((EntityRailgunShot)entity).getAmmo();
        int[][] colourMap = { { 7829367, 10790052 } };
        if (!ammo.func_190926_b()) {
            final RailgunHandler.RailgunProjectileProperties prop = RailgunHandler.getProjectileProperties(ammo);
            colourMap = ((prop != null) ? prop.colourMap : colourMap);
        }
        renderRailgunProjectile(x, y, z, yaw, pitch, colourMap);
    }
    
    public static void renderRailgunProjectile(final double x, final double y, final double z, final double yaw, final double pitch, int[][] colourMap) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179091_B();
        final Tessellator tes = ClientUtils.tes();
        final BufferBuilder worldrenderer = ClientUtils.tes().func_178180_c();
        GlStateManager.func_179090_x();
        GlStateManager.func_179147_l();
        GlStateManager.func_179118_c();
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        GlStateManager.func_179129_p();
        GlStateManager.func_179114_b((float)yaw, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float)pitch, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179152_a(0.25f, 0.25f, 0.25f);
        if (colourMap.length == 1) {
            colourMap = new int[][] { colourMap[0], colourMap[0] };
        }
        final float height = 0.1875f;
        final float halfWidth = height / 2.0f;
        final float length = 2.0f;
        int colWidth = colourMap[0].length;
        for (int i = 0; i < colourMap.length; ++i) {
            colWidth = Math.min(colWidth, colourMap[i].length);
        }
        final int colLength = colourMap.length;
        final float widthStep = height / colWidth;
        final float lengthStep = length / colLength;
        GlStateManager.func_179109_b(-length * 0.85f, 0.0f, 0.0f);
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        for (int j = 0; j < colWidth; ++j) {
            int colR = colourMap[0][j] >> 16 & 0xFF;
            int colG = colourMap[0][j] >> 8 & 0xFF;
            int colB = colourMap[0][j] & 0xFF;
            worldrenderer.func_181662_b(0.0, (double)height, (double)(-halfWidth + widthStep * j)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b(0.0, 0.0, (double)(-halfWidth + widthStep * j)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b(0.0, 0.0, (double)(-halfWidth + widthStep * (j + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b(0.0, (double)height, (double)(-halfWidth + widthStep * (j + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
            colR = (colourMap[colLength - 1][j] >> 16 & 0xFF);
            colG = (colourMap[colLength - 1][j] >> 8 & 0xFF);
            colB = (colourMap[colLength - 1][j] & 0xFF);
            worldrenderer.func_181662_b((double)length, 0.0, (double)(-halfWidth + widthStep * j)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)length, (double)height, (double)(-halfWidth + widthStep * j)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)length, (double)height, (double)(-halfWidth + widthStep * (j + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)length, 0.0, (double)(-halfWidth + widthStep * (j + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
        }
        for (int j = 0; j < colLength; ++j) {
            int colR = colourMap[j][0] >> 16 & 0xFF;
            int colG = colourMap[j][0] >> 8 & 0xFF;
            int colB = colourMap[j][0] & 0xFF;
            worldrenderer.func_181662_b((double)(lengthStep * j), 0.0, (double)(-halfWidth)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)(lengthStep * j), (double)height, (double)(-halfWidth)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), (double)height, (double)(-halfWidth)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), 0.0, (double)(-halfWidth)).func_181669_b(colR, colG, colB, 255).func_181675_d();
            colR = (colourMap[j][colWidth - 1] >> 16 & 0xFF);
            colG = (colourMap[j][colWidth - 1] >> 8 & 0xFF);
            colB = (colourMap[j][colWidth - 1] & 0xFF);
            worldrenderer.func_181662_b((double)(lengthStep * j), (double)height, (double)halfWidth).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)(lengthStep * j), 0.0, (double)halfWidth).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), 0.0, (double)halfWidth).func_181669_b(colR, colG, colB, 255).func_181675_d();
            worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), (double)height, (double)halfWidth).func_181669_b(colR, colG, colB, 255).func_181675_d();
        }
        for (int j = 0; j < colLength; ++j) {
            for (int k = 0; k < colWidth; ++k) {
                final int colR = colourMap[j][k] >> 16 & 0xFF;
                final int colG = colourMap[j][k] >> 8 & 0xFF;
                final int colB = colourMap[j][k] & 0xFF;
                worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), (double)height, (double)(-halfWidth + widthStep * k)).func_181669_b(colR, colG, colB, 255).func_181675_d();
                worldrenderer.func_181662_b((double)(lengthStep * j), (double)height, (double)(-halfWidth + widthStep * k)).func_181669_b(colR, colG, colB, 255).func_181675_d();
                worldrenderer.func_181662_b((double)(lengthStep * j), (double)height, (double)(-halfWidth + widthStep * (k + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
                worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), (double)height, (double)(-halfWidth + widthStep * (k + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
                worldrenderer.func_181662_b((double)(lengthStep * j), 0.0, (double)(-halfWidth + widthStep * k)).func_181669_b(colR, colG, colB, 255).func_181675_d();
                worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), 0.0, (double)(-halfWidth + widthStep * k)).func_181669_b(colR, colG, colB, 255).func_181675_d();
                worldrenderer.func_181662_b((double)(lengthStep * (j + 1)), 0.0, (double)(-halfWidth + widthStep * (k + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
                worldrenderer.func_181662_b((double)(lengthStep * j), 0.0, (double)(-halfWidth + widthStep * (k + 1))).func_181669_b(colR, colG, colB, 255).func_181675_d();
            }
        }
        tes.func_78381_a();
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        GlStateManager.func_179098_w();
        GlStateManager.func_179089_o();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation func_110775_a(final Entity p_110775_1_) {
        return new ResourceLocation("immersiveengineering:textures/models/white.png");
    }
}
