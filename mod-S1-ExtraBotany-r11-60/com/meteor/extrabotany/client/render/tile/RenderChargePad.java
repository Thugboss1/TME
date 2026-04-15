// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.tile;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemBlock;
import com.meteor.extrabotany.common.block.tile.TileChargePad;
import net.minecraft.client.renderer.GlStateManager;
import com.meteor.extrabotany.common.block.ModBlocks;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderChargePad extends TileEntitySpecialRenderer
{
    public void func_192841_a(final TileEntity te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te != null && (!te.func_145831_w().func_175668_a(te.func_174877_v(), false) || te.func_145831_w().func_180495_p(te.func_174877_v()).func_177230_c() != ModBlocks.chargepad)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 1.5f, (float)z + 0.5f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(180.0f, 0.0f, 0.0f, 1.0f);
        final TileChargePad ped = (TileChargePad)te;
        if (ped != null && !ped.getItem().func_190926_b()) {
            GlStateManager.func_179094_E();
            final boolean flag = ped.getItem().func_77973_b() instanceof ItemBlock;
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, flag ? -1.21f : -1.02f, 0.0f);
            GlStateManager.func_179114_b((float)ped.getRotation(), 0.0f, 1.0f, 0.0f);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(ped.getItem(), ItemCameraTransforms.TransformType.GROUND);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
}
