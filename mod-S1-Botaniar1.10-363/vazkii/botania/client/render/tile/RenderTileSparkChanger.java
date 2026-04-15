// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import vazkii.botania.common.block.tile.TileSparkChanger;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class RenderTileSparkChanger extends TileEntitySpecialRenderer<TileSparkChanger>
{
    public void render(@Nonnull final TileSparkChanger tileentity, final double d0, final double d1, final double d2, final float pticks, final int digProgress, final float unused) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(1.0f, -0.125f, -0.25f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final ItemStack stack = tileentity.getItemHandler().getStackInSlot(0);
        if (!stack.func_190926_b()) {
            GlStateManager.func_179094_E();
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final float s = 1.0f;
            GlStateManager.func_179152_a(s, s, s);
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(0.5, 0.5, 0.0);
            Minecraft.func_71410_x().func_175599_af().func_181564_a(stack, ItemCameraTransforms.TransformType.GROUND);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179121_F();
    }
}
