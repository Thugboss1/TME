// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.utils.WorldUtil;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.client.models.ModelFluxConcentrator;
import com.zeitheron.thaumicadditions.tiles.TileFluxConcentrator;
import com.zeitheron.hammercore.client.render.tesr.TESR;

public class TESRFluxConcentrator extends TESR<TileFluxConcentrator>
{
    public static final ModelFluxConcentrator MODEL;
    
    public void renderTileEntityAt(final TileFluxConcentrator te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        for (int i = 0; i < ((destroyStage != null) ? 2 : 1); ++i) {
            GL11.glPushMatrix();
            this.translateFromOrientation(x, y, z, WorldUtil.getFacing(te.func_145831_w().func_180495_p(te.func_174877_v())).func_176734_d());
            GlStateManager.func_179137_b(0.0, 1.5, 0.0);
            GL11.glRotated(180.0, 1.0, 0.0, 0.0);
            if (i == 1) {
                this.func_147499_a(destroyStage);
            }
            else {
                TESRFluxConcentrator.MODEL.bindTexture(te);
                GlStateManager.func_179147_l();
            }
            TESRFluxConcentrator.MODEL.func_78088_a(null, partialTicks, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            if (i != 1) {
                GlStateManager.func_179084_k();
            }
            GL11.glPopMatrix();
        }
    }
    
    public void renderItem(final ItemStack item) {
        GL11.glPushMatrix();
        GL11.glTranslated(0.5, 1.5, 0.5);
        GL11.glRotated(180.0, 1.0, 0.0, 0.0);
        TESRFluxConcentrator.MODEL.bindTexture(null);
        TESRFluxConcentrator.MODEL.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        GL11.glPopMatrix();
    }
    
    static {
        MODEL = new ModelFluxConcentrator();
    }
}
