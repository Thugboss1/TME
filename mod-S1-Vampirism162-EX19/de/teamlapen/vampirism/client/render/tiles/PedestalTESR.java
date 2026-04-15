// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.tiles;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import de.teamlapen.vampirism.tileentity.TilePedestal;

public class PedestalTESR extends VampirismTESR<TilePedestal>
{
    public void render(final TilePedestal te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final ItemStack stack = te.getStackForRender();
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + 0.5, y + 0.7, z + 0.5);
            final float rotation = (te.getTickForRender() % 512 + partialTicks) / 512.0f;
            GlStateManager.func_179114_b(rotation * 360.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179123_a();
            RenderHelper.func_74519_b();
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
            RenderHelper.func_74518_a();
            GlStateManager.func_179099_b();
            GlStateManager.func_179121_F();
        }
    }
}
