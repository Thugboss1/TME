// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityChargingStation;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderChargingStation extends TileEntitySpecialRenderer<TileEntityChargingStation>
{
    public void render(final TileEntityChargingStation te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te.func_145831_w() != null && te.func_145831_w().func_175668_a(te.func_174877_v(), false)) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + 0.5, y + 0.3125, z + 0.5);
            GlStateManager.func_179152_a(0.75f, 0.75f, 0.75f);
            ClientUtils.bindAtlas();
            switch (te.facing) {
                case NORTH: {
                    GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                }
                case WEST: {
                    GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case EAST: {
                    GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
            }
            if (!((ItemStack)te.inventory.get(0)).func_190926_b()) {
                GlStateManager.func_179094_E();
                final float scale = 0.625f;
                GlStateManager.func_179152_a(scale, scale, 1.0f);
                ClientUtils.mc().func_175599_af().func_181564_a((ItemStack)te.inventory.get(0), ItemCameraTransforms.TransformType.FIXED);
                GlStateManager.func_179121_F();
            }
            GlStateManager.func_179121_F();
        }
    }
}
