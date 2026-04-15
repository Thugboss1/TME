// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.thaumicadditions.tiles.TileShadowEnchanter;
import com.zeitheron.hammercore.client.render.tesr.TESR;

@AtTESR(TileShadowEnchanter.class)
public class TESRShadowEnchanter extends TESR<TileShadowEnchanter>
{
    public void renderTileEntityAt(final TileShadowEnchanter te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        ItemStack stack = te.items.func_70301_a(0);
        if (stack.func_190926_b()) {
            stack = te.items.func_70301_a(1);
        }
        if (stack.func_190926_b()) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 1.0 + MathHelper.func_76126_a(3.1415927f * ((te.ticksExisted + partialTicks) / 60.0f % 60.0f)) * 0.05f, z + 0.5);
        GlStateManager.func_179114_b((te.ticksExisted + partialTicks) % 360.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(0.08, 0.0, 0.0);
        GlStateManager.func_179114_b(45.0f, 0.0f, 0.0f, 1.0f);
        Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179121_F();
    }
}
