// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.OpenGlHelper;
import blusunrize.immersiveengineering.client.ClientUtils;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySilo;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderSilo extends TileEntitySpecialRenderer<TileEntitySilo>
{
    public void render(final TileEntitySilo tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!tile.formed || tile.field_174879_c != 4 || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y, z + 0.5);
        if (!tile.identStack.func_190926_b()) {
            GlStateManager.func_179109_b(0.0f, 5.0f, 0.0f);
            float baseScale = 0.0625f;
            final float itemScale = 0.75f;
            final float flatScale = 0.001f;
            baseScale *= itemScale;
            final float textScale = 0.375f;
            GlStateManager.func_179152_a(baseScale, -baseScale, baseScale);
            final ItemStack stack = Utils.copyStackWithAmount(tile.identStack, tile.storageAmount);
            final String s = "" + stack.func_190916_E();
            float w = (float)this.func_147498_b().func_78256_a(s);
            float xx = -0.5f * itemScale;
            float zz = 1.501f;
            xx /= baseScale;
            zz /= baseScale;
            w *= textScale;
            for (int i = 0; i < 4; ++i) {
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(xx, 0.0f, zz);
                GlStateManager.func_179152_a(1.0f, 1.0f, flatScale);
                ClientUtils.mc().func_175599_af().func_180450_b(stack, 0, 0);
                GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f / flatScale);
                GlStateManager.func_179140_f();
                GlStateManager.func_179132_a(false);
                GlStateManager.func_179109_b(8.0f - w / 2.0f, 17.0f, 0.001f);
                GlStateManager.func_179152_a(textScale, textScale, 1.0f);
                ClientUtils.font().func_175065_a("" + stack.func_190916_E(), 0.0f, 0.0f, 8947848, true);
                GlStateManager.func_179152_a(1.0f / textScale, 1.0f / textScale, 1.0f);
                GlStateManager.func_179109_b(-(8.0f - w / 2.0f), -17.0f, -0.001f);
                GlStateManager.func_179132_a(true);
                GlStateManager.func_179145_e();
                GlStateManager.func_179109_b(-xx, 0.0f, -zz);
                GlStateManager.func_179121_F();
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.func_179141_d();
                GlStateManager.func_179092_a(516, 0.1f);
                GlStateManager.func_179147_l();
                OpenGlHelper.func_148821_a(770, 771, 1, 0);
            }
        }
        GlStateManager.func_179121_F();
    }
}
