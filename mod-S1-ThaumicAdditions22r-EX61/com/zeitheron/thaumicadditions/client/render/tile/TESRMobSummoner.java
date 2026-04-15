// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import com.zeitheron.thaumicadditions.client.util.tesseract.Tesseract;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.thaumicadditions.TAReconstructed;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.thaumicadditions.tiles.TileEntitySummoner;
import com.zeitheron.hammercore.client.render.tesr.TESR;

@AtTESR(TileEntitySummoner.class)
public class TESRMobSummoner extends TESR<TileEntitySummoner>
{
    public void renderTileEntityAt(final TileEntitySummoner te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y, (float)z + 0.5f);
        TAReconstructed.proxy.getFX().renderMob(te.getCachedEntity(), te.rotator, x, y, z, partialTicks);
        GlStateManager.func_179109_b(0.0f, 0.5f, 0.0f);
        final double scale = Math.toRadians(te.rotator.getActualRotation(partialTicks) / 2.0f);
        GlStateManager.func_179139_a(0.3, 0.3, 0.3);
        GlStateManager.func_179140_f();
        UtilsFX.bindTexture("thaumcraft", "textures/blocks/metal_thaumium.png");
        Tesseract.INSTANCE.draw(-1, scale);
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
}
